# Screen Layout Patterns

**Screen Layout Patterns** are reusable design solutions that organize interface elements and content within a screen.
They define how information, controls, and visual components are arranged to establish a clear visual hierarchy, support
content discovery, and make interfaces easier to understand and use. These patterns help maintain consistency across
different screens while adapting to varying content, tasks, and device sizes.

## 1. Visual Framework

**Rationale or Context:** A multi-page application needs a consistent visual structure so users can recognize that
different screens belong to the same system. A shared framework establishes familiar locations for global elements such
as the header, navigation, page title, content area, and footer, while allowing the main content to change according to
the user's task.

**Problem:** When every page uses a different layout, typography, colors, and control styles, users must repeatedly
interpret the interface from scratch. The application feels like a collection of unrelated pages rather than a coherent
system, making orientation and interaction less predictable.

**Solution:** Establish a consistent set of structural regions and visual rules across the application. Reuse the same
typography, color palette, spacing, navigation, and control styles, while keeping the content area flexible enough to
support different tasks. The framework should adapt to different screen sizes without losing its essential hierarchy or
interaction order.

**Usage:** Use this pattern in multi-page websites, business applications, portals, and systems containing different
modules such as reports, lists, dashboards, and settings. It is particularly useful when multiple teams develop
different parts of the same product and need to maintain a consistent interface.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Visual Framework</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            color: #243247;
            background: #f3f5f8;
        }

        header, nav, footer {
            padding: 1rem 2rem;
            background: #243247;
            color: white;
        }

        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        nav {
            display: flex;
            gap: 1.5rem;
            background: #344761;
        }

        nav a {
            color: white;
            text-decoration: none;
        }

        main {
            max-width: 1100px;
            min-height: 60vh;
            margin: 2rem auto;
            padding: 2rem;
            background: white;
            border-radius: 8px;
        }

        footer {
            text-align: center;
        }

        @media (max-width: 600px) {
            header, nav {
                padding: 1rem;
            }

            nav {
                flex-wrap: wrap;
                gap: 1rem;
            }

            main {
                margin: 1rem;
                padding: 1.25rem;
            }
        }
    </style>
</head>
<body>
<header>
    <strong>University Portal</strong>
    <span>Student Account</span>
</header>

<nav aria-label="Main navigation">
    <a href="#home">Home</a>
    <a href="#courses">Courses</a>
    <a href="#exams">Exams</a>
    <a href="#settings">Settings</a>
</nav>

<main>
    <h1>My Courses</h1>
    <p>Your enrolled courses and current academic activities.</p>
    <section>
        <h2>Current Semester</h2>
        <p>Algorithms and Data Structures</p>
        <p>Computer Networks</p>
        <p>Human–Computer Interaction</p>
    </section>
</main>

<footer>University Portal · 2026</footer>
</body>
</html>
```

## 2. Center Stage

**Rationale or Context:** An interface often has one primary activity or information area that deserves most of the
available screen space. Center Stage gives this area visual and spatial priority, arranging tools, controls, and
secondary information around it rather than allowing them to compete with the main task. The primary area does not have
to occupy the geometric center of the screen.

**Problem:** Toolbars, menus, side panels, and secondary controls can consume too much space and compete with the
content users are trying to work with. The main workspace becomes small, fragmented, and difficult to focus on.

**Solution:** Give the primary work area sufficient space and organize supporting controls around it. Keep frequently
used tools readily accessible, while making secondary tools contextual or collapsible. Preserve the visibility and
usability of the main area when supporting panels are opened or closed.

**Usage:** Use this pattern when an application revolves around one dominant work area, such as a map, document editor,
design canvas, video player, data visualization, or 3D modeling workspace. It also applies to information displays where
one primary piece of content should dominate the screen.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Center Stage</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #eef1f5;
        }

        header {
            padding: 1rem;
            background: #243247;
            color: white;
        }

        .workspace {
            display: grid;
            grid-template-columns: 220px minmax(0, 1fr);
            min-height: calc(100vh - 56px);
        }

        aside {
            padding: 1rem;
            background: #dce3ec;
        }

        .stage {
            display: grid;
            place-items: center;
            padding: 2rem;
        }

        .canvas {
            width: min(100%, 850px);
            min-height: 500px;
            padding: 2rem;
            background: white;
            border: 1px solid #cbd3df;
            box-shadow: 0 3px 12px #0001;
        }

        @media (max-width: 650px) {
            .workspace {
                grid-template-columns: 1fr;
            }

            aside {
                padding: 0.75rem;
            }

            .stage {
                padding: 1rem;
            }

            .canvas {
                min-height: 350px;
            }
        }
    </style>
</head>
<body>
<header>Document Editor</header>

<div class="workspace">
    <aside>
        <h2>Tools</h2>
        <button type="button">Select</button>
        <button type="button">Draw</button>
        <button type="button">Insert</button>
    </aside>

    <main class="stage">
        <section class="canvas" aria-label="Document workspace">
            <h1>Untitled Document</h1>
            <p>The main work area receives the greatest amount of space.</p>
        </section>
    </main>
</div>
</body>
</html>
```

## 3. Grid of Equals

**Rationale or Context:** When multiple items have similar importance, presenting them in a consistent grid communicates
that they belong to the same category and deserve comparable attention. Each item follows the same internal structure,
allowing users to scan, browse, and compare items without being distracted by arbitrary differences in layout.

**Problem:** Irregular positioning and inconsistent item sizes make content difficult to scan. Some items may appear
more important simply because they occupy more space or use a different visual treatment, even when no meaningful
difference in importance exists.

**Solution:** Arrange items in rows and columns with consistent spacing and dimensions. Give each item the same internal
structure, such as an image, title, description, and action. Preserve consistent alignment and allow content to wrap
naturally rather than cutting off text. On smaller screens, reduce the number of columns while retaining the structure
of individual items.

**Usage:** Use this pattern for product catalogs, image galleries, course listings, profiles, news cards, videos, and
collections containing many items of comparable importance. When users need to compare numerous attributes precisely,
use a comparison table instead of relying only on a grid.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Grid of Equals</title>
    <style>
        body {
            margin: 0;
            padding: 2rem;
            font-family: Arial, sans-serif;
            background: #f3f5f8;
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(3, minmax(0, 1fr));
            gap: 1.25rem;
        }

        article {
            display: flex;
            flex-direction: column;
            padding: 1.25rem;
            background: white;
            border: 1px solid #dce1e8;
            border-radius: 8px;
        }

        article h2 {
            margin-top: 0;
        }

        article p {
            line-height: 1.5;
        }

        article a {
            align-self: flex-start;
            margin-top: auto;
            color: #1459a6;
        }

        @media (max-width: 750px) {
            .grid {
                grid-template-columns: repeat(2, minmax(0, 1fr));
            }
        }

        @media (max-width: 480px) {
            body {
                padding: 1rem;
            }

            .grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<h1>Available Courses</h1>

<main class="grid">
    <article>
        <h2>Algorithms</h2>
        <p>Study algorithm design, analysis, and fundamental data structures.</p>
        <a href="#algorithms">View course</a>
    </article>

    <article>
        <h2>Computer Networks</h2>
        <p>Learn network architecture, communication protocols, and routing.</p>
        <a href="#networks">View course</a>
    </article>

    <article>
        <h2>Human–Computer Interaction</h2>
        <p>Explore interaction design, usability, and interface evaluation.</p>
        <a href="#hci">View course</a>
    </article>

    <article>
        <h2>Operating Systems</h2>
        <p>Understand processes, memory management, and operating system design.</p>
        <a href="#os">View course</a>
    </article>

    <article>
        <h2>Databases</h2>
        <p>Learn relational modeling, queries, and database management.</p>
        <a href="#databases">View course</a>
    </article>

    <article>
        <h2>Software Engineering</h2>
        <p>Study software development processes, architecture, and testing.</p>
        <a href="#software">View course</a>
    </article>
</main>
</body>
</html>
```

## 4. Titled Sections

**Rationale or Context:** Long pages often contain several groups of related information that users need to scan rather
than read from beginning to end. Titled Sections divide the page into meaningful content areas, each identified by a
clear heading that acts as a visual landmark.

**Problem:** A long page without internal structure is difficult to scan. Users cannot easily identify where one topic
ends, another begins, or which information belongs together. Without clear headings and spacing, the page becomes a
continuous block of content.

**Solution:** Divide the content into logically related sections and give each section a concise, descriptive heading.
Use consistent typography for headings at the same level and sufficient spacing between sections. The space separating
sections should be greater than the space between elements within a section. Use semantic heading elements so the
structure is also available to assistive technologies.

**Usage:** Use this pattern in settings pages, forms, documentation, account pages, product details, and other
interfaces containing multiple groups of related information. It is particularly useful when users need to locate a
specific topic quickly rather than read the entire page sequentially.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Titled Sections</title>
    <style>
        body {
            max-width: 850px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
            color: #263447;
            line-height: 1.6;
        }

        section {
            margin-top: 2.5rem;
            padding-bottom: 1.5rem;
            border-bottom: 1px solid #dce1e8;
        }

        section h2 {
            margin-bottom: 0.5rem;
            font-size: 1.35rem;
            color: #174f87;
        }

        section p {
            margin-top: 0;
        }
    </style>
</head>
<body>
<h1>Account Settings</h1>

<section>
    <h2>Personal Information</h2>
    <p>Manage your name, email address, and contact details.</p>
</section>

<section>
    <h2>Sign-in and Security</h2>
    <p>Change your password and configure additional security options.</p>
</section>

<section>
    <h2>Notifications</h2>
    <p>Choose which application notifications you want to receive.</p>
</section>

<section>
    <h2>Privacy</h2>
    <p>Manage your visibility and personal information preferences.</p>
</section>
</body>
</html>
```

## 5. Liquid Layout

**Rationale or Context:** Users access applications through different screen sizes and may resize their browser windows
or work with multiple windows simultaneously. Liquid Layout allows the dimensions of content areas to change
continuously with the available space while preserving the overall organization of the interface.

**Problem:** Fixed-width layouts can leave large unused areas on wide screens and force horizontal scrolling or hide
content on narrow screens. A layout that does not respond to available space makes the interface less adaptable and can
reduce readability.

**Solution:** Use flexible widths and proportional dimensions so columns expand or contract with the viewport. Define
minimum and maximum widths to prevent content from becoming excessively narrow or wide. Stable sidebars can retain their
dimensions while the main content area uses the remaining space. If the existing composition no longer works at a
particular width, reorganize the layout rather than forcing it to remain unchanged.

**Usage:** Use this pattern in web applications, dashboards, document editors, portals, and interfaces that must
accommodate resizable windows or different display sizes. It is appropriate when the same general arrangement can remain
usable while its dimensions change. When the composition itself must change, combine it with responsive layout
techniques and breakpoints.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liquid Layout</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f3f5f8;
        }

        header {
            padding: 1rem;
            background: #243247;
            color: white;
        }

        .layout {
            display: grid;
            grid-template-columns: minmax(180px, 22%) minmax(0, 1fr) minmax(180px, 22%);
            gap: 1rem;
            padding: 1rem;
        }

        aside, main {
            min-width: 0;
            padding: 1.25rem;
            background: white;
            border: 1px solid #dce1e8;
            border-radius: 8px;
        }

        main {
            min-height: 65vh;
        }

        @media (max-width: 700px) {
            .layout {
                grid-template-columns: minmax(0, 1fr);
            }

            main {
                min-height: auto;
            }
        }
    </style>
</head>
<body>
<header>Liquid Layout Demonstration</header>

<div class="layout">
    <aside>
        <h2>Navigation</h2>
        <p>Dashboard</p>
        <p>Reports</p>
        <p>Settings</p>
    </aside>

    <main>
        <h1>Main Content</h1>
        <p>The columns continuously adapt to the available width.</p>
        <p>Resize the browser window to observe how the layout changes.</p>
    </main>

    <aside>
        <h2>Information</h2>
        <p>Recent activity and additional information.</p>
    </aside>
</div>
</body>
</html>
```

## 6. Accordion

**Rationale or Context:** An Accordion presents related groups of content as vertically stacked sections whose headings
remain visible while their contents can be expanded or collapsed. It applies Progressive Disclosure by allowing users to
reveal only the information they currently need, without navigating to another page.

**Problem:** Displaying every content group simultaneously can create a long and overwhelming page. Moving each group to
a separate page introduces additional navigation and makes it harder to maintain the context shared by related
information.

**Solution:** Arrange sections vertically and make each heading an interactive control that reveals or hides the
corresponding content directly below it. Use a clear indicator to communicate the expanded or collapsed state. Depending
on the task, allow either one section or multiple sections to remain open simultaneously. Support keyboard interaction
and expose the state through appropriate accessibility attributes.

**Usage:** Use this pattern for frequently asked questions, grouped settings, tool palettes, help content, and other
collections where users usually need only a subset of the available information. Avoid it when users must read every
section or compare several sections simultaneously; a normal page with Titled Sections is usually more appropriate in
those situations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accordion</title>
    <style>
        body {
            max-width: 750px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
        }

        .accordion-item {
            margin-bottom: 0.5rem;
            border: 1px solid #dce1e8;
            border-radius: 6px;
        }

        .accordion-trigger {
            display: flex;
            justify-content: space-between;
            width: 100%;
            padding: 1rem;
            border: 0;
            background: #edf2f7;
            text-align: left;
            font-size: 1rem;
            cursor: pointer;
        }

        .accordion-trigger[aria-expanded="true"] {
            background: #dce9f7;
        }

        .accordion-panel {
            padding: 0 1rem 1rem;
        }

        .accordion-panel[hidden] {
            display: none;
        }
    </style>
</head>
<body>
<h1>Frequently Asked Questions</h1>

<div class="accordion">
    <section class="accordion-item">
        <h2>
            <button class="accordion-trigger" aria-expanded="false" aria-controls="answer-1">
                How do I register?
                <span aria-hidden="true">+</span>
            </button>
        </h2>
        <div class="accordion-panel" id="answer-1" hidden>
            <p>Create an account using your email address and complete the registration form.</p>
        </div>
    </section>

    <section class="accordion-item">
        <h2>
            <button class="accordion-trigger" aria-expanded="false" aria-controls="answer-2">
                How can I reset my password?
                <span aria-hidden="true">+</span>
            </button>
        </h2>
        <div class="accordion-panel" id="answer-2" hidden>
            <p>Use the password recovery option on the sign-in page.</p>
        </div>
    </section>

    <section class="accordion-item">
        <h2>
            <button class="accordion-trigger" aria-expanded="false" aria-controls="answer-3">
                Where can I find my courses?
                <span aria-hidden="true">+</span>
            </button>
        </h2>
        <div class="accordion-panel" id="answer-3" hidden>
            <p>Your enrolled courses are available from the Courses section.</p>
        </div>
    </section>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $(".accordion-trigger").on("click", function () {
        const $button = $(this);
        const $panel = $("#" + $button.attr("aria-controls"));
        const expanded = $button.attr("aria-expanded") === "true";

        $button.attr("aria-expanded", String(!expanded));
        $button.find("span").text(expanded ? "+" : "−");
        $panel.prop("hidden", expanded);
    });
</script>
</body>
</html>
```

## 7. Module Tabs

**Rationale or Context:** Module Tabs allow several related content panels to occupy the same screen area, with only one
panel visible at a time. The tab labels remain available so users can switch between different aspects of the same
object or task without leaving the current context. Unlike global navigation tabs, Module Tabs switch content within the
same page or component.

**Problem:** Several related groups of information may need to be available in the same area, but displaying them all
simultaneously makes the interface too long or crowded. Placing each group on a separate page introduces unnecessary
navigation and separates information that belongs together.

**Solution:** Provide a small set of clearly labeled tabs that control which panel is visible. Make the active tab
visually distinct and clearly associate it with its corresponding panel. Preserve relevant panel state when users switch
between tabs, and support keyboard interaction and accessibility attributes. Keep the number of tabs manageable because
inactive panels remain hidden.

**Usage:** Use this pattern when presenting different aspects of the same object, such as product descriptions,
specifications, and reviews; document properties; or different views of a dashboard. It works best with a small number
of related panels that users typically inspect one at a time.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Module Tabs</title>
    <style>
        body {
            max-width: 750px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
        }

        [role="tablist"] {
            display: flex;
            gap: 0.25rem;
            border-bottom: 2px solid #cbd3df;
        }

        [role="tab"] {
            padding: 0.75rem 1.25rem;
            border: 0;
            background: #edf1f6;
            cursor: pointer;
        }

        [role="tab"][aria-selected="true"] {
            background: #245b91;
            color: white;
        }

        [role="tabpanel"] {
            padding: 1.5rem;
            border: 1px solid #cbd3df;
            border-top: 0;
        }

        [hidden] {
            display: none;
        }
    </style>
</head>
<body>
<h1>Product Information</h1>

<div role="tablist" aria-label="Product information">
    <button role="tab" id="tab-description" aria-controls="panel-description"
            aria-selected="true" tabindex="0">Description
    </button>
    <button role="tab" id="tab-specifications" aria-controls="panel-specifications"
            aria-selected="false" tabindex="-1">Specifications
    </button>
    <button role="tab" id="tab-reviews" aria-controls="panel-reviews"
            aria-selected="false" tabindex="-1">Reviews
    </button>
</div>

<section role="tabpanel" id="panel-description" aria-labelledby="tab-description">
    <h2>Description</h2>
    <p>A lightweight laptop designed for everyday productivity.</p>
</section>

<section role="tabpanel" id="panel-specifications" aria-labelledby="tab-specifications" hidden>
    <h2>Specifications</h2>
    <p>16 GB RAM, 512 GB storage, and a 14-inch display.</p>
</section>

<section role="tabpanel" id="panel-reviews" aria-labelledby="tab-reviews" hidden>
    <h2>Reviews</h2>
    <p>Customers highlight its portability and battery life.</p>
</section>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const $tabs = $("[role='tab']");

    function activateTab($tab) {
        $tabs.attr("aria-selected", "false").attr("tabindex", "-1");
        $tab.attr("aria-selected", "true").attr("tabindex", "0");

        $("[role='tabpanel']").prop("hidden", true);
        $("#" + $tab.attr("aria-controls")).prop("hidden", false);
    }

    $tabs.on("click", function () {
        activateTab($(this));
    });

    $tabs.on("keydown", function (event) {
        const index = $tabs.index(this);
        let nextIndex = index;

        if (event.key === "ArrowRight") nextIndex = (index + 1) % $tabs.length;
        else if (event.key === "ArrowLeft") nextIndex = (index - 1 + $tabs.length) % $tabs.length;
        else if (event.key === "Home") nextIndex = 0;
        else if (event.key === "End") nextIndex = $tabs.length - 1;
        else return;

        event.preventDefault();
        const $next = $tabs.eq(nextIndex);
        activateTab($next);
        $next.trigger("focus");
    });
</script>
</body>
</html>
```

## 8. Responsive Disclosure

**Rationale or Context:** Responsive Disclosure applies Progressive Disclosure by revealing additional interface
elements when they become relevant to the user's choices. The interface starts with a simpler set of controls and
dynamically expands as the user provides information. In this context, responsive means responding to user actions, not
necessarily adapting to screen size.

**Problem:** Displaying every possible option at the beginning makes forms and configuration interfaces appear
complicated and increases the chance of irrelevant or incorrect input. Using separate wizard screens for every dependent
choice can introduce unnecessary transitions and interrupt the user's workflow.

**Solution:** Display additional fields or controls immediately after the selection that makes them relevant. Keep
previous selections visible so users can understand the relationship between their choices and the newly revealed
content. Ensure hidden fields do not interfere with keyboard navigation or form validation, and communicate important
conditions or costs before users commit to a decision.

**Usage:** Use this pattern in forms, questionnaires, configuration tools, booking systems, and applications where later
questions or controls depend on earlier choices. It is especially useful when the additional information can be
displayed close to the control that triggered it.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Responsive Disclosure</title>
    <style>
        body {
            max-width: 650px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
        }

        label {
            display: block;
            margin: 1rem 0 0.4rem;
        }

        select, input {
            width: 100%;
            padding: 0.65rem;
        }

        .conditional {
            margin-top: 1rem;
            padding: 1rem;
            background: #edf4fb;
            border-left: 4px solid #3976b5;
        }

        [hidden] {
            display: none;
        }
    </style>
</head>
<body>
<h1>Accommodation Booking</h1>

<form>
    <label for="room">Room type</label>
    <select id="room">
        <option value="">Select a room</option>
        <option value="single">Single room</option>
        <option value="double">Double room</option>
    </select>

    <div id="roommate-fields" class="conditional" hidden>
        <label for="roommate">Roommate's name</label>
        <input type="text" id="roommate" name="roommate">

        <label for="roommate-email">Roommate's email</label>
        <input type="email" id="roommate-email" name="roommate-email">
    </div>
</form>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#room").on("change", function () {
        const isDouble = $(this).val() === "double";

        $("#roommate-fields").prop("hidden", !isDouble);
        $("#roommate, #roommate-email").prop("required", isDouble);

        if (!isDouble) {
            $("#roommate, #roommate-email").val("");
        }
    });
</script>
</body>
</html>
```

## 9. Responsive Enabling

**Rationale or Context:** Responsive Enabling keeps controls visible while changing whether they can be used according
to the current state of the application. Unlike Responsive Disclosure, which reveals additional interface elements, this
pattern preserves the position and visibility of existing controls while enabling them only when their prerequisites are
satisfied.

**Problem:** Controls that become active too early can allow invalid actions or cause errors. Hiding unavailable
controls entirely creates a different problem: users may not realize that a function exists or understand what they must
do to access it.

**Solution:** Keep the relevant controls visible in their expected positions, but disable them until their prerequisites
are fulfilled. Explain what is missing through nearby text rather than relying exclusively on tooltips or a disabled
visual state. When the required conditions are satisfied, enable the controls without unexpectedly changing the layout
or moving keyboard focus.

**Usage:** Use this pattern in forms, configuration interfaces, application workflows, and systems with explicit
dependencies between actions. It is particularly useful when users should understand the available next steps before
they are allowed to perform them.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Responsive Enabling</title>
    <style>
        body {
            max-width: 650px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
        }

        .field {
            margin: 1rem 0;
        }

        label {
            display: block;
            margin-bottom: 0.4rem;
        }

        button {
            padding: 0.7rem 1.2rem;
            cursor: pointer;
        }

        button:disabled {
            cursor: not-allowed;
            opacity: 0.5;
        }

        .hint {
            color: #5d6878;
        }
    </style>
</head>
<body>
<h1>Exam Registration</h1>

<form id="registration-form">
    <div class="field">
        <label>
            <input type="checkbox" id="course-selected">
            I have selected a course
        </label>
    </div>

    <div class="field">
        <label>
            <input type="checkbox" id="rules-accepted">
            I accept the registration rules
        </label>
    </div>

    <p class="hint" id="status-message" aria-live="polite">
        Select a course and accept the rules to continue.
    </p>

    <button type="submit" id="submit-button" disabled>
        Register for Exam
    </button>
</form>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    function updateRegistrationState() {
        const courseSelected = $("#course-selected").is(":checked");
        const rulesAccepted = $("#rules-accepted").is(":checked");
        const canRegister = courseSelected && rulesAccepted;

        $("#submit-button").prop("disabled", !canRegister);

        $("#status-message").text(
                canRegister
                        ? "All requirements are satisfied. You can register."
                        : "Select a course and accept the rules to continue."
        );
    }

    $("#course-selected, #rules-accepted").on("change", updateRegistrationState);

    $("#registration-form").on("submit", function (event) {
        event.preventDefault();

        if ($("#submit-button").prop("disabled")) return;

        $("#status-message").text("Registration is ready to be submitted.");
    });
</script>
</body>
</html>
```

## 10. Collapsible Panels

**Rationale or Context:** Collapsible Panels allow users to control how much screen space supporting interface areas
occupy. A panel can be expanded when its contents are needed or collapsed to give more space to the primary work area.
Unlike an Accordion, collapsible panels do not have to be arranged in a single vertical stack and can appear in
sidebars, tool areas, or other parts of a workspace.

**Problem:** Permanently expanded supporting panels consume valuable screen space and compete with the main task. Even
when their contents are useful, users may not need them continuously, making the interface unnecessarily crowded.

**Solution:** Provide each panel with a clear heading and an explicit expand or collapse control. Make the collapsed
state recognizable through a remaining title bar, toolbar, or icon. Use predictable expansion behavior and preserve the
panel's contents, filters, and entered values when it is collapsed. Ensure that the control clearly communicates the
panel's current state.

**Usage:** Use this pattern in code editors, design applications, analytics tools, dashboards, and interfaces containing
optional settings or supporting information. It is appropriate when users need to adjust the available workspace
according to their current task. Multiple panels can be controlled independently, unlike a traditional Accordion that
organizes sections as one vertical component.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Collapsible Panels</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f3f5f8;
        }

        header {
            padding: 1rem;
            background: #243247;
            color: white;
        }

        .workspace {
            display: grid;
            grid-template-columns: 250px minmax(0, 1fr);
            min-height: calc(100vh - 56px);
        }

        aside {
            padding: 1rem;
            background: #dce3ec;
        }

        .panel-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .panel-content {
            padding: 0.5rem 0;
        }

        main {
            padding: 2rem;
            background: white;
        }

        @media (max-width: 600px) {
            .workspace {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<header>Code Editor</header>

<div class="workspace">
    <aside>
        <div class="panel-header">
            <h2>Explorer</h2>
            <button type="button" id="toggle-panel"
                    aria-expanded="true" aria-controls="explorer-content">
                Collapse
            </button>
        </div>

        <div id="explorer-content" class="panel-content">
            <p>src/</p>
            <p> main.java</p>
            <p> utils.java</p>
            <p>tests/</p>
            <p>README.md</p>
        </div>
    </aside>

    <main>
        <h1>main.java</h1>
        <p>The main editor area receives more space when the panel is collapsed.</p>
    </main>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#toggle-panel").on("click", function () {
        const $button = $(this);
        const expanded = $button.attr("aria-expanded") === "true";

        $button.attr("aria-expanded", String(!expanded));
        $button.text(expanded ? "Expand" : "Collapse");
        $("#explorer-content").prop("hidden", expanded);
    });
</script>
</body>
</html>
```

## 11. Right/Left Alignment

**Rationale or Context:** Forms and settings interfaces often contain labels paired with input controls. Right/Left
Alignment positions labels in one column with their text aligned toward the controls, while the controls themselves are
aligned to the left in an adjacent column. This reduces the visual distance between each label and its corresponding
input.

**Problem:** When labels are left-aligned in a wide column, short labels can end far away from their associated
controls. Users must visually travel across the empty space to connect each label with the correct field, making the
form harder to scan.

**Solution:** Arrange labels and controls in two stable columns. Align labels to the right and controls to the left,
keeping the gap between the columns small and consistent. Test the layout with realistic label lengths, translations,
and increased text sizes. Associate every label programmatically with its corresponding control. On narrow screens, move
labels above their controls instead of forcing the two-column layout.

**Usage:** Use this pattern in forms, dialogs, settings screens, and tables containing a moderate number of short
labels. It works best when label lengths are relatively consistent and sufficient horizontal space is available. For
narrow screens or long labels, left-aligned labels above the controls are generally more readable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Right/Left Alignment</title>
    <style>
        body {
            max-width: 700px;
            margin: 2rem auto;
            padding: 0 1rem;
            font-family: Arial, sans-serif;
        }

        .form-row {
            display: grid;
            grid-template-columns: minmax(130px, 1fr) minmax(0, 2fr);
            align-items: center;
            gap: 0.75rem;
            margin-bottom: 1rem;
        }

        label {
            text-align: right;
        }

        input {
            width: 100%;
            padding: 0.65rem;
        }

        button {
            grid-column: 2;
            justify-self: start;
            padding: 0.7rem 1.2rem;
        }

        @media (max-width: 500px) {
            .form-row {
                grid-template-columns: 1fr;
                gap: 0.3rem;
            }

            label {
                text-align: left;
            }

            button {
                grid-column: 1;
            }
        }
    </style>
</head>
<body>
<h1>Personal Information</h1>

<form>
    <div class="form-row">
        <label for="first-name">First name</label>
        <input type="text" id="first-name">
    </div>

    <div class="form-row">
        <label for="last-name">Last name</label>
        <input type="text" id="last-name">
    </div>

    <div class="form-row">
        <label for="email">Email address</label>
        <input type="email" id="email">
    </div>

    <div class="form-row">
        <label for="phone">Phone number</label>
        <input type="tel" id="phone">
    </div>

    <div class="form-row">
        <span></span>
        <button type="submit">Save</button>
    </div>
</form>
</body>
</html>
```

## 12. Movable Panels

**Rationale or Context:** Different users and tasks may require different arrangements of tools and supporting
information. Movable Panels allow users to customize their workspace by repositioning panels, docking them in designated
areas, grouping them into tabs, or detaching them into separate windows.

**Problem:** A fixed layout may work well for one task but become inefficient for another. Frequently used panels may be
positioned too far from the main work area, while rarely used panels occupy space that could be allocated to more
important content.

**Solution:** Allow panels to be moved through recognizable drag handles, typically their headers. Provide clear docking
zones and visual previews so users understand where a panel will be placed. Define reasonable movement constraints,
preserve the customized arrangement between sessions when appropriate, and provide a Reset Layout option. Offer
alternatives to drag-and-drop where possible, since dragging can be difficult for some users and input methods.

**Usage:** Use this pattern in integrated development environments, image and video editors, professional design tools,
analytics applications, and customizable dashboards. It is most appropriate for applications used repeatedly over
extended periods, where users benefit from arranging tools around their individual workflows.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Movable Panels</title>
    <style>
        body {
            margin: 0;
            padding: 1.5rem;
            font-family: Arial, sans-serif;
            background: #eef1f5;
        }

        .workspace {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 1rem;
            align-items: start;
        }

        .panel {
            background: white;
            border: 1px solid #cbd3df;
            border-radius: 8px;
            overflow: hidden;
        }

        .panel-header {
            padding: 0.8rem 1rem;
            background: #344761;
            color: white;
            cursor: grab;
            user-select: none;
        }

        .panel-header:active {
            cursor: grabbing;
        }

        .panel-content {
            padding: 1rem;
        }

        .panel.dragging {
            opacity: 0.4;
        }

        .drop-target {
            outline: 2px dashed #3976b5;
            outline-offset: -4px;
        }

        .panel button {
            padding: 0.5rem 0.8rem;
        }

        @media (max-width: 600px) {
            .workspace {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<h1>Customizable Workspace</h1>
<p>Drag a panel by its header to change its position.</p>

<main class="workspace" id="workspace">
    <section class="panel" draggable="true">
        <div class="panel-header">Project Explorer</div>
        <div class="panel-content">
            <p>Project files and folders.</p>
        </div>
    </section>

    <section class="panel" draggable="true">
        <div class="panel-header">Editor</div>
        <div class="panel-content">
            <p>Main editing workspace.</p>
        </div>
    </section>

    <section class="panel" draggable="true">
        <div class="panel-header">Terminal</div>
        <div class="panel-content">
            <p>Command-line output.</p>
        </div>
    </section>

    <section class="panel" draggable="true">
        <div class="panel-header">Problems</div>
        <div class="panel-content">
            <p>Errors and warnings.</p>
        </div>
    </section>
</main>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let draggedPanel = null;

    $(".panel").on("dragstart", function (event) {
        draggedPanel = this;
        $(this).addClass("dragging");

        event.originalEvent.dataTransfer.effectAllowed = "move";
        event.originalEvent.dataTransfer.setData("text/plain", "panel");
    });

    $(".panel").on("dragend", function () {
        $(this).removeClass("dragging");
        $(".panel").removeClass("drop-target");
        draggedPanel = null;
    });

    $(".panel").on("dragover", function (event) {
        if (!draggedPanel || draggedPanel === this) return;

        event.preventDefault();
        $(".panel").removeClass("drop-target");
        $(this).addClass("drop-target");
    });

    $(".panel").on("drop", function (event) {
        event.preventDefault();

        if (!draggedPanel || draggedPanel === this) return;

        const rect = this.getBoundingClientRect();
        const insertAfter = event.originalEvent.clientY > rect.top + rect.height / 2;

        $(this).removeClass("drop-target");

        if (insertAfter) {
            $(this).after(draggedPanel);
        } else {
            $(this).before(draggedPanel);
        }
    });
</script>
</body>
</html>
```

## 13. Diagonal Balance

**Rationale or Context:** Diagonal Balance uses the natural visual movement of the eyes across a screen to establish a
relationship between important elements. In interfaces following a left-to-right, top-to-bottom reading direction, users
often scan from the upper-left area toward the lower-right area. This tendency can be used to position the main message
and primary action along a coherent visual path.

**Problem:** When important content and actions are placed without considering the user's visual flow, the interface can
feel unbalanced or require unnecessary eye movement. Users may overlook the primary action, misunderstand the intended
reading order, or become distracted by competing visual elements.

**Solution:** Arrange the main content so that the visual path leads naturally from the initial point of attention
toward the primary action. Use alignment, spacing, contrast, typography, and directional relationships to reinforce this
movement. Place the most important information where users are likely to encounter it early, and position the main
action at the end of the intended visual sequence when appropriate. Treat Z-shaped and F-shaped scanning patterns as
tendencies rather than fixed rules.

**Usage:** Use this pattern in landing pages, promotional screens, introductory pages, and interfaces with a clear
primary message and action. It is especially useful when a small amount of content needs to guide users from an initial
visual focal point toward a call to action.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Diagonal Balance</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            color: #243247;
            background: #f3f5f8;
        }

        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 1.25rem 2rem;
            background: white;
        }

        header nav {
            display: flex;
            gap: 1.5rem;
        }

        header a {
            color: #243247;
            text-decoration: none;
        }

        .hero {
            display: grid;
            grid-template-columns: 1fr 1fr;
            align-items: center;
            gap: 3rem;
            max-width: 1100px;
            min-height: 75vh;
            margin: auto;
            padding: 3rem 2rem;
        }

        .message {
            align-self: start;
        }

        .message h1 {
            max-width: 550px;
            font-size: clamp(2.5rem, 6vw, 4.5rem);
            line-height: 1.05;
        }

        .message p {
            max-width: 450px;
            font-size: 1.2rem;
            line-height: 1.6;
        }

        .visual {
            display: grid;
            place-items: center;
            min-height: 300px;
            border-radius: 16px;
            background: #dce9f7;
            font-size: 5rem;
        }

        .action {
            display: inline-block;
            margin-top: 1.5rem;
            padding: 0.9rem 1.5rem;
            border-radius: 6px;
            background: #245b91;
            color: white;
            text-decoration: none;
        }

        @media (max-width: 650px) {
            header {
                flex-wrap: wrap;
                gap: 1rem;
            }

            .hero {
                grid-template-columns: 1fr;
                gap: 1rem;
            }

            .visual {
                min-height: 200px;
            }
        }
    </style>
</head>
<body>
<header>
    <strong>Learn Online</strong>
    <nav aria-label="Main navigation">
        <a href="#courses">Courses</a>
        <a href="#about">About</a>
        <a href="#contact">Contact</a>
    </nav>
</header>

<main class="hero">
    <section class="message">
        <h1>Build Skills for Your Future</h1>
        <p>Learn practical skills through structured courses designed around your goals.</p>
        <a class="action" href="#courses">Explore Courses</a>
    </section>

    <div class="visual" aria-hidden="true">✦</div>
</main>
</body>
</html>
```
