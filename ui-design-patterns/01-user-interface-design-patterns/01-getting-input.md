# Getting Input

Getting user input is a fundamental part of interactive interface design. Input patterns help users provide information,
make selections, perform actions, and complete tasks with minimal effort and confusion. The appropriate pattern depends
on the type of information being requested, the complexity of the task, and the context in which the interaction takes
place.

## Forms

### 1. Drag and Drop

**Rationale or Context:** Drag and drop allows users to manipulate interface elements directly by moving them from one
location to another. It is useful when the relationship between the source and destination is visually apparent and
direct manipulation is more intuitive than using conventional controls.

**Problem:** Users may need to rearrange items, move files, or assign elements to different groups. Requiring them to
select an item and then choose a separate destination can make these interactions unnecessarily complicated.

**Solution:** Allow users to select an element and drag it to a designated drop target. Provide visual feedback to
indicate valid drop locations and confirm when the operation succeeds.

**Usage:** Use drag and drop for reordering lists, organizing content, uploading files, and moving items between groups.
Provide an alternative interaction for users who cannot or prefer not to use a mouse.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Drag and Drop</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        .item {
            padding: 10px;
            margin: 5px;
            background: #eee;
            cursor: grab;
        }

        #target {
            padding: 20px;
            border: 2px dashed #888;
            min-height: 50px;
        }
    </style>
</head>
<body>
<div class="item" draggable="true">Item A</div>
<div class="item" draggable="true">Item B</div>
<div id="target">Drop items here</div>

<script>
    let draggedItem;

    $(".item").on("dragstart", function (event) {
        draggedItem = this;
        event.originalEvent.dataTransfer.setData("text/plain", $(this).text());
    });

    $("#target").on("dragover", function (event) {
        event.preventDefault();
    });

    $("#target").on("drop", function (event) {
        event.preventDefault();

        if (draggedItem) {
            $(this).append(draggedItem);
            draggedItem = null;
        }
    });
</script>
</body>
</html>
```

### 2. Structured Format

**Rationale or Context:** Some information follows a predictable structure, such as dates, telephone numbers, postal
codes, or identification numbers. Presenting input fields according to that structure helps users understand the
expected format.

**Problem:** Users may enter information in inconsistent or invalid formats when a single unrestricted field is used.

**Solution:** Divide the input into meaningful parts or guide users through a predefined format. Validate the individual
components and provide clear instructions about the expected values.

**Usage:** Use structured input when the information has a fixed or strongly predictable format. Avoid unnecessary
segmentation when users can enter the information more easily in a single field.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Structured Format</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label>Date of birth:</label>
<input id="day" type="text" maxlength="2" size="2" placeholder="DD">
/
<input id="month" type="text" maxlength="2" size="2" placeholder="MM">
/
<input id="year" type="text" maxlength="4" size="4" placeholder="YYYY">

<button id="submit">Validate</button>
<p id="result"></p>

<script>
    const fields = $("#day, #month, #year");

    fields.on("input", function () {
        this.value = this.value.replace(/\D/g, "");

        if (this.value.length === this.maxLength) {
            $(this).nextAll("input").first().trigger("focus");
        }
    });

    $("#submit").on("click", function () {
        const day = Number($("#day").val());
        const month = Number($("#month").val());
        const year = Number($("#year").val());

        const valid =
                day >= 1 && day <= 31 &&
                month >= 1 && month <= 12 &&
                year >= 1900 && year <= 2100;

        $("#result").text(valid ? "Date format is valid." : "Enter a valid date.");
    });
</script>
</body>
</html>
```

### 3. Keyboard Shortcuts

**Rationale or Context:** Keyboard shortcuts allow users to perform frequent actions without navigating through menus or
using a mouse. They can make interfaces more efficient for users who regularly perform the same operations.

**Problem:** Requiring users to navigate through interface controls for every action can interrupt their workflow,
particularly in applications with many repetitive operations.

**Solution:** Assign keyboard combinations to common actions and communicate their availability through interface hints
or documentation. Avoid overriding standard browser and operating-system shortcuts unnecessarily.

**Usage:** Use keyboard shortcuts in productivity applications, editors, dashboards, and other interfaces where users
frequently repeat the same actions. Ensure that shortcuts do not interfere with normal text input.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Keyboard Shortcuts</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="task" placeholder="Enter a task">
<button id="add">Add task</button>
<ul id="tasks"></ul>

<p>Shortcut: Ctrl + Enter to add a task.</p>

<script>
    function addTask() {
        const value = $("#task").val().trim();

        if (value) {
            $("<li>").text(value).appendTo("#tasks");
            $("#task").val("").trigger("focus");
        }
    }

    $("#add").on("click", addTask);

    $("#task").on("keydown", function (event) {
        if (event.ctrlKey && event.key === "Enter") {
            event.preventDefault();
            addTask();
        }
    });
</script>
</body>
</html>
```

### 4. Rule Builder

**Rationale or Context:** A rule builder allows users to construct conditions through interface controls instead of
writing expressions or queries manually. It makes complex filtering and configuration tasks accessible to users who may
not understand the underlying syntax.

**Problem:** Users may need to define multiple conditions or combine criteria, but manually writing those rules can be
difficult and error-prone.

**Solution:** Provide controls for selecting fields, operators, and values. Allow users to add, remove, and combine
conditions through a visual interface.

**Usage:** Use rule builders in search filters, automation tools, reporting systems, access-control configuration, and
other applications that require user-defined conditions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Rule Builder</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div id="rules">
    <div class="rule">
        <select>
            <option value="age">Age</option>
            <option value="name">Name</option>
            <option value="status">Status</option>
        </select>

        <select>
            <option value="equals">Equals</option>
            <option value="greater">Greater than</option>
            <option value="contains">Contains</option>
        </select>

        <input type="text" placeholder="Value">
        <button class="remove">Remove</button>
    </div>
</div>

<button id="add">Add rule</button>

<script>
    $("#add").on("click", function () {
        const rule = $(".rule").first().clone();

        rule.find("input").val("");
        rule.appendTo("#rules");
    });

    $("#rules").on("click", ".remove", function () {
        if ($(".rule").length > 1) {
            $(this).closest(".rule").remove();
        }
    });
</script>
</body>
</html>
```

### 5. Captcha

**Rationale or Context:** CAPTCHA (Completely Automated Public Turing test to tell Computers and Humans Apart) is used
to distinguish human users from automated programs. It introduces a verification step before allowing certain actions.

**Problem:** Automated bots can abuse forms, create fake accounts, submit spam, or repeatedly access services.

**Solution:** Require users to complete a verification challenge before proceeding. Modern implementations commonly use
third-party CAPTCHA services that evaluate user interactions and provide a verification token that must be validated by
the server.

**Usage:** Use CAPTCHA when automated abuse is a realistic concern, particularly for registration forms, login attempts,
public submissions, and other exposed endpoints. A client-side challenge alone does not provide meaningful security
because its validation can be bypassed.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Captcha Demo</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>What is 4 + 3?</p>

<input id="answer" type="number">
<button id="verify">Verify</button>

<p id="result"></p>

<script>
    $("#verify").on("click", function () {
        const valid = Number($("#answer").val()) === 7;

        $("#result").text(
                valid ? "Challenge completed." : "Incorrect answer."
        );
    });
</script>
</body>
</html>
```

*Implementation note: This is an educational demonstration of a challenge interaction, not a secure CAPTCHA. Production
CAPTCHA verification must be performed on the server using a trusted CAPTCHA provider.*

### 6. Inplace Editor

**Rationale or Context:** An inplace editor allows users to modify content directly where it is displayed instead of
navigating to a separate editing page or form.

**Problem:** Moving between display and editing screens for small changes introduces unnecessary navigation and
interrupts the user's workflow.

**Solution:** Make displayed content editable through an explicit action. Replace the display element with an input or
editing control, then provide options to save or cancel the change.

**Usage:** Use inplace editing for short text values, titles, descriptions, profile information, and other content that
users may need to update frequently. Avoid it for complex forms or substantial content editing.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inplace Editor</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="name">John Smith</p>
<button id="edit">Edit</button>

<script>
    $("#edit").on("click", function () {
        const original = $("#name").text();

        const input = $("<input>", {
            type: "text",
            value: original
        });

        const save = $("<button>").text("Save");
        const cancel = $("<button>").text("Cancel");

        $("#name").replaceWith(input);
        $(this).replaceWith(save, cancel);

        save.on("click", function () {
            const value = input.val().trim() || original;

            input.replaceWith($("<p>", {
                id: "name",
                text: value
            }));

            save.add(cancel).replaceWith(
                    $("<button>", {id: "edit", text: "Edit"})
            );
        });

        cancel.on("click", function () {
            input.replaceWith($("<p>", {
                id: "name",
                text: original
            }));

            save.add(cancel).replaceWith(
                    $("<button>", {id: "edit", text: "Edit"})
            );
        });
    });
</script>
</body>
</html>
```

### 7. Preview

**Rationale or Context:** A preview allows users to see how entered information or created content will appear before
submitting or publishing it.

**Problem:** Users may not know how their input will be presented after submission. This uncertainty can lead to
formatting mistakes and unwanted results.

**Solution:** Display an updated representation of the user's input alongside the editing controls. Update the preview
as the user makes changes.

**Usage:** Use previews for messages, documents, formatted text, images, posts, and other content where the final
appearance matters. Treat user-provided content safely rather than inserting untrusted input as executable HTML.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Preview</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<textarea id="content" placeholder="Write something..."></textarea>

<h3>Preview</h3>
<div id="preview"></div>

<script>
    $("#content").on("input", function () {
        $("#preview").text($(this).val());
    });
</script>
</body>
</html>
```

### 8. Autosave

**Rationale or Context:** Autosave automatically preserves user input as it changes, reducing the need for users to
remember to save their work manually.

**Problem:** Users can lose their work if they forget to save, navigate away from a page, or experience an unexpected
interruption.

**Solution:** Save changes automatically after a short period of inactivity or when relevant input events occur. Provide
feedback indicating whether the latest changes have been saved.

**Usage:** Use autosave in editors, forms, configuration screens, and applications where users enter information over an
extended period. Production implementations should persist data on the server and handle failed requests, concurrent
changes, and recovery.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Autosave</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<textarea id="content" placeholder="Start writing..."></textarea>
<p id="status">Not saved</p>

<script>
    let timer;

    $("#content").on("input", function () {
        $("#status").text("Saving...");

        clearTimeout(timer);

        timer = setTimeout(function () {
            localStorage.setItem("draft", $("#content").val());
            $("#status").text("Saved");
        }, 500);
    });

    $("#content").val(localStorage.getItem("draft") || "");
</script>
</body>
</html>
```

### 9. Password Strength Meter

**Rationale or Context:** A password strength meter gives users immediate feedback about the relative strength of a
password while they are creating it.

**Problem:** Users may choose weak passwords without understanding the requirements or characteristics that make a
password more resistant to guessing.

**Solution:** Evaluate password characteristics as the user types and display a strength indicator with relevant
feedback. Explain which requirements are not yet satisfied.

**Usage:** Use password strength meters during account registration and password changes. Do not treat a client-side
strength score as a security guarantee or replace server-side password policy enforcement.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Password Strength Meter</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="password" type="password" placeholder="Enter password">
<p id="strength">Strength: Not evaluated</p>

<script>
    $("#password").on("input", function () {
        const password = $(this).val();
        let score = 0;

        if (password.length >= 8) score++;
        if (/[a-z]/.test(password)) score++;
        if (/[A-Z]/.test(password)) score++;
        if (/\d/.test(password)) score++;
        if (/[^a-zA-Z0-9]/.test(password)) score++;

        const labels = [
            "Very weak",
            "Weak",
            "Fair",
            "Good",
            "Strong",
            "Very strong"
        ];

        $("#strength").text("Strength: " + labels[score]);
    });
</script>
</body>
</html>
```

### 10. Fill in the Blanks

**Rationale or Context:** Fill in the blanks presents users with incomplete text or statements and asks them to provide
the missing information. It is useful when the input must fit a specific context or sentence structure.

**Problem:** Users may need to provide information in a predefined structure, but a conventional form does not always
communicate how that information relates to the surrounding content.

**Solution:** Display text containing one or more missing values and provide input controls at the appropriate
positions. Validate the entered values and communicate whether the answers are correct.

**Usage:** Use this pattern in educational applications, quizzes, guided configuration, templates, and other
interactions where users complete predefined statements.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Fill in the Blanks</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>
    The capital of France is
    <input id="answer" type="text">
    .
</p>

<button id="check">Check answer</button>
<p id="result"></p>

<script>
    $("#check").on("click", function () {
        const answer = $("#answer").val().trim().toLowerCase();

        $("#result").text(
                answer === "paris" ? "Correct!" : "Try again."
        );
    });
</script>
</body>
</html>
```

### 11. WYSIWYG

**Rationale or Context:** WYSIWYG (What You See Is What You Get) editors allow users to create and format content while
viewing an approximation of its final appearance.

**Problem:** Users may need to produce formatted content but lack the technical knowledge required to write markup or
formatting instructions manually.

**Solution:** Provide an editing area with formatting controls that apply changes directly to the displayed content. The
editor should represent the final output as closely as practical.

**Usage:** Use WYSIWYG editors for rich-text content such as articles, descriptions, announcements, and messages.
Production implementations should sanitize submitted content and account for differences between the editor and final
rendering environment.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>WYSIWYG Editor</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button data-command="bold">Bold</button>
<button data-command="italic">Italic</button>
<button data-command="underline">Underline</button>

<div id="editor" contenteditable="true"
     style="border: 1px solid #888; padding: 10px; min-height: 100px;">
    Start editing this text...
</div>

<script>
    $("button[data-command]").on("click", function () {
        document.execCommand($(this).data("command"), false, null);
        $("#editor").trigger("focus");
    });
</script>
</body>
</html>
```

*Implementation note: `document.execCommand()` is deprecated but remains available in many browsers for simple
demonstrations. Production editors should use a maintained rich-text editing library.*

### 12. Input Feedback

**Rationale or Context:** Input feedback communicates the current state of a field while users are entering information.
It helps users understand whether their input is valid and whether additional action is required.

**Problem:** Without immediate feedback, users may only discover input errors after submitting a form, making correction
more difficult.

**Solution:** Validate input as the user interacts with the field and display relevant feedback, such as validation
messages, character counts, or success indicators.

**Usage:** Use input feedback for required fields, format validation, length restrictions, and other input constraints.
Avoid displaying errors before users have had a reasonable opportunity to enter information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Input Feedback</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="username">Username:</label>
<input id="username" type="text" maxlength="20">

<p id="feedback">Enter at least 3 characters.</p>
<p id="count">0 / 20</p>

<script>
    $("#username").on("input", function () {
        const value = $(this).val();

        $("#count").text(value.length + " / 20");

        if (value.length < 3) {
            $("#feedback").text("Username is too short.");
        } else {
            $("#feedback").text("Username looks valid.");
        }
    });
</script>
</body>
</html>
```

### 13. Calendar Picker

**Rationale or Context:** A calendar picker allows users to select dates through a visual calendar instead of entering
date values manually.

**Problem:** Manually entering dates can result in formatting errors, invalid values, or uncertainty about the available
dates.

**Solution:** Provide a calendar interface that allows users to navigate dates and select an appropriate value. Apply
restrictions when certain dates are unavailable.

**Usage:** Use calendar pickers for appointments, reservations, deadlines, travel dates, and other date-based input.
Native browser date controls are suitable when a custom calendar interface is unnecessary.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Calendar Picker</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="date">Select a date:</label>
<input id="date" type="date">

<p id="result"></p>

<script>
    $("#date").on("change", function () {
        $("#result").text(
                $(this).val()
                        ? "Selected date: " + $(this).val()
                        : "No date selected."
        );
    });
</script>
</body>
</html>
```

### 14. Morphing Controls

**Rationale or Context:** Morphing controls change their appearance or behavior in response to user interaction. A
single control can represent different states of an action without requiring a separate interface element for each
state.

**Problem:** Displaying separate controls for related actions or states can consume space and make interfaces more
visually complex.

**Solution:** Transform a control into another state when the user interacts with it. The transition should communicate
the new state and preserve a clear way to continue or reverse the interaction.

**Usage:** Use morphing controls for actions such as switching between search and search-input states, expanding compact
actions into forms, or changing a button into a confirmation state. Ensure that the control's changing purpose remains
understandable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Morphing Control</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="control">Search</button>

<script>
    $("#control").on("click", function () {
        if ($(this).data("expanded")) {
            const value = $("#search").val();

            $(this).replaceWith(
                    $("<button>", {
                        id: "control",
                        text: "Search"
                    })
            );

            $("#search").remove();

            if (value) {
                $("<p>").text("Searching for: " + value).insertAfter("button");
            }
        } else {
            $(this).data("expanded", true);

            $(this).replaceWith(
                    $("<input>", {
                        id: "search",
                        type: "search",
                        placeholder: "Enter search term..."
                    }).add(
                            $("<button>", {
                                id: "control",
                                text: "Submit"
                            })
                    )
            );
        }
    });
</script>
</body>
</html>
```

### 15. Expandable Input

**Rationale or Context:** An expandable input starts in a compact state and provides more space when users interact with
it. This allows interfaces to preserve screen space while keeping input controls accessible.

**Problem:** Permanently displaying large input fields can make an interface unnecessarily crowded, particularly when
those fields are used only occasionally.

**Solution:** Display a compact control that expands when focused or activated. Provide sufficient space for the
expected input and allow the control to return to its original state when appropriate.

**Usage:** Use expandable inputs for search fields, optional filters, and secondary input controls in space-constrained
interfaces. Ensure that expansion does not obscure important content or make the field difficult to discover.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Expandable Input</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        #search {
            width: 100px;
            transition: width 0.3s;
        }

        #search:focus {
            width: 250px;
        }
    </style>
</head>
<body>
<input id="search" type="search" placeholder="Search">

<script>
    $("#search").on("focusout", function () {
        if (!$(this).val()) {
            $(this).val("");
        }
    });
</script>
</body>
</html>
```

### 16. Settings

**Rationale or Context:** Settings allow users to configure application behavior according to their preferences. They
provide a dedicated place for controlling options that affect how the application works or appears.

**Problem:** Users may need to adjust application behavior, but exposing every configuration option directly in the main
interface can make it cluttered and difficult to use.

**Solution:** Group related configuration options in a dedicated settings interface. Use controls appropriate to each
option, such as checkboxes, radio buttons, selectors, and input fields.

**Usage:** Use settings for preferences such as notifications, display options, language, privacy, and application
behavior. Provide clear descriptions and apply changes consistently.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Settings</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label>
    <input id="notifications" type="checkbox">
    Enable notifications
</label>

<p id="status"></p>

<script>
    const saved = localStorage.getItem("notifications");

    $("#notifications").prop("checked", saved === "true");

    $("#notifications").on("change", function () {
        const enabled = $(this).is(":checked");

        localStorage.setItem("notifications", enabled);
        $("#status").text(
                enabled ? "Notifications enabled." : "Notifications disabled."
        );
    });
</script>
</body>
</html>
```

### 17. Forgiving Format

**Rationale or Context:** Forgiving format allows users to enter information without requiring them to follow an exact
formatting convention. The interface interprets or normalizes the input into the format expected by the application.

**Problem:** Users may understand the information being requested but enter it using different separators, spacing, or
formatting conventions. Strict input requirements can cause unnecessary validation errors.

**Solution:** Accept reasonable variations in input and normalize them automatically. Preserve the user's intended value
while presenting it in a consistent format.

**Usage:** Use forgiving formats for telephone numbers, dates, currency, postal codes, and other information where
multiple input formats represent the same underlying value. Do not silently change information in ways that could alter
its meaning.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Forgiving Format</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="phone">Phone number:</label>
<input id="phone" type="tel" placeholder="Enter phone number">

<script>
    $("#phone").on("blur", function () {
        const digits = $(this).val().replace(/\D/g, "");

        if (digits.length === 10) {
            $(this).val(
                    "(" + digits.slice(0, 3) + ") " +
                    digits.slice(3, 6) + "-" +
                    digits.slice(6)
            );
        }
    });
</script>
</body>
</html>
```

### 18. Undo

**Rationale or Context:** Undo allows users to reverse an action and restore a previous state. It provides a safety
mechanism for operations that may otherwise be difficult or impossible to correct.

**Problem:** Users can make mistakes or change their minds after performing an action. Without a way to reverse the
operation, they may need to repeat work or manually restore the previous state.

**Solution:** Preserve the state before an action is performed and provide an undo control that restores that state.
Communicate when an action has been reversed.

**Usage:** Use undo for editing, deleting, moving, formatting, and other operations where reversing an action is useful.
For complex applications, maintain an action history rather than storing only a single previous state.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Undo</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="text" value="Original text">
<button id="change">Change</button>
<button id="undo" disabled>Undo</button>

<script>
    let previousValue;

    $("#change").on("click", function () {
        previousValue = $("#text").val();

        $("#text").val("Updated text");
        $("#undo").prop("disabled", false);
    });

    $("#undo").on("click", function () {
        $("#text").val(previousValue);
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### 19. Input Prompt

**Rationale or Context:** An input prompt provides instructions, examples, or contextual guidance that helps users
understand what information they should enter.

**Problem:** Users may be uncertain about the expected input, particularly when a field requires a specific value or
format that is not immediately obvious.

**Solution:** Display a concise prompt near the input field. The prompt may include an example, explanation, or
instruction that clarifies the expected information.

**Usage:** Use input prompts when additional context can prevent mistakes or reduce uncertainty. Keep instructions
visible when users need them and avoid relying exclusively on placeholder text, which disappears when users start
typing.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Input Prompt</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="email">Email address:</label>
<input id="email" type="email" placeholder="name@example.com">

<p id="help">Enter a valid email address, for example name@example.com.</p>

<script>
    $("#email").on("focus", function () {
        $("#help").show();
    });

    $("#email").on("blur", function () {
        if (!$(this).val()) {
            $("#help").hide();
        }
    });
</script>
</body>
</html>
```

### 20. Good Defaults

**Rationale or Context:** Good defaults provide users with preselected or automatically populated values that are
appropriate for the most common situations. They reduce the amount of information users must enter manually.

**Problem:** Requiring users to configure every option or enter values that can reasonably be anticipated increases
interaction effort and can make routine tasks slower.

**Solution:** Select sensible initial values based on common usage, available context, or established preferences. Allow
users to change those values whenever necessary.

**Usage:** Use good defaults for common settings, form selections, dates, and configuration options. Defaults should be
relevant and safe; do not assume that a common choice is appropriate for every user.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Good Defaults</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="country">Country:</label>

<select id="country">
    <option value="MK" selected>North Macedonia</option>
    <option value="DE">Germany</option>
    <option value="FR">France</option>
    <option value="US">United States</option>
</select>

<p id="result"></p>

<script>
    $("#country").on("change", function () {
        $("#result").text("Selected country: " + $(this).val());
    }).trigger("change");
</script>
</body>
</html>
```

## Explaining the Process

### 21. Wizard

**Rationale or Context:** A wizard divides a complex task into a sequence of smaller, manageable steps. Each step
focuses on a limited set of information or decisions, helping users complete a process progressively.

**Problem:** Presenting all fields and decisions on a single screen can overwhelm users, particularly when a task
contains multiple stages or depends on information entered earlier.

**Solution:** Divide the process into ordered steps and display only the information relevant to the current step.
Provide navigation controls that allow users to proceed, return to previous steps, and review their input before
completion.

**Usage:** Use wizards for registration, onboarding, checkout, configuration, and other multi-stage processes. Avoid
unnecessary steps and preserve entered information when users navigate backward.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Wizard</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div class="step">
    <h3>Step 1: Personal information</h3>
    <input id="name" placeholder="Name">
</div>

<div class="step" style="display:none">
    <h3>Step 2: Contact information</h3>
    <input id="email" type="email" placeholder="Email">
</div>

<div class="step" style="display:none">
    <h3>Step 3: Confirmation</h3>
    <p>Review your information and submit.</p>
</div>

<button id="previous" disabled>Previous</button>
<button id="next">Next</button>

<p id="status"></p>

<script>
    let currentStep = 0;
    const steps = $(".step");

    function showStep() {
        steps.hide().eq(currentStep).show();

        $("#previous").prop("disabled", currentStep === 0);
        $("#next").text(
                currentStep === steps.length - 1 ? "Finish" : "Next"
        );

        $("#status").text(
                "Step " + (currentStep + 1) + " of " + steps.length
        );
    }

    $("#next").on("click", function () {
        if (currentStep === steps.length - 1) {
            alert("Process completed.");
            return;
        }

        currentStep++;
        showStep();
    });

    $("#previous").on("click", function () {
        if (currentStep > 0) {
            currentStep--;
            showStep();
        }
    });

    showStep();
</script>
</body>
</html>
```

### 22. Inline Help Box

**Rationale or Context:** An inline help box displays contextual assistance close to the interface element or task it
explains. Users can access guidance without navigating to a separate help page.

**Problem:** Users may need clarification while completing a task, but external documentation or general help pages can
interrupt their workflow and make relevant information difficult to find.

**Solution:** Place concise explanations, instructions, or examples near the relevant control. The help content can
remain visible or appear when users focus on or interact with the associated element.

**Usage:** Use inline help for fields with non-obvious requirements, advanced settings, unfamiliar terminology, and
controls that need additional explanation. Keep the content relevant to the immediate task.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inline Help Box</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="password">Password:</label>
<input id="password" type="password">

<div id="help" style="display:none">
    Use at least 8 characters.
</div>

<script>
    $("#password").on("focus", function () {
        $("#help").show();
    });

    $("#password").on("blur", function () {
        $("#help").hide();
    });
</script>
</body>
</html>
```

### 23. Steps Left

**Rationale or Context:** Steps Left communicates how many steps remain before a process is complete. It helps users
understand the expected effort and their progress through a multi-stage task.

**Problem:** When users cannot determine how much work remains, they may become uncertain about the duration or
complexity of a process.

**Solution:** Display the current step and the number of remaining steps. Update the indicator as users progress through
the process.

**Usage:** Use Steps Left in onboarding, registration, checkout, and other sequential workflows. Keep the indicator
accurate and avoid presenting misleading progress information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Steps Left</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="progress"></p>

<button id="next">Complete current step</button>

<script>
    const totalSteps = 4;
    let currentStep = 1;

    function updateProgress() {
        const remaining = totalSteps - currentStep;

        $("#progress").text(
                remaining === 0
                        ? "All steps completed."
                        : remaining + " steps left."
        );
    }

    $("#next").on("click", function () {
        if (currentStep < totalSteps) {
            currentStep++;
            updateProgress();
        }

        if (currentStep === totalSteps) {
            $(this).prop("disabled", true);
        }
    });

    updateProgress();
</script>
</body>
</html>
```

### 24. Completeness Meter

**Rationale or Context:** A completeness meter communicates how much of a task, profile, or form has been completed. It
provides a visible indication of progress and helps users identify remaining information.

**Problem:** Users may not know which parts of a form or profile are incomplete, especially when information is
distributed across multiple fields or sections.

**Solution:** Calculate completion based on defined requirements and display the result using a percentage, progress
bar, or other visual indicator. Update the meter as users provide the required information.

**Usage:** Use completeness meters for profiles, onboarding, multi-field forms, and other tasks where partial completion
is meaningful. Define completion criteria clearly so that the displayed progress accurately reflects the task's
requirements.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Completeness Meter</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input class="required" placeholder="Name">
<input class="required" placeholder="Email">
<input class="required" placeholder="Phone">

<p id="progress"></p>
<progress id="meter" value="0" max="100"></progress>

<script>
    $(".required").on("input", function () {
        const total = $(".required").length;

        const completed = $(".required").filter(function () {
            return $(this).val().trim() !== "";
        }).length;

        const percentage = Math.round(completed / total * 100);

        $("#meter").val(percentage);
        $("#progress").text(percentage + "% complete");
    }).first().trigger("input");
</script>
</body>
</html>
```

## Community Driven

### 25. Pay To Promote

**Rationale or Context:** Pay To Promote allows users or content owners to pay for increased visibility or placement
within a platform. It introduces a paid promotion mechanism alongside ordinary content discovery and ranking.

**Problem:** Users may want to increase the visibility of their content, products, or submissions beyond what organic
ranking or community engagement provides.

**Solution:** Provide promotion options with clearly defined prices, durations, and expected benefits. Allow users to
select a promotion option and complete the associated payment process.

**Usage:** Use paid promotion in marketplaces, content platforms, directories, and other services where increased
visibility can be offered as a paid feature. Clearly distinguish promoted content from organic results and disclose the
conditions of promotion.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Pay To Promote</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="plan">Promotion duration:</label>

<select id="plan">
    <option value="5">1 day - $5</option>
    <option value="12">3 days - $12</option>
    <option value="25">7 days - $25</option>
</select>

<p id="price"></p>
<button id="promote">Continue to payment</button>

<script>
    function updatePrice() {
        $("#price").text("Total: $" + $("#plan").val());
    }

    $("#plan").on("change", updatePrice);

    $("#promote").on("click", function () {
        alert("Continue to a secure payment provider.");
    });

    updatePrice();
</script>
</body>
</html>
```

*Implementation note: This example demonstrates selecting a promotion option and displaying its price. Actual payment
processing requires a payment provider, server-side validation, and secure handling of payment events.*

### 26. Rate Content

**Rationale or Context:** Rate Content allows users to evaluate content, products, services, or other contributions
using a predefined rating scale. Ratings provide feedback and can help other users assess the quality or relevance of an
item.

**Problem:** Users may need a way to express their opinion about content, while other users may benefit from aggregated
evaluations when making decisions.

**Solution:** Provide a rating control, such as stars or a numerical scale, and allow users to submit their evaluation.
Display the resulting rating or aggregated score where appropriate.

**Usage:** Use content ratings in product reviews, media platforms, service directories, and community-driven
applications. Define the rating scale clearly and prevent duplicate or abusive submissions where necessary.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Rate Content</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>Rate this content:</p>

<div id="rating">
    <button data-value="1">1</button>
    <button data-value="2">2</button>
    <button data-value="3">3</button>
    <button data-value="4">4</button>
    <button data-value="5">5</button>
</div>

<p id="result"></p>

<script>
    $("#rating").on("click", "button", function () {
        const rating = $(this).data("value");

        $("#result").text("You rated this content " + rating + " out of 5.");
    });
</script>
</body>
</html>
```

*Implementation note: The example records the user's selection in the interface only. A production rating system must
persist ratings, enforce its voting rules, and calculate aggregate results on the server.*

### 27. Vote To Promote

**Rationale or Context:** Vote To Promote allows community members to influence the visibility or ranking of content
through voting. Contributions that receive sufficient support can be given greater prominence.

**Problem:** Platforms may need a way for communities to collectively determine which submissions deserve more
visibility, rather than relying exclusively on automated ranking or editorial selection.

**Solution:** Provide a voting control that allows eligible users to support a submission. Use the accumulated votes as
an input into the platform's promotion or ranking mechanism.

**Usage:** Use voting systems in community platforms, discussion boards, idea portals, and content discovery systems.
Define voting rules clearly and implement protections against duplicate voting and manipulation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Vote To Promote</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Community suggestion</h3>
<p>Improve the search functionality.</p>

<button id="vote">Vote to promote</button>
<p id="count">Votes: 0</p>

<script>
    let votes = 0;

    $("#vote").on("click", function () {
        votes++;

        $("#count").text("Votes: " + votes);
        $(this).prop("disabled", true).text("Voted");
    });
</script>
</body>
</html>
```

*Implementation note: This is a local interaction demonstration. A production voting system requires server-side vote
storage, user eligibility checks, duplicate-vote prevention, and appropriate abuse protection.*

### 28. Wiki

**Rationale or Context:** A wiki allows users to collaboratively create, edit, and maintain shared content. Information
can be updated by multiple contributors rather than being controlled exclusively by a single author.

**Problem:** Shared knowledge can become outdated or fragmented when users cannot easily contribute corrections,
additions, or improvements.

**Solution:** Provide an editable content space where authorized users can create and modify pages. Preserve changes and
make the resulting information available to other users.

**Usage:** Use wikis for documentation, knowledge bases, collaborative reference material, and community-maintained
information. Production implementations should include access control, revision history, conflict handling, and
moderation where appropriate.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Wiki</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h2>Shared Knowledge Page</h2>

<div id="content" contenteditable="true">
    This is a simple wiki page. Select this text and edit it.
</div>

<button id="save">Save changes</button>
<p id="status"></p>

<script>
    $("#content").html(
            localStorage.getItem("wikiContent") ||
            $("#content").html()
    );

    $("#save").on("click", function () {
        localStorage.setItem("wikiContent", $("#content").html());
        $("#status").text("Changes saved locally.");
    });
</script>
</body>
</html>
```

*Implementation note: This example demonstrates local editing and persistence in the browser. A collaborative wiki
requires server-side storage, authentication, revision history, and mechanisms for handling simultaneous edits.*

### 29. Flagging & Reporting

**Rationale or Context:** Flagging and Reporting allows users to identify content or behavior that may violate platform
rules or community standards. It provides a mechanism for users to bring potentially harmful or inappropriate material
to the attention of moderators.

**Problem:** Platforms that rely on user-generated content may contain spam, abusive material, misinformation, or other
content that requires review. Without a reporting mechanism, users may have no practical way to notify the platform.

**Solution:** Provide a reporting action associated with relevant content. Allow users to select a reason and optionally
provide additional information. Submit the report for review by the platform's moderation system.

**Usage:** Use reporting controls in forums, social networks, marketplaces, review platforms, and other services that
host user-generated content. Make the reporting process accessible and protect it against abuse. Clearly communicate
what happens after a report is submitted.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Flagging and Reporting</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>Example community post</p>

<button id="report">Report content</button>

<div id="form" style="display:none">
    <label for="reason">Reason:</label>

    <select id="reason">
        <option value="">Select a reason</option>
        <option value="spam">Spam</option>
        <option value="abuse">Abusive content</option>
        <option value="other">Other</option>
    </select>

    <textarea id="details" placeholder="Additional details"></textarea>

    <button id="submit">Submit report</button>
</div>

<p id="status"></p>

<script>
    $("#report").on("click", function () {
        $("#form").show();
    });

    $("#submit").on("click", function () {
        const reason = $("#reason").val();

        if (!reason) {
            $("#status").text("Please select a reason.");
            return;
        }

        $("#status").text("Report submitted for review.");
        $("#form").hide();
    });
</script>
</body>
</html>
```
