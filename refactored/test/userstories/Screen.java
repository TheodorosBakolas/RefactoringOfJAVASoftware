package userstories;

import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import javax.swing.AbstractButton;
import javax.swing.JDialog;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Uses the editor's windows the way a person would: it clicks buttons, types text and answers dialogs. */
final class Screen {

	private static final int LONGEST_WAIT_MS = 10_000;
	private static final int PAUSE_MS = 20;

	private Screen() {
	}

	/** Clicks a button or a menu item. As for a person, nothing happens if it is switched off. */
	static void click(String label) {
		AbstractButton button = button(label);
		onEventThread(button::doClick);
	}

	static AbstractButton button(String label) {
		for (AbstractButton button : findAll(AbstractButton.class)) {
			if (label.equals(button.getText())) {
				return button;
			}
		}
		throw new AssertionError("There is no \"" + label + "\" on the screen");
	}

	static boolean shows(String label) {
		return findAll(AbstractButton.class).stream().anyMatch(button -> label.equals(button.getText()));
	}

	static void type(String text) {
		onEventThread(() -> editor().setText(text));
	}

	/** The text in the editor. Swing can use \r\n for a line break, so this always gives \n. */
	static String text() {
		return editor().getText().replace("\r\n", "\n");
	}

	static JEditorPane editor() {
		return findAll(JEditorPane.class).get(0);
	}

	/** Runs the action, clicks OK on the message it shows and returns what the message said. */
	static String messageFrom(Runnable action) {
		JOptionPane message = answerDialog(JOptionPane.class, pane -> pane.setValue(JOptionPane.OK_OPTION), action);
		return message.getMessage().toString();
	}

	/** Runs the action and picks this file in the file dialog it opens. */
	static void chooseFile(File file, Runnable action) {
		answerDialog(JFileChooser.class, chooser -> {
			chooser.setSelectedFile(file);
			chooser.approveSelection();
		}, action);
	}

	static void cancelFileDialog(Runnable action) {
		answerDialog(JFileChooser.class, JFileChooser::cancelSelection, action);
	}

	static void closeAllWindows() {
		onEventThread(() -> {
			for (Window window : Window.getWindows()) {
				window.dispose();
			}
		});
	}

	/** An open dialog stops the code that opened it, so the answer has to come from another thread. */
	private static <C extends Component> C answerDialog(Class<C> type, Consumer<C> answer, Runnable action) {
		CompletableFuture<C> dialog = CompletableFuture.supplyAsync(() -> {
			C content = waitForDialog(type);
			SwingUtilities.invokeLater(() -> answer.accept(content));
			return content;
		});
		onEventThread(action);
		return dialog.join();
	}

	private static <C extends Component> C waitForDialog(Class<C> type) {
		for (int waited = 0; waited < LONGEST_WAIT_MS; waited += PAUSE_MS) {
			for (Window window : Window.getWindows()) {
				if (window instanceof JDialog && window.isShowing()) {
					List<C> found = new ArrayList<>();
					collect(window, type, found);
					if (!found.isEmpty()) {
						return found.get(0);
					}
				}
			}
			pause();
		}
		throw new AssertionError("No dialog with a " + type.getSimpleName() + " appeared");
	}

	private static <C extends Component> List<C> findAll(Class<C> type) {
		List<C> found = new ArrayList<>();
		for (Window window : Window.getWindows()) {
			if (window.isShowing()) {
				collect(window, type, found);
			}
		}
		return found;
	}

	private static <C extends Component> void collect(Container container, Class<C> type, List<C> found) {
		Component[] children = container instanceof JMenu ? ((JMenu) container).getMenuComponents() : container.getComponents();
		for (Component child : children) {
			if (type.isInstance(child)) {
				found.add(type.cast(child));
			}
			if (child instanceof Container) {
				collect((Container) child, type, found);
			}
		}
	}

	private static void onEventThread(Runnable action) {
		if (SwingUtilities.isEventDispatchThread()) {
			action.run();
			return;
		}
		try {
			SwingUtilities.invokeAndWait(action);
		} catch (InvocationTargetException e) {
			throw new AssertionError(e.getCause());
		} catch (InterruptedException e) {
			throw new AssertionError(e);
		}
	}

	private static void pause() {
		try {
			Thread.sleep(PAUSE_MS);
		} catch (InterruptedException e) {
			throw new AssertionError(e);
		}
	}
}
