# Refactoring a Java LaTeX Editor

A desktop editor for LaTeX documents, before and after I refactored and extended it.

This was the project of the [Software Development II](https://www.cse.uoi.gr/course/software-engineering-ii/?lang=en) course at the Department of Computer Science and Engineering, University of Ioannina. The course gave us a working but tangled application, and the task was to clean up its design and add to it without breaking what it did.

How the editor inserts a piece of LaTeX, before and after:

<p>
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="images/before-after-dark.webp">
  <img alt="Before: a long if/else chain that builds every snippet in the main window. After: one line that looks the snippet up in a settings file" src="images/before-after-light.webp" width="100%">
</picture>
</p>

## What the editor does

<img alt="The editor window with an article template open" src="images/editor.png" width="560">

- **Starts from a template:** article, book, report, letter or an empty document.
- **Inserts LaTeX for you:** chapters, sections, lists, tables and figures, from the Commands menu.
- **Remembers earlier versions:** you can go back step by step. Versions are kept either in memory or on disk, and you can switch between the two while you work.

## What I changed

| Before | After |
|---|---|
| Document templates were long strings inside the code | Each template is a text file in `resources/latexTemplates/` that can be edited without touching the code |
| The LaTeX snippets were an `if`/`else` chain inside the main window | They are entries in a settings file, inserted by one short command class |
| Commands reached the document through the version manager, which called back into the `view` package | Each command does its own work, and the model no longer uses `view` |
| Object links were passed from class to class through constructors | The controller and the version manager are single shared instances |
| No tests | Eight JUnit test classes for creating, editing, saving, loading, going back to earlier versions, and the windows with their menus |

**Patterns used:** Model-View-Controller, Command, Factory, Strategy (for the two ways of keeping versions), Prototype (for the templates) and Singleton.

<details>
<summary>Class diagram after the refactoring</summary>

![Class diagram of the refactored code](images/classes-after.png)

The bug fixes came after this diagram. They added `VersionsManager.clearHistory()`, which `CreateCommand` and `LoadCommand` call. The private methods of the windows were split into smaller ones later.

</details>

## Run it

You need a Java JDK (tested with version 17). From the project folder:

```
cd refactored
javac -encoding UTF-8 -d bin -sourcepath src src/view/OpeningWindow.java
java -cp bin view.OpeningWindow
```

To run the tests in `refactored/test/`, open `refactored/` in Eclipse and choose **Run As > JUnit Test**. They need JUnit 5.4 or newer. The windows open and close by themselves while the tests run.

## Good to know

- `original/` holds the application as the course provided it, so the two versions can be compared.
- `refactored/` also fixes bugs that `original/` still has. For example, choosing **Rollback** with no earlier version cleared what you had typed, and going back on disk could overwrite older versions.
- **Save as HTML** is only a menu item so far: it saves the LaTeX text, not a web page.
