# Actions, Commands and Feedback

**Actions, Commands and Feedback** are fundamental aspects of interactive interface design that describe how users
interact with a system, how their inputs are translated into operations, and how the system communicates its responses.
These concepts are closely connected: users perform actions to express their intentions, the system interprets those
actions as commands and executes them, and feedback communicates the resulting changes in system state. The
corresponding design patterns address how actions are presented, organized, and performed; how commands are made
discoverable, accessible, and efficient to execute; and how feedback keeps users informed about system activity and
operation outcomes. They also establish clear action hierarchies, support different interaction methods, reduce
unnecessary effort through shortcuts and automation, and help users prevent mistakes, cancel operations, and recover
from errors while maintaining visibility, consistency, and control.

**Actions** are the physical or input-based interactions through which users express their intentions and engage with an
interface, including clicking, tapping, dragging, speaking, performing gestures, or pressing keys. They describe how
users interact with the system and may involve direct manipulation, input devices, or contextual sensors.

**Commands** are the logical operations that the system derives from user actions and executes according to its
functional logic. They describe what the system is instructed to do, rather than how the user initiates it. For example,
tapping a trash-bin icon is an action, while deleting the selected item is the command.

**Feedback** is the information the system communicates in response to an action or command, making its activity and
state changes understandable to the user. It indicates whether input has been received, whether an operation is being
processed, how much progress has been made when measurable, and whether the operation has succeeded or failed. Effective
feedback is timely, contextual, and informative, helping users understand the consequences of their actions and
determine what to do next.

## 1. Spinners and Loading Indicators

**Rationale or Context:** Spinners and loading indicators communicate that the system has received a command and is
currently processing it. They provide immediate feedback when an operation takes longer than users expect, reducing
uncertainty about whether the application is responding. An indeterminate indicator communicates that work is in
progress without specifying how much remains, while a determinate indicator communicates measurable progress through a
percentage, progress bar, or completed-item count.

**Problem:** After initiating an operation, users may see no visible response and assume that the command was not
received or that the application has stopped working. They may activate the command repeatedly, interrupt the process,
or abandon the task. A misleading progress indicator can be equally problematic when it displays a percentage that does
not correspond to actual progress.

**Solution:** Acknowledge the command immediately and display an indicator close to the affected content or initiating
control. Use an indeterminate spinner when the system cannot measure progress and a determinate progress bar when it
can. Provide descriptive status text for operations that are not self-explanatory. For longer operations, include an
estimated remaining time when reliable and offer cancellation when possible. Disable repeated submission while the
operation is being processed, but do not rely on the disabled button alone to prevent duplicate requests.

**Usage:** Use loading indicators for operations such as uploading and downloading files, processing images,
synchronizing data, generating reports, and communicating with external services. A spinner is appropriate for short or
unpredictable operations, while a progress bar is more useful when the amount of completed work can be measured. For
very short operations, a simple change in the initiating control may be sufficient. Do not display an artificial
percentage when the system cannot calculate actual progress.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Loading Indicators</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        button {
            padding: 10px 16px;
            cursor: pointer;
        }

        button:disabled {
            cursor: wait;
            opacity: .6;
        }

        .status {
            margin-top: 20px;
        }

        .spinner {
            display: inline-block;
            width: 16px;
            height: 16px;
            border: 3px solid #ddd;
            border-top-color: #2563eb;
            border-radius: 50%;
            animation: spin .8s linear infinite;
            vertical-align: middle;
        }

        .progress {
            height: 12px;
            background: #eee;
            border-radius: 6px;
            overflow: hidden;
            margin-top: 10px;
        }

        .progress div {
            height: 100%;
            width: 0;
            background: #2563eb;
            transition: width .2s;
        }

        @keyframes spin {
            to {
                transform: rotate(360deg);
            }
        }
    </style>
</head>
<body>
<h1>Generate Report</h1>
<button id="generate">Generate report</button>
<div class="status" id="status" role="status" aria-live="polite"></div>
<div class="progress" id="progress" hidden>
    <div></div>
</div>
<script>
    const $button = $("#generate");
    const $status = $("#status");
    const $progress = $("#progress");
    $button.on("click", function () {
        $button.prop("disabled", true);
        $status.html('<span class="spinner" aria-hidden="true"></span> Generating report...');
        $progress.prop("hidden", false);
        let value = 0;
        const timer = setInterval(function () {
            value += 10;
            $progress.find("div").css("width", value + "%");
            if (value >= 100) {
                clearInterval(timer);
                $status.text("Report generated successfully.");
                $button.prop("disabled", false);
            }
        }, 300);
    });
</script>
</body>
</html>
```

## 2. Button Groups

**Rationale or Context:** Button Groups organize related commands into visually connected sets, helping users recognize
functional relationships and locate actions without examining every control individually. Grouping uses proximity,
alignment, consistent sizing, and sometimes a shared border or background to communicate that several buttons belong
together. The organization should reflect the user's tasks and the relationships between commands rather than simply
grouping controls because they look similar.

**Problem:** When numerous commands are presented without meaningful organization, the interface becomes difficult to
scan and users must determine the purpose of each button individually. Unrelated actions may appear connected, while
commands that belong together may be separated across the interface.

**Solution:** Place related buttons close together and separate distinct functional groups through whitespace, borders,
or other subtle visual distinctions. Maintain consistent spacing, alignment, and control dimensions within each group.
Position frequently used groups where they are easy to locate and place commands near the content or object they affect.
Keep destructive or potentially irreversible actions visually separate from routine commands to reduce accidental
activation.

**Usage:** Use Button Groups in toolbars, text editors, configuration dialogs, form actions, and applications with
several related commands. Typical examples include formatting controls such as Bold, Italic, and Underline; insertion
commands such as Image, Table, and Formula; and dialog actions such as Save, Cancel, and Apply. Avoid creating too many
groups or placing unrelated actions together.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Button Groups</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        .toolbar {
            display: flex;
            flex-wrap: wrap;
            gap: 24px;
        }

        .group {
            display: flex;
            gap: 4px;
            padding: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        button {
            padding: 9px 13px;
            border: 1px solid #bbb;
            background: white;
            cursor: pointer;
        }

        button[aria-pressed="true"] {
            background: #dbeafe;
            border-color: #2563eb;
        }

        .danger {
            margin-left: auto;
            border-color: #dc2626;
            color: #b91c1c;
        }
    </style>
</head>
<body>
<h1>Document Editor</h1>
<div class="toolbar">
    <div class="group" role="group" aria-label="Text formatting">
        <button aria-pressed="false">Bold</button>
        <button aria-pressed="false">Italic</button>
        <button aria-pressed="false">Underline</button>
    </div>
    <div class="group" role="group" aria-label="Insert elements">
        <button>Image</button>
        <button>Table</button>
        <button>Formula</button>
    </div>
    <button class="danger">Delete document</button>
</div>
<script>
    $(".group button").on("click", function () {
        const pressed = $(this).attr("aria-pressed") === "true";
        $(this).attr("aria-pressed", String(!pressed));
    });
</script>
</body>
</html>
```

## 3. Prominent "Done" Button

**Rationale or Context:** A Prominent "Done" Button makes the primary completion action immediately recognizable. The
button should communicate the actual result of activating it, such as saving changes, submitting an application,
confirming an order, or completing a configuration. Its prominence establishes a clear visual hierarchy and helps users
understand how to finish the current task.

**Problem:** Users may have difficulty identifying the final action when it is visually indistinguishable from secondary
controls or when its label does not explain what will happen. If every button receives equal emphasis, the primary
action competes with alternatives such as Back and Cancel. A generic label such as "Done" may also conceal important
consequences.

**Solution:** Distinguish the primary completion action through contrast, size, shape, spacing, and position. Place it
at the end of the natural reading and interaction flow, after the information users need to review. Use a specific label
that describes the consequence, such as "Submit application" or "Save changes", rather than a vague label. Provide
immediate feedback after activation and distinguish successful completion from the initial submission of the command.

**Usage:** Use this pattern at the end of forms, multistep workflows, configuration dialogs, checkout processes, and
other tasks requiring explicit confirmation. It is particularly important when the action submits information, initiates
a transaction, or produces a result that cannot easily be reversed. Do not use visual prominence to pressure users into
an action or hide meaningful alternatives.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Prominent Done Button</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 560px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .actions {
            display: flex;
            justify-content: flex-end;
            align-items: center;
            gap: 12px;
            margin-top: 28px;
        }

        button {
            padding: 11px 18px;
            border-radius: 5px;
            cursor: pointer;
        }

        .primary {
            background: #2563eb;
            color: white;
            border: 0;
            font-weight: bold;
        }

        .secondary {
            background: white;
            border: 1px solid #aaa;
        }

        #status {
            margin-top: 18px;
        }
    </style>
</head>
<body>
<h1>Submit Application</h1>
<p>Review your information before submitting your application.</p>
<p><strong>Name:</strong> Alex Morgan</p>
<p><strong>Program:</strong> Computer Science</p>
<p><strong>Submission:</strong> Final and cannot be edited afterward.</p>
<div class="actions">
    <button class="secondary" id="back">Back</button>
    <button class="primary" id="submit">Submit application</button>
</div>
<p id="status" role="status" aria-live="polite"></p>
<script>
    $("#submit").on("click", function () {
        const $button = $(this);
        $button.prop("disabled", true).text("Submitting...");
        setTimeout(function () {
            $button.text("Application submitted");
            $("#status").text("Your application was successfully submitted.");
        }, 1200);
    });
</script>
</body>
</html>
```

## 4. Multilevel Undo

**Rationale or Context:** Multilevel Undo allows users to reverse several previously executed actions rather than being
limited to the most recent change. It supports experimentation and error recovery by preserving a sequence of operations
that can be traversed backward. The related Redo command restores actions that have been undone, while a command-history
interface can provide a visible representation of previous operations and allow users to return to a selected earlier
state.

**Problem:** Users may discover an error only after performing several additional actions. Undoing only the last
operation is insufficient, and repeatedly invoking Undo without knowing what each step represents can make recovery
difficult. Some operations are also not reversible, such as sending an external message or completing a financial
transaction.

**Solution:** Maintain an ordered history of reversible changes and provide clearly named Undo and Redo commands.
Describe the action that will be reversed, for example, "Undo Delete Paragraph", rather than displaying only "Undo".
When a history panel is available, show operations in chronological order and allow users to select a previous state.
Explain when returning to an earlier state will also remove subsequent operations. A new operation after undoing may
discard the previous redo sequence, so this behavior should be predictable.

**Usage:** Use Multilevel Undo in text editors, image editors, diagramming applications, development environments, and
other tools where users make successive changes to an editable artifact. A history panel is especially useful when
operations have meaningful names or when users need to reverse several steps at once. Do not confuse undo history with
an audit log: an audit log records what happened for accountability, but does not necessarily provide a mechanism for
reversing changes.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Multilevel Undo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .actions {
            display: flex;
            gap: 8px;
        }

        button {
            padding: 8px 12px;
        }

        #document {
            min-height: 100px;
            padding: 16px;
            border: 1px solid #ccc;
            margin: 18px 0;
        }

        li {
            margin: 6px 0;
        }
    </style>
</head>
<body>
<h1>Document Editor</h1>
<div class="actions">
    <button id="add">Add paragraph</button>
    <button id="undo" disabled>Undo</button>
    <button id="redo" disabled>Redo</button>
</div>
<div id="document">Document content.</div>
<h2>Command History</h2>
<ol id="history"></ol>
<script>
    let paragraphs = ["Document content."];
    let history = [];
    let position = 0;

    function render() {
        $("#document").html(paragraphs.map(text => $("<p>").text(text)).map(p => p.prop("outerHTML")).join(""));
        $("#history").empty();
        history.forEach((entry, index) => {
            $("<li>").text(entry).toggleClass("current", index === position - 1).appendTo("#history");
        });
        $("#undo").prop("disabled", position === 0);
        $("#redo").prop("disabled", position === history.length);
    }

    function record(action, content) {
        history = history.slice(0, position);
        history.push(action);
        position++;
        paragraphs = content;
        render();
    }

    $("#add").on("click", function () {
        record("Add paragraph", [...paragraphs, "New paragraph."]);
    });
    $("#undo").on("click", function () {
        if (position > 0) {
            position--;
            paragraphs = paragraphs.slice(0, -1);
            render();
        }
    });
    $("#redo").on("click", function () {
        if (position < history.length) {
            position++;
            paragraphs = [...paragraphs, "New paragraph."];
            render();
        }
    });
    render();
</script>
</body>
</html>
```

## 5. Toast / Snackbar

**Rationale or Context:** Toasts and snackbars are temporary feedback messages that appear in response to a user action
without interrupting the current workflow. They communicate the outcome of an operation, such as a successful save, a
completed upload, or an item being moved. A toast is generally informational and disappears automatically, while a
snackbar may also include an action that allows users to respond to the message, such as Undo.

**Problem:** Without feedback, users may not know whether an operation succeeded. Permanent status messages occupy space
and interrupt the workflow, while modal dialogs require users to acknowledge information even when no decision is
necessary. Temporary messages that disappear too quickly or contain unclear text can also be missed.

**Solution:** Display a concise message near the relevant part of the interface or in a consistent notification area.
State the outcome in plain language and avoid technical error details that users cannot act upon. Use a reasonable
display duration, ensure that the message is perceivable to assistive technologies, and do not rely on color alone to
communicate its meaning. When recovery is possible, include an explicit action such as Undo. Important errors and
decisions should not be communicated exclusively through a message that disappears automatically.

**Usage:** Use Toasts and Snackbars for non-blocking feedback after actions such as saving, copying, adding an item, or
changing a setting. A snackbar with Undo is useful when an operation can be reversed shortly after execution. Use
persistent alerts or dialogs instead when users must read or acknowledge important information before continuing.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Toast and Snackbar</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        button {
            padding: 10px 16px;
        }

        #snackbar {
            display: none;
            position: fixed;
            bottom: 24px;
            left: 50%;
            transform: translateX(-50%);
            background: #222;
            color: white;
            padding: 14px 18px;
            border-radius: 6px;
            gap: 18px;
            align-items: center;
        }

        #snackbar button {
            background: transparent;
            color: #93c5fd;
            border: 0;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Task List</h1>
<button id="complete">Complete task</button>
<div id="snackbar" role="status" aria-live="polite">
    <span>Task completed.</span>
    <button id="undo">Undo</button>
</div>
<script>
    let completed = false;
    let timeout;

    function showMessage() {
        $("#snackbar").css("display", "flex");
        clearTimeout(timeout);
        timeout = setTimeout(() => $("#snackbar").hide(), 5000);
    }

    $("#complete").on("click", function () {
        completed = true;
        $(this).text("Task completed");
        showMessage();
    });
    $("#undo").on("click", function () {
        completed = false;
        $("#complete").text("Complete task");
        $("#snackbar").hide();
        clearTimeout(timeout);
    });
</script>
</body>
</html>
```

## 6. Empty State

**Rationale or Context:** An Empty State is a deliberate interface presentation used when the expected content is
unavailable. Instead of displaying an unexplained blank area, it communicates why there is no content and guides users
toward an appropriate next action. Empty states may occur when an application is used for the first time, when all items
have been removed, when a search returns no results, or when content cannot be retrieved.

**Problem:** A blank screen or empty list does not explain whether the system has no data, is still loading, or has
encountered an error. Users may wait unnecessarily, repeat an operation, change search conditions without guidance, or
assume that the application is broken.

**Solution:** Identify the reason for the empty state and communicate it through concise explanatory text. When
appropriate, provide a relevant action such as creating the first item, removing filters, changing search criteria, or
retrying a failed request. An illustration may reinforce the message but should not replace meaningful text. Distinguish
an empty result from loading and error states: a failed request must never be presented as a successfully retrieved
empty list. Preserve user-entered information when an operation fails.

**Usage:** Use Empty States in dashboards, file managers, inboxes, task lists, search results, catalogs, and other
interfaces where content may be absent. Provide different messages for first-time use, filtered results with no matches,
and genuinely empty collections. If the system is still retrieving data, show a loading indicator or skeleton screen
instead.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Empty State</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        .empty {
            max-width: 440px;
            margin: 60px auto;
            padding: 32px;
            text-align: center;
            border: 1px solid #ddd;
            border-radius: 10px;
        }

        .empty button {
            padding: 10px 16px;
            background: #2563eb;
            color: white;
            border: 0;
            border-radius: 5px;
            cursor: pointer;
        }

        #items {
            padding-left: 20px;
        }
    </style>
</head>
<body>
<h1>My Projects</h1>
<div id="content">
    <section class="empty">
        <h2>No projects yet</h2>
        <p>Create your first project to start organizing your work.</p>
        <button id="create">Create project</button>
    </section>
</div>
<script>
    $("#create").on("click", function () {
        $("#content").html("<ul id='items'><li>My first project</li></ul>");
    });
</script>
</body>
</html>
```

## 7. Notifications

**Rationale or Context:** Notifications inform users about events that require their attention or may be relevant to
their current activity. Unlike temporary Toasts and Snackbars, notifications can remain available in a dedicated area or
notification center until users review them. They may originate from the application itself, background processes, other
users, or external services.

**Problem:** Important events may occur while users are working elsewhere in the application or are not actively viewing
the relevant screen. Without a notification mechanism, users may miss messages, status changes, deadlines, security
events, or updates that require action. Excessive notifications, however, interrupt work and reduce the importance of
genuinely relevant information.

**Solution:** Present notifications in a predictable location, such as a notification center or dedicated panel, and use
badges or subtle indicators to communicate unread items. Include a meaningful title, concise description, timestamp, and
a clear destination or action when appropriate. Distinguish informational, warning, and critical notifications without
relying exclusively on color. Allow users to review, dismiss, or manage notifications, and provide preferences for
controlling non-essential notification categories. Reserve urgent delivery mechanisms for events that genuinely require
immediate attention.

**Usage:** Use Notifications for messages, collaboration updates, system events, assignment deadlines, security alerts,
and changes that occur outside the user's immediate workflow. A notification center is useful when users need to review
several events over time. Use transient Toasts for simple confirmation of an action performed directly by the user
rather than turning every interaction into a persistent notification.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Notifications</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }

        #panel {
            display: none;
            max-width: 420px;
            border: 1px solid #ccc;
            margin-top: 12px;
            padding: 12px;
        }

        .notification {
            padding: 12px 4px;
            border-bottom: 1px solid #eee;
        }

        .notification.unread {
            background: #eff6ff;
        }

        .notification small {
            display: block;
            color: #666;
            margin-top: 5px;
        }
    </style>
</head>
<body>
<h1>Workspace</h1>
<button id="toggle">Notifications <span id="count">2</span></button>
<section id="panel" aria-label="Notifications">
    <h2>Recent notifications</h2>
    <article class="notification unread">
        <strong>New comment</strong>
        <p>Alex commented on your project.</p>
        <small>5 minutes ago</small>
    </article>
    <article class="notification unread">
        <strong>Deadline approaching</strong>
        <p>Your report is due tomorrow.</p>
        <small>1 hour ago</small>
    </article>
</section>
<script>
    $("#toggle").on("click", function () {
        $("#panel").toggle();
        if ($("#panel").is(":visible")) {
            $(".notification").removeClass("unread");
            $("#count").text("0");
        }
    });
</script>
</body>
</html>
```

## 8. Autosave

**Rationale or Context:** Autosave automatically preserves user changes without requiring an explicit Save command after
every modification. It reduces the effort associated with saving and protects work against accidental navigation,
application closure, or unexpected interruptions. A reliable autosave mechanism makes the persistence of user data part
of the normal interaction rather than a separate task.

**Problem:** Users may forget to save their work or assume that changes have been stored when they exist only in the
application's current state. Manual saving creates unnecessary interaction steps and can result in lost data when a
session ends unexpectedly. Saving too frequently without appropriate feedback may also create confusion about whether
the latest changes have been persisted.

**Solution:** Save changes automatically after a suitable delay or when meaningful editing events occur. Communicate the
current persistence state through concise indicators such as "Saving...", "Saved", or "Unable to save". Avoid sending a
separate request for every keystroke when changes can be grouped efficiently. Handle network failures explicitly, retain
unsaved changes locally when possible, and retry safely. For collaborative applications, account for concurrent
modifications and communicate conflicts rather than silently overwriting another user's work.

**Usage:** Use Autosave in document editors, forms, note-taking applications, configuration tools, and collaborative
workspaces where users create or modify content over time. It is especially valuable when the cost of losing unsaved
work is high. Explicit Save or Submit actions may still be necessary when users must confirm a final version, publish
content, or initiate an irreversible operation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Autosave</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        textarea {
            width: 100%;
            min-height: 180px;
            padding: 12px;
            box-sizing: border-box;
        }

        #status {
            color: #555;
            margin-top: 8px;
        }
    </style>
</head>
<body>
<h1>Notes</h1>
<textarea id="editor" placeholder="Start writing..."></textarea>
<p id="status" role="status" aria-live="polite">All changes saved.</p>
<script>
    let timer;
    const $editor = $("#editor");
    const $status = $("#status");
    $editor.val(localStorage.getItem("autosave-note") || "");
    $editor.on("input", function () {
        $status.text("Unsaved changes...");
        clearTimeout(timer);
        timer = setTimeout(function () {
            try {
                localStorage.setItem("autosave-note", $editor.val());
                $status.text("Saved automatically.");
            } catch {
                $status.text("Unable to save changes.");
            }
        }, 700);
    });
</script>
</body>
</html>
```

## 9. Cancelability

**Rationale or Context:** Cancelability allows users to stop an operation that has already started but has not yet
completed. It gives users control over long-running processes when they no longer need the result, initiated the wrong
operation, or discover that the process is taking too long. Canceling an operation is different from undoing a completed
action: cancellation attempts to stop work that is still in progress, while undo reverses a change that has already been
applied.

**Problem:** Without a cancellation mechanism, users may have to wait for an unnecessary operation to finish or close
the application, potentially losing unrelated work. A misleading Cancel command is even worse: users may believe that
processing has stopped when the system continues working in the background.

**Solution:** Provide a clearly labeled Cancel command close to the operation's progress indicator. Identify the
operation being canceled, acknowledge the request immediately, and communicate when cancellation is actually complete.
If stopping the operation takes time, display an intermediate state such as "Canceling...". Explain what happens to
partial results or already processed items. If cancellation is no longer possible, communicate that limitation rather
than presenting an ineffective control. Distinguish Cancel from Pause, which temporarily suspends an operation that can
later continue.

**Usage:** Use Cancelability for file uploads and downloads, exports, installations, image processing, report
generation, and other operations that take long enough for users to reconsider their request. It is particularly
important when operations consume resources or produce partial results. Do not offer cancellation when an operation
cannot be safely interrupted, such as a transaction that has already been irreversibly confirmed.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cancelability</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 540px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .progress {
            height: 14px;
            background: #eee;
            border-radius: 7px;
            overflow: hidden;
        }

        .progress div {
            height: 100%;
            width: 0;
            background: #2563eb;
        }

        button {
            padding: 9px 14px;
            margin-top: 14px;
        }
    </style>
</head>
<body>
<h1>Export Grades</h1>
<p id="status" role="status" aria-live="polite">Ready to export 600 records.</p>
<div class="progress">
    <div id="bar"></div>
</div>
<button id="start">Start export</button>
<button id="cancel" disabled>Cancel export</button>
<script>
    let timer;
    let progress = 0;

    function finish(message) {
        clearInterval(timer);
        $("#status").text(message);
        $("#cancel").prop("disabled", true);
    }

    $("#start").on("click", function () {
        progress = 0;
        $("#bar").css("width", "0%");
        $("#status").text("Exporting: 0 of 600 records.");
        $("#start").prop("disabled", true);
        $("#cancel").prop("disabled", false);
        timer = setInterval(function () {
            progress += 10;
            $("#bar").css("width", progress + "%");
            $("#status").text("Exporting: " + (progress * 6) + " of 600 records.");
            if (progress >= 100) {
                finish("Export completed successfully.");
                $("#start").prop("disabled", false);
            }
        }, 400);
    });
    $("#cancel").on("click", function () {
        finish("Export canceled. No file was saved.");
        $("#start").prop("disabled", false);
    });
</script>
</body>
</html>
```

## 10. Keyboard Shortcuts

**Rationale or Context:** Keyboard Shortcuts provide direct access to frequently used commands through key combinations,
reducing the number of interactions required to perform common tasks. They support efficient workflows for experienced
users while allowing beginners to continue using visible buttons and menus. A shortcut should be consistent with
established platform conventions and should be discoverable through the interface.

**Problem:** Repeatedly navigating menus or clicking controls can interrupt a user's workflow, particularly in
applications involving frequent editing or repetitive operations. However, shortcuts that are undocumented,
inconsistent, or conflict with browser and operating-system commands can be difficult to learn and may cause accidental
actions.

**Solution:** Assign memorable shortcuts to frequent and meaningful commands, following platform conventions wherever
possible. Display shortcuts alongside corresponding menu items or in contextual help. Ensure that shortcuts are
accessible to users with different keyboard layouts and assistive technologies, and provide alternatives for commands
that cannot reasonably be performed through the keyboard alone. Avoid overriding established browser or operating-system
shortcuts without a strong reason. Allow customization when the application supports complex workflows.

**Usage:** Use Keyboard Shortcuts in text editors, development environments, design applications, spreadsheets, and
other productivity tools. Common examples include Ctrl+C for Copy, Ctrl+V for Paste, Ctrl+Z for Undo, and Ctrl+S for
Save. Shortcuts should supplement visible controls rather than become the only way to access important functionality.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Keyboard Shortcuts</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        textarea {
            width: 100%;
            min-height: 140px;
            padding: 10px;
            box-sizing: border-box;
        }

        kbd {
            padding: 3px 6px;
            border: 1px solid #aaa;
            border-radius: 4px;
            background: #f4f4f4;
        }
    </style>
</head>
<body>
<h1>Text Editor</h1>
<p>Save with <kbd>Ctrl</kbd> + <kbd>S</kbd>.</p>
<textarea id="editor">Edit this text, then use the keyboard shortcut to save.</textarea>
<p id="status" role="status" aria-live="polite"></p>
<script>
    $(document).on("keydown", function (event) {
        if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "s") {
            event.preventDefault();
            $("#status").text("Document saved.");
        }
    });
</script>
</body>
</html>
```

## 11. Drag and Drop

**Rationale or Context:** Drag and Drop allows users to manipulate interface elements by selecting an object, moving it
while maintaining contact with the pointer or touch input, and releasing it at a destination. It supports direct
manipulation by making the relationship between an object and its new position visible throughout the interaction. The
technique can simplify tasks such as rearranging items, organizing files, and moving objects between containers.

**Problem:** Actions such as moving an item or changing its order may require several menu selections and confirmation
steps. Drag and Drop can make these operations more direct, but an interface that depends exclusively on dragging may be
difficult to use with a keyboard, assistive technology, or touch device. Users may also be uncertain about valid drop
targets or the consequences of releasing an object.

**Solution:** Provide a clear visual indication that an element can be dragged and identify valid drop targets during
the interaction. Show the expected destination and provide feedback when an item is successfully moved. Make the
interaction tolerant of imprecise pointer movement and avoid accidental activation. Provide an equivalent alternative,
such as Move Up/Down buttons, a destination menu, or keyboard commands. On touch devices, ensure that dragging does not
conflict with ordinary scrolling and gestures.

**Usage:** Use Drag and Drop for reordering lists, organizing files, arranging dashboard widgets, moving cards between
workflow columns, and manipulating objects in visual editors. It is most effective when the relationship between the
source and destination is spatially meaningful. Do not make essential actions available only through dragging.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Drag and Drop</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 520px;
            margin: 40px auto;
            padding: 0 20px;
        }

        ul {
            list-style: none;
            padding: 0;
        }

        li {
            padding: 14px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
            cursor: grab;
            background: white;
        }

        li.dragging {
            opacity: .4;
        }

        li.over {
            border: 2px dashed #2563eb;
        }
    </style>
</head>
<body>
<h1>Project Tasks</h1>
<p>Drag tasks to change their order.</p>
<ul id="tasks">
    <li draggable="true">Plan the project</li>
    <li draggable="true">Design the interface</li>
    <li draggable="true">Implement the application</li>
    <li draggable="true">Test the application</li>
</ul>
<script>
    let dragged;
    $("#tasks").on("dragstart", "li", function (event) {
        dragged = this;
        $(this).addClass("dragging");
        event.originalEvent.dataTransfer.effectAllowed = "move";
    });
    $("#tasks").on("dragend", "li", function () {
        $(this).removeClass("dragging");
        $("#tasks li").removeClass("over");
    });
    $("#tasks").on("dragover", "li", function (event) {
        event.preventDefault();
        if (this !== dragged) $(this).addClass("over");
    });
    $("#tasks").on("dragleave", "li", function () {
        $(this).removeClass("over");
    });
    $("#tasks").on("drop", "li", function (event) {
        event.preventDefault();
        if (this !== dragged) $(this).before(dragged);
        $("#tasks li").removeClass("over");
    });
</script>
</body>
</html>
```

## 12. Hover or Pop-Up Tools

**Rationale or Context:** Hover or Pop-Up Tools reveal additional commands when users move the pointer over an element,
select it, or open its contextual controls. They provide access to secondary actions without permanently displaying
every available command. Because the tools appear close to the content they affect, users can understand their
relationship to the selected object.

**Problem:** Repeating several action buttons beside every item in a list can create visual clutter and make the primary
content difficult to scan. Hiding those actions reduces clutter but also reduces discoverability. If the hidden controls
are available only through pointer hovering, users on touch devices or those navigating with a keyboard may not be able
to access them.

**Solution:** Reveal a small set of relevant actions when the pointer enters an item or when that item receives keyboard
focus. Keep the controls close to the associated content and ensure that the hover region includes both the original
element and the revealed tools, preventing them from disappearing when the pointer moves toward them. Use descriptive
labels or tooltips for ambiguous icons. On touch devices, provide a visible menu button or another explicit way to
reveal the same actions. Avoid relying on hover for primary or essential operations.

**Usage:** Use this pattern in lists, email inboxes, discussion forums, messaging interfaces, file managers, and
content-management tools where each item has several secondary actions. Typical commands include Reply, Archive, Delete,
Share, and Find References. It is most appropriate when the actions are useful but do not need to remain visible at all
times.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Hover or Pop-Up Tools</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .item {
            position: relative;
            padding: 18px;
            border-bottom: 1px solid #ddd;
        }

        .tools {
            display: none;
            position: absolute;
            right: 12px;
            top: 12px;
            gap: 6px;
        }

        .item:hover .tools, .item:focus-within .tools, .item.open .tools {
            display: flex;
        }

        .tools button, .menu {
            padding: 7px 10px;
            cursor: pointer;
        }

        @media (hover: none) {
            .tools {
                display: none;
            }
        }
    </style>
</head>
<body>
<h1>Messages</h1>
<article class="item" tabindex="0">
    <strong>Project update</strong>
    <p>Alex shared the latest project progress.</p>
    <div class="tools">
        <button>Reply</button>
        <button>Archive</button>
        <button>Delete</button>
    </div>
    <button class="menu" aria-expanded="false">More actions</button>
</article>
<script>
    $(".menu").on("click", function () {
        const $item = $(this).closest(".item");
        $item.toggleClass("open");
        $(this).attr("aria-expanded", String($item.hasClass("open")));
    });
</script>
</body>
</html>
```

## 13. Skeleton Screen

**Rationale or Context:** A Skeleton Screen temporarily displays simplified representations of the content that will
appear after data has loaded. Instead of showing a completely blank area or an isolated spinner, it communicates the
expected structure of the interface through placeholders for images, headings, text, and other components. It also
reserves space for incoming content, helping prevent unexpected layout shifts.

**Problem:** A blank screen does not communicate what the application is preparing to display, while a spinner provides
no indication of the expected content structure. When elements appear without reserved space, the layout may shift
repeatedly as data arrives, disrupting reading and interaction. Users may also interpret an indefinite loading state as
a system failure.

**Solution:** Reproduce the approximate size and position of the expected content using neutral placeholder shapes.
Maintain the same overall layout as the final interface so that loaded content can replace placeholders without
significant movement. A subtle animation may indicate that loading is ongoing, but it is optional. Replace the skeleton
with actual content when available, an Empty State when no results exist, or an explanatory error state when retrieval
fails. Do not display skeleton placeholders indefinitely.

**Usage:** Use Skeleton Screens when the structure of the expected content is known, particularly in lists, profiles,
dashboards, catalogs, and card-based interfaces. They are less suitable for operations without a predictable visual
result, such as exporting a file or processing a background transaction. For very short delays, a skeleton may appear
and disappear so quickly that it creates unnecessary visual flicker.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Skeleton Screen</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            display: flex;
            gap: 16px;
            padding: 16px;
            margin-bottom: 12px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .image {
            width: 90px;
            height: 90px;
            background: #e5e7eb;
            flex-shrink: 0;
        }

        .content {
            flex: 1;
        }

        .line {
            height: 13px;
            background: #e5e7eb;
            margin: 10px 0;
            border-radius: 4px;
        }

        .short {
            width: 45%;
        }

        .medium {
            width: 70%;
        }

        .skeleton {
            animation: pulse 1.4s ease-in-out infinite;
        }

        @keyframes pulse {
            50% {
                opacity: .45;
            }
        }
    </style>
</head>
<body>
<h1>Recent Articles</h1>
<div id="content" aria-live="polite">
    <div class="card skeleton" aria-label="Loading article">
        <div class="image"></div>
        <div class="content">
            <div class="line medium"></div>
            <div class="line"></div>
            <div class="line short"></div>
        </div>
    </div>
    <div class="card skeleton" aria-label="Loading article">
        <div class="image"></div>
        <div class="content">
            <div class="line medium"></div>
            <div class="line"></div>
            <div class="line short"></div>
        </div>
    </div>
</div>
<script>
    setTimeout(function () {
        $("#content").html(
                '<article class="card"><div class="image">Article 1</div><div><h3>Design Principles</h3><p>Learn how visual hierarchy improves interfaces.</p></div></article>' +
                '<article class="card"><div class="image">Article 2</div><div><h3>Interaction Design</h3><p>Understand how users interact with applications.</p></div></article>'
        );
    }, 1800);
</script>
</body>
</html>
```

## 14. Preview

**Rationale or Context:** Preview displays an approximate or final representation of the expected result before the user
commits to an operation. It allows users to evaluate the consequences of their choices, adjust parameters, and compare
alternatives without immediately applying changes. Preview is particularly valuable when the result is difficult to
predict from configuration options or when executing the operation involves significant time, cost, or risk.

**Problem:** Users may not understand how selected settings will affect the final result. Discovering an incorrect
configuration after execution can require additional work, waste resources, or produce an outcome that cannot easily be
reversed. Descriptive option names alone may not communicate their visual or practical consequences.

**Solution:** Display the expected result in the same context as the configuration controls or in a separate preview
area. Update the preview when relevant settings change and distinguish the preview from the final applied result. Allow
users to compare the result with the original, adjust settings, and cancel without committing the operation. If the
preview is approximate, delayed, or does not represent every final detail, communicate that limitation. Provide a
clearly labeled final action such as Print, Apply, Publish, or Submit.

**Usage:** Use Preview in image editors, document formatting tools, print dialogs, product configurators, publishing
workflows, and applications where users customize an output before committing to it. It is especially useful when an
operation is expensive, difficult to reverse, or dependent on several interacting parameters. A preview should remain
synchronized with the selected settings; a stale preview can create incorrect expectations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Preview</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .layout {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 24px;
        }

        .preview {
            min-height: 200px;
            padding: 24px;
            border: 1px solid #ccc;
        }

        button, select {
            padding: 9px;
        }

        @media (max-width: 600px) {
            .layout {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<h1>Customize Your Card</h1>
<div class="layout">
    <section>
        <label for="color">Background color</label>
        <select id="color">
            <option value="#dbeafe">Blue</option>
            <option value="#dcfce7">Green</option>
            <option value="#fce7f3">Pink</option>
        </select>
        <p><label for="message">Message</label></p>
        <input id="message" value="Congratulations!"/>
        <p>
            <button id="apply">Apply changes</button>
        </p>
    </section>
    <section>
        <h2>Preview</h2>
        <div class="preview" id="preview">Congratulations!</div>
    </section>
</div>
<script>
    function updatePreview() {
        $("#preview").css("background", $("#color").val()).text($("#message").val());
    }

    $("#color, #message").on("input change", updatePreview);
    $("#apply").on("click", function () {
        $("#preview").after("<p role='status'>Changes applied.</p>");
    });
    updatePreview();
</script>
</body>
</html>
```

## 15. Copy Box

**Rationale or Context:** A Copy Box presents information in a clearly identifiable, selectable area with a convenient
command for copying its contents to the clipboard. It reduces the effort required to select and transfer text, code,
identifiers, links, configuration values, and other reusable information. The visual container communicates that the
displayed content is intended to be copied rather than edited as ordinary page text.

**Problem:** Users may need to select a specific value from a larger body of text, risking accidental inclusion of
surrounding content or omission of characters. Copying long strings, commands, code snippets, and identifiers manually
is inconvenient and error-prone. Users may also be unsure whether the content was successfully copied.

**Solution:** Display the content in a distinct, readable container and provide a clearly labeled Copy command. Preserve
whitespace and formatting when the content requires it, particularly for code and multi-line values. After activation,
provide immediate feedback such as "Copied to clipboard". Ensure that the content remains selectable and that copying is
not the only way to access it. Handle clipboard permissions or unsupported environments gracefully.

**Usage:** Use Copy Boxes for code examples, API keys, command-line instructions, reference numbers, URLs, email
addresses, and configuration values. They are particularly useful when exact character sequences matter. Avoid hiding
the actual content behind a Copy command, since users may need to inspect or select it manually.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Copy Box</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .copy-box {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 14px;
            background: #f3f4f6;
            border: 1px solid #ddd;
            border-radius: 6px;
        }

        code {
            flex: 1;
            overflow-wrap: anywhere;
        }

        button {
            padding: 8px 12px;
            cursor: pointer;
        }

        #status {
            min-height: 20px;
        }
    </style>
</head>
<body>
<h1>Installation Command</h1>
<div class="copy-box">
    <code id="command">npm install example-package</code>
    <button id="copy">Copy</button>
</div>
<p id="status" role="status" aria-live="polite"></p>
<script>
    $("#copy").on("click", async function () {
        const value = $("#command").text();
        try {
            await navigator.clipboard.writeText(value);
            $("#status").text("Copied to clipboard.");
            $(this).text("Copied");
        } catch {
            $("#status").text("Copy is unavailable. Select the command and copy it manually.");
        }
    });
</script>
</body>
</html>
```

## 16. Smart Menu Items

**Rationale or Context:** Smart Menu Items adapt their availability, presentation, or behavior to the current context.
Instead of presenting every possible command as equally relevant, the menu reflects the selected object, current
application state, or available operations. This reduces unnecessary choices and helps users identify actions that make
sense in the current situation.

**Problem:** Static menus may contain commands that are irrelevant or impossible to execute in the current context.
Users must interpret a large number of options, including commands that cannot apply to the selected object. Hiding
unavailable commands entirely can also make functionality difficult to discover, while leaving them active can lead to
confusing errors.

**Solution:** Determine which commands are relevant based on the current selection, permissions, and application state.
Present applicable commands prominently and either disable unavailable commands with a clear explanation or omit
commands that are genuinely irrelevant. Keep command labels and positions predictable where possible, so users can
develop spatial familiarity. When a command becomes available after a state change, communicate the change without
unexpectedly rearranging the entire menu.

**Usage:** Use Smart Menu Items in context menus, toolbars, file managers, editors, administrative applications, and
other interfaces where available commands depend on the selected object or current state. For example, a text editor may
enable Copy only when text is selected, while a file manager may offer Extract for an archive but not for an ordinary
text file. Avoid changing menu behavior unpredictably or making important functionality impossible to discover.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Smart Menu Items</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 540px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .menu {
            width: 240px;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        .menu button {
            display: block;
            width: 100%;
            text-align: left;
            padding: 9px;
            border: 0;
            background: white;
        }

        .menu button:disabled {
            color: #999;
        }
    </style>
</head>
<body>
<h1>File Manager</h1>
<label for="selection">Selected item</label>
<select id="selection">
    <option value="file">Text file</option>
    <option value="folder">Folder</option>
    <option value="archive">Archive</option>
</select>
<div class="menu" role="group" aria-label="File actions">
    <button id="open">Open</button>
    <button id="rename">Rename</button>
    <button id="extract">Extract archive</button>
    <button id="delete">Delete</button>
</div>
<p id="status" role="status" aria-live="polite"></p>
<script>
    function updateMenu() {
        const type = $("#selection").val();
        $("#extract").prop("disabled", type !== "archive");
        $("#open").text(type === "folder" ? "Open folder" : "Open file");
    }

    $("#selection").on("change", updateMenu);
    $(".menu button").on("click", function () {
        if (!this.disabled) $("#status").text($(this).text() + " selected.");
    });
    updateMenu();
</script>
</body>
</html>
```

## 17. Action Panel

**Rationale or Context:** An Action Panel is a dedicated area of the interface that groups commands related to the
current task, mode, or selected objects. Unlike a conventional menu that appears only when requested, an Action Panel
may remain visible or appear when a relevant selection is made. Its stable position gives users a predictable place to
find the operations available in the current context.

**Problem:** Relevant commands may be distributed across menus, toolbars, and different areas of the interface. Users
must repeatedly search for the appropriate operation and determine whether it applies to the current selection. When too
many commands are displayed simultaneously, the panel itself can become difficult to navigate and may occupy valuable
workspace.

**Solution:** Place the panel in a clearly separated and predictable area, such as a sidebar or bottom action bar.
Organize commands by purpose and distinguish primary actions from secondary or potentially destructive operations. When
actions apply to selected objects, communicate the scope explicitly, for example, "3 items selected". Keep unavailable
actions visibly disabled or explain why they cannot be used. Show only the most relevant commands directly and place
less frequent operations in an additional menu. Ensure that the panel does not obscure important content.

**Usage:** Use Action Panels in administrative systems, content-management applications, graphics editors, file
managers, and professional tools where users repeatedly perform related operations. A panel may remain visible
throughout a workflow or appear after users select one or more objects. It is especially useful when commands are easier
to understand through descriptive text than through icons alone.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Action Panel</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        .layout {
            display: grid;
            grid-template-columns: 1fr 230px;
            gap: 24px;
        }

        .panel {
            padding: 16px;
            border: 1px solid #ccc;
            border-radius: 8px;
        }

        .panel button {
            display: block;
            width: 100%;
            padding: 10px;
            margin: 7px 0;
            text-align: left;
        }

        .panel .primary {
            background: #2563eb;
            color: white;
            border: 0;
        }

        .item {
            display: block;
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }

        @media (max-width: 600px) {
            .layout {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<h1>Order Management</h1>
<div class="layout">
    <section>
        <label class="item"><input type="checkbox"> Order #1042</label>
        <label class="item"><input type="checkbox"> Order #1043</label>
        <label class="item"><input type="checkbox"> Order #1044</label>
    </section>
    <aside class="panel" aria-label="Order actions">
        <h2>Actions</h2>
        <p id="selection">0 orders selected</p>
        <button class="primary" id="print" disabled>Print labels</button>
        <button id="ship" disabled>Mark as shipped</button>
        <button id="cancel" disabled>Cancel orders</button>
    </aside>
</div>
<script>
    function updateActions() {
        const count = $(".item input:checked").length;
        $("#selection").text(count + (count === 1 ? " order selected" : " orders selected"));
        $(".panel button").prop("disabled", count === 0);
    }

    $(".item input").on("change", updateActions);
    $(".panel button").on("click", function () {
        $("#selection").text($(this).text() + " for selected orders.");
    });
</script>
</body>
</html>
```

## 18. Command History

**Rationale or Context:** Command History provides a visible record of commands or operations previously performed by
the user. It allows users to inspect earlier activity, understand what has happened, and sometimes repeat a previous
command. Unlike Multilevel Undo, which focuses on reversing changes and restoring earlier states, Command History
focuses on recording and accessing past operations. Depending on the application, the history may persist across
sessions or be limited to the current working session.

**Problem:** Users may need to repeat an operation, locate a previously executed command, or understand how the current
state was produced. Without a history mechanism, they must remember previous actions or reconstruct them manually. A
simple chronological record may still be insufficient if entries are ambiguous, difficult to search, or missing
information about their execution context.

**Solution:** Record relevant commands in chronological order and present them using meaningful descriptions,
timestamps, and contextual information where useful. Allow users to inspect, search, or repeat entries when the
operation supports it. Make clear whether selecting a history entry repeats the command, displays its details, or
restores a previous state. Preserve appropriate history across sessions when it provides value, while respecting privacy
and security requirements. Do not imply that a recorded command can necessarily be undone.

**Usage:** Use Command History in command-line environments, development tools, database clients, scientific
applications, and professional editors. Examples include shell history, MATLAB's Command History, and application panels
that record executed operations. It is particularly valuable for users who repeat complex commands or need to inspect
how a result was produced. Use a separate audit log when the primary purpose is accountability rather than personal
workflow efficiency.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Command History</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        input {
            padding: 9px;
            width: 65%;
        }

        button {
            padding: 9px 12px;
        }

        li {
            margin: 10px 0;
        }

        small {
            color: #666;
            margin-left: 8px;
        }
    </style>
</head>
<body>
<h1>Command Console</h1>
<form id="command-form">
    <input id="command" placeholder="Enter a command" required>
    <button>Run</button>
</form>
<h2>Command History</h2>
<input id="search" placeholder="Search history">
<ol id="history"></ol>
<script>
    let commands = [];

    function renderHistory() {
        const query = $("#search").val().toLowerCase();
        $("#history").empty();
        commands.filter(item => item.command.toLowerCase().includes(query)).forEach(item => {
            const $entry = $("<li>");
            $("<button>").text("Repeat").on("click", function () {
                $("#command").val(item.command);
            }).appendTo($entry);
            $entry.append(document.createTextNode(" " + item.command + " "));
            $("<small>").text(item.time).appendTo($entry);
            $("#history").append($entry);
        });
    }

    $("#command-form").on("submit", function (event) {
        event.preventDefault();
        const command = $("#command").val().trim();
        if (!command) return;
        commands.unshift({command, time: new Date().toLocaleTimeString()});
        $("#command").val("");
        renderHistory();
    });
    $("#search").on("input", renderHistory);
</script>
</body>
</html>
```

## 19. Macros

**Rationale or Context:** Macros allow users to record or compose a sequence of commands, save it under a meaningful
name, and execute the entire sequence as a single operation. They automate repetitive workflows by combining smaller
actions into a reusable procedure. A macro may be created by recording user interactions or by explicitly defining its
commands, parameters, and execution conditions.

**Problem:** Repeating the same sequence of operations manually consumes time and increases the likelihood of mistakes
or omitted steps. Users may need to remember the correct order of commands and reproduce it consistently across many
files, records, or documents. However, a macro can also repeat an incorrect operation across a large number of items if
its behavior and scope are not understood.

**Solution:** Allow users to record or compose a sequence of operations and save it under a descriptive name. Clearly
distinguish recording states such as Start Recording, Recording, and Stop Recording. Provide a way to inspect and, where
possible, edit the recorded steps before reuse. Before execution, communicate what the macro does and which data it will
affect. For long-running or large-scale operations, provide progress information, cancellation, and meaningful error
reporting. Explain which operations completed successfully and which failed, and provide recovery mechanisms when
possible.

**Usage:** Use Macros in spreadsheets, image editors, document-processing applications, development tools, and other
environments where users repeatedly perform the same sequence of operations. They are most effective when the workflow
is predictable and does not require a new decision at every step. Before applying a macro to many files or records,
users should verify its steps, input scope, and destination. Macros are related to Keyboard Shortcuts, Command History,
and Action Panels, but automate a sequence of commands rather than merely providing faster access to an individual
operation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Macros</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        button {
            padding: 9px 13px;
            margin: 4px;
        }

        #steps {
            padding-left: 22px;
        }

        #status {
            margin-top: 16px;
        }
    </style>
</head>
<body>
<h1>Macro Recorder</h1>
<label for="name">Macro name</label>
<input id="name" value="Prepare Results">
<div>
    <button id="record">Start recording</button>
    <button id="stop" disabled>Stop recording</button>
    <button id="run" disabled>Run macro</button>
</div>
<h2>Recorded Steps</h2>
<ol id="steps"></ol>
<p id="status" role="status" aria-live="polite">No macro recorded.</p>
<div>
    <button class="action" data-action="Sort by student ID">Sort by student ID</button>
    <button class="action" data-action="Calculate total points">Calculate total points</button>
    <button class="action" data-action="Highlight failing grades">Highlight failing grades</button>
</div>
<script>
    let recording = false;
    let steps = [];
    $("#record").on("click", function () {
        recording = true;
        steps = [];
        $("#steps").empty();
        $("#status").text("Recording macro...");
        $("#record").prop("disabled", true);
        $("#stop").prop("disabled", false);
        $("#run").prop("disabled", true);
    });
    $("#stop").on("click", function () {
        recording = false;
        $("#status").text("Macro saved: " + $("#name").val());
        $("#record").prop("disabled", false);
        $("#stop").prop("disabled", true);
        $("#run").prop("disabled", steps.length === 0);
    });
    $(".action").on("click", function () {
        const action = $(this).data("action");
        $("#status").text("Executed: " + action);
        if (recording) {
            steps.push(action);
            $("<li>").text(action).appendTo("#steps");
        }
    });
    $("#run").on("click", function () {
        $("#status").text("Running " + $("#name").val() + ": " + steps.join(" → "));
    });
</script>
</body>
</html>
```
