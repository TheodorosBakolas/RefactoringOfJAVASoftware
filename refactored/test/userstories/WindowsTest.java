package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import model.VersionsManager;
import view.OpeningWindow;

/** Goes through the editor window by window, as a person does. */
class WindowsTest {

	@TempDir
	Path folder;

	@BeforeEach
	void startTheEditor() {
		Screen.closeAllWindows();
		VersionsManager.getInstance().disable();
		new OpeningWindow();
	}

	@Test
	void startsANewDocumentFromTheChosenTemplate() {
		startDocument("Report");

		assertEquals(ExpectedTemplates.REPORT, Screen.text());
	}

	@Test
	void choosingAnotherTemplateReplacesTheFirstChoice() {
		Screen.click("Create New Document");
		Screen.click("Book");
		Screen.click("Letter");

		assertFalse(Screen.button("Book").isSelected());
		Screen.click("Create");
		assertEquals(ExpectedTemplates.LETTER, Screen.text());
	}

	@Test
	void takingAChoiceBackGivesABlankDocument() {
		Screen.click("Create New Document");
		Screen.click("Book");
		Screen.click("Book");
		Screen.click("Create");

		assertEquals("", Screen.text());
	}

	@Test
	void backReturnsToTheWindowBefore() {
		Screen.click("Create New Document");
		Screen.click("Back");
		assertTrue(Screen.shows("Open Existing Document"));

		startDocument("Article");
		Screen.type("my text");
		Screen.click("New file");
		Screen.click("Back");
		assertEquals("my text", Screen.text());
	}

	@Test
	void eachTypeOffersOnlyTheCommandsThatFitIt() {
		startDocument("Letter");
		assertFalse(Screen.button("Commands").isEnabled());

		Screen.click("New file");
		Screen.click("Article");
		Screen.click("Create");
		assertTrue(Screen.button("Commands").isEnabled());
		assertFalse(Screen.button("Add chapter").isEnabled());

		Screen.click("New file");
		Screen.click("Book");
		Screen.click("Create");
		assertTrue(Screen.button("Add chapter").isEnabled());
	}

	@Test
	void opensADocumentFromTheFirstWindow() throws IOException {
		File file = write("letter.tex", ExpectedTemplates.LETTER);

		Screen.chooseFile(file, () -> Screen.click("Open Existing Document"));

		assertEquals(ExpectedTemplates.LETTER, Screen.text());
		assertFalse(Screen.button("Commands").isEnabled());
	}

	@Test
	void opensAnotherDocumentFromTheMenu() throws IOException {
		File file = write("notes.tex", "Some notes\n");
		startDocument("Letter");

		Screen.chooseFile(file, () -> Screen.click("Open file..."));

		assertEquals("Some notes\n", Screen.text());
		assertTrue(Screen.button("Commands").isEnabled());
	}

	@Test
	void saysSoWhenTheChosenFileDoesNotExist() {
		File missing = folder.resolve("missing.tex").toFile();
		startDocument("Article");

		String message = Screen.messageFrom(() -> Screen.chooseFile(missing, () -> Screen.click("Open file...")));

		assertEquals("There is no file " + missing, message);
		assertEquals(ExpectedTemplates.ARTICLE, Screen.text());
	}

	@Test
	void asksForAFileNameOnlyTheFirstTime() throws IOException {
		startDocument("Book");
		Screen.type("first");
		Screen.chooseFile(folder.resolve("my book").toFile(), () -> Screen.click("Save"));
		assertEquals("first", read("my book.tex"));

		Screen.type("second");
		Screen.click("Save");
		assertEquals("second", read("my book.tex"));
	}

	@Test
	void saveAsWritesASecondFile() throws IOException {
		startDocument("Book");
		Screen.type("text");
		Screen.chooseFile(folder.resolve("one.tex").toFile(), () -> Screen.click("Save As..."));
		Screen.chooseFile(folder.resolve("two.tex").toFile(), () -> Screen.click("Save As..."));

		assertEquals("text", read("one.tex"));
		assertEquals("text", read("two.tex"));
	}

	@Test
	void savingAsHtmlKeepsTheLatexFileName() throws IOException {
		startDocument("Book");
		Screen.type("text");
		Screen.chooseFile(folder.resolve("page").toFile(), () -> Screen.click("Save as HTML"));
		assertEquals("text", read("page.html"));

		Screen.chooseFile(folder.resolve("book").toFile(), () -> Screen.click("Save"));
		assertEquals("text", read("book.tex"));
	}

	@Test
	void cancellingTheFileDialogSavesNothing() {
		startDocument("Book");

		Screen.cancelFileDialog(() -> Screen.click("Save"));
		Screen.cancelFileDialog(() -> Screen.click("Save as HTML"));
		Screen.cancelFileDialog(() -> Screen.click("Open file..."));

		assertEquals(0, folder.toFile().list().length);
		assertEquals(ExpectedTemplates.BOOK, Screen.text());
	}

	@Test
	void theStrategyMenuShowsHowVersionsAreKept() {
		startDocument("Article");
		assertStrategy(false, false);

		Screen.click("Volatile");
		assertStrategy(true, false);

		Screen.click("Stable");
		assertStrategy(false, true);

		Screen.click("Disable");
		assertStrategy(false, false);
	}

	@Test
	void rollbackShowsTheTextBeforeTheLastCommand() {
		startDocument("Article");
		Screen.click("Volatile");
		Screen.click("Add section");

		Screen.click("Rollback");

		assertEquals(ExpectedTemplates.ARTICLE, Screen.text());
	}

	@Test
	void rollbackWithoutAnEarlierVersionKeepsWhatWasTyped() {
		startDocument("Article");
		Screen.click("Volatile");
		Screen.type("typed but not saved");

		assertEquals("No version available", Screen.messageFrom(() -> Screen.click("Rollback")));

		assertEquals("typed but not saved", Screen.text());
	}

	private static void startDocument(String template) {
		Screen.click("Create New Document");
		Screen.click(template);
		Screen.click("Create");
	}

	/** The way in use is ticked, and only the other one can be chosen. */
	private static void assertStrategy(boolean isVolatile, boolean isStable) {
		assertEquals(isVolatile, Screen.button("Volatile").isSelected());
		assertEquals(!isVolatile, Screen.button("Volatile").isEnabled());
		assertEquals(isStable, Screen.button("Stable").isSelected());
		assertEquals(!isStable, Screen.button("Stable").isEnabled());
	}

	private File write(String name, String text) throws IOException {
		return Files.write(folder.resolve(name), text.getBytes(StandardCharsets.UTF_8)).toFile();
	}

	private String read(String name) throws IOException {
		return new String(Files.readAllBytes(folder.resolve(name)), StandardCharsets.UTF_8);
	}
}
