# Navigation Patterns

**Navigation Patterns** are reusable design solutions that help users understand the structure of an interactive system,
identify their current location, discover available destinations, and move between different sections or tasks.
Navigation connects users with the system's information, functionality, and workflows, helping them reach their goals
without unnecessary effort.

Navigation is closely related to **Information Architecture (IA)**, which defines how information and functionality are
organized within a system. A well-designed navigation system reflects this structure through clear labels, consistent
controls, recognizable hierarchy, and predictable paths. It should answer three fundamental questions: **Where am I?
Where can I go? How can I get back?** These questions establish the foundation for user orientation and navigation.

## Navigation Fundamentals

**Signposting** and **wayfinding** are two complementary aspects of navigation. Signposting provides visible indicators
that help users recognize their current location and understand the context in which they are working. Common examples
include page titles, logos, active tabs, highlighted menu items, breadcrumbs, and visual indicators. Wayfinding
describes how users identify possible destinations, choose routes, and move towards their goals through clear labels,
menus, links, and navigation overviews.

Effective navigation labels should be clear, concise, consistent, and appropriate to the user's context. Visual
indicators should be recognizable and informative without creating unnecessary clutter. Color and icons can reinforce
meaning but should not be the only means of communicating navigation states.

Every navigation step introduces a cost in time, effort, and attention. Moving between pages or windows requires users
to recognize the new context, determine their location, and decide how to continue. A good navigation system minimizes
unnecessary transitions while preserving clarity and usability. The goal is not simply to reduce clicks, but to minimize
both physical and cognitive effort.

Navigation structures should generally favor a manageable number of levels with logically grouped destinations. Deep
hierarchies increase the number of steps required to reach information, while excessively broad structures can overwhelm
users with too many choices. Frequently used functionality should remain readily accessible, while secondary options can
be organized into appropriate menus or sections.

## Navigation Models

A **navigation model** describes how the screens or sections of an application are connected and how users move between
them. Different models provide different levels of orientation, flexibility, and control. Complex applications commonly
combine multiple models according to their structure and tasks.

- **Hub and Spoke:** Organizes navigation around a central screen from which users access individual sections and return
  before selecting another destination.
- **Fully Connected:** Allows users to navigate directly between many or all major sections without following a fixed
  hierarchy.
- **Tree:** Organizes content hierarchically, moving from general categories to increasingly specific subsections.
- **Sequential:** Guides users through a predefined series of steps, usually with Previous and Next controls.
- **Pyramid:** Combines a central overview with sequential navigation through individual items or sections.
- **Flat:** Presents functionality within a single working environment, using panels, tabs, toolbars, or other controls
  instead of requiring navigation between separate pages.

No navigation model is universally appropriate. Applications often combine hierarchical navigation for major sections,
flat navigation within working environments, and sequential navigation for multi-step tasks.

## Navigation on Mobile Devices

Mobile interfaces have limited screen space and rely primarily on touch-based interaction. Navigation must therefore
prioritize frequently used destinations while keeping secondary options accessible through compact controls.

- **Top App Bar:** A persistent upper navigation area containing the screen title, navigation controls, and important
  actions.
- **Hamburger Menu:** A compact control that reveals a navigation drawer containing additional destinations.
- **Bottom Navigation:** A persistent navigation area containing a small number of primary destinations, typically three
  to five, positioned within convenient thumb reach.

The most important destinations should remain visible, while less frequently used sections can be placed in secondary
navigation. Desktop-oriented navigation patterns may need to be simplified or adapted for smaller screens.

## Navigation Patterns

The UI Patterns catalog organizes navigation solutions into five groups: Tabs, Jumping in Hierarchy, Menus, Content, and
Gestures.

### Tabs

**Tabs** divide related content or application sections into distinct areas that users can access through a shared
navigation control. They provide a compact way to switch between sections while maintaining a clear indication of the
currently selected area.

- **Navigation Tabs:** Display the main sections or categories of a website through a persistent navigation bar. The
  selected tab indicates the user's current location within the site's structure.
- **Module Tabs:** Divide related content within a single module into separate sections displayed in a shared content
  area. Selecting a tab changes the displayed content without requiring navigation to a separate page.

### Jumping in Hierarchy

These patterns help users move between different levels of an application hierarchy, return to higher-level sections, or
access important destinations without navigating through every intermediate level.

- **Breadcrumbs:** Display the hierarchical path from a higher-level section to the current page. Each preceding level
  provides a link to its corresponding section, while the current page is identified as the final item.
- **Fat Footer:** Uses an expanded footer containing groups of links to important sections, categories, and resources.
- **Modal:** Presents a temporary interface layer above the current page, allowing users to access additional content or
  perform an operation without immediately leaving the underlying context.
- **Notifications:** Present messages or events that can direct users to relevant content or activities elsewhere in the
  system.
- **Shortcut Dropdown:** Provides a compact dropdown containing shortcuts to frequently accessed sections or
  destinations.
- **Home Link:** Provides a consistent way to return to the main page or starting point of a website or application,
  usually through a recognizable logo or explicitly labeled link.

### Menus

**Menus** organize navigation options into lists of links and reveal available destinations according to the structure
of the application. They are useful when a system contains multiple sections and subsections that cannot all be
displayed simultaneously.

- **Vertical Dropdown Menu:** Displays navigation options in a vertically arranged list, revealing additional options
  when a user activates or interacts with a menu item.
- **Accordion Menu:** Organizes hierarchical navigation items into expandable and collapsible sections.
- **Horizontal Dropdown Menu:** Presents primary navigation items horizontally and reveals related submenu options when
  a user interacts with an item.

### Content

These patterns organize, present, and connect content in ways that help users browse information and move between
related resources. They support navigation through the content itself rather than relying exclusively on conventional
menus and navigation bars.

- **Adaptable View:** Allows users to change how information is presented according to their preferences or task
  requirements.
- **Article List:** Presents a collection of articles or similar content items in an organized list.
- **Tagging:** Associates content with descriptive keywords or labels, allowing users to navigate between related items.
- **Pagination:** Divides a large collection of content into separate pages and provides controls for moving between
  them.
- **Categorization:** Organizes information into meaningful categories so users can browse according to subject, type,
  or other characteristics.
- **Cards:** Present individual content items inside visually distinct containers, usually combining a title,
  description, image, or other relevant information with a link to the full content.
- **Carousel:** Displays a collection of content items in a horizontal sequence, allowing users to move between items
  without displaying the entire collection simultaneously.
- **Progressive Disclosure:** Reveals additional information or functionality only when users need it or explicitly
  request it.
- **Continuous Scrolling:** Allows users to browse a continuous stream of content by scrolling rather than navigating
  between separate pages.
- **Tag Cloud:** Displays a collection of tags with visual emphasis that may reflect their relevance, frequency, or
  importance. Selecting a tag provides access to associated content.
- **Event Calendar:** Organizes events according to their dates and provides a calendar-based way to browse scheduled
  activities.
- **Archive:** Organizes older or previously published content into an accessible collection.
- **Thumbnail:** Uses small image previews to represent larger images, documents, or other content items, allowing users
  to identify and select resources visually.
- **Favorites:** Allows users to mark and collect preferred content or resources so they can return to them more easily.

### Gestures

**Gestures** provide navigation or interaction through physical movements performed on a touch-sensitive surface or
another input device. They support direct interaction with content and can make certain operations more natural on
devices where touch is the primary input method.

- **Pull to Refresh:** Allows users to refresh the currently displayed content by dragging the content area downward and
  releasing it. The gesture initiates a request for updated information without requiring a separate refresh button.

## Navigation Design Considerations

Navigation patterns should be selected according to the information hierarchy, the number and relationship of available
destinations, the user's tasks, and the device being used. They can be combined when they serve complementary purposes.
For example, navigation tabs can provide access to major sections, breadcrumbs can communicate the user's position
within a deeper hierarchy, and pagination can support navigation through large collections of content.

A well-designed navigation system makes the structure of an application understandable, keeps frequently used
destinations accessible, and provides predictable ways to move between sections. Its effectiveness depends on balancing
visibility, simplicity, consistency, and flexibility while minimizing unnecessary navigation effort.

## 1. Clear Entry Points

**Rationale or Context:** Clear Entry Points provide a small number of clearly defined and visually prominent paths to
the primary tasks users want to perform. They establish an obvious starting point and help users understand what they
can do without having to explore the entire application.

**Problem:** When users encounter too many choices on the initial screen, they may struggle to identify the appropriate
action. An interface with numerous competing options creates visual noise and can lead to choice paralysis, particularly
for beginners and users who access the application infrequently.

**Solution:** Present only the most important three to five actions as prominent entry points. Use concise, descriptive
labels that communicate the intended action, preferably starting with clear verbs such as "Create Document", "Search",
or "View Reports". Place secondary functions in menus or additional panels while maintaining a clear visual hierarchy.

**Usage:** Use this pattern on application home pages, dashboards, service portals, and interfaces primarily used by
beginners or occasional users. For example, a public transportation application can prominently display "Buy Ticket",
"Route Timetables", and "Track My Bus", with less frequently used services available through a secondary menu.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Clear Entry Points</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .actions {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 15px;
        }

        button {
            padding: 25px 15px;
            font-size: 16px;
            cursor: pointer;
        }

        #result {
            margin-top: 20px;
        }
    </style>
</head>
<body>
<h1>Welcome</h1>
<p>What would you like to do?</p>

<div class="actions">
    <button data-action="Create a new document">Create Document</button>
    <button data-action="Search existing documents">Search Documents</button>
    <button data-action="View your reports">View Reports</button>
</div>

<p id="result" aria-live="polite"></p>

<script>
    $(".actions").on("click", "button", function () {
        $("#result").text($(this).data("action"));
    });
</script>
</body>
</html>
```

## 2. Navigation Tabs

**Rationale or Context:** Navigation Tabs divide related sections or modules into separate panels while displaying only
one panel at a time. The tab labels remain visible, allowing users to understand the available sections and switch
between them without navigating to a different page.

**Problem:** Applications often contain several related groups of information and controls that cannot comfortably fit
on the same screen. Displaying every section vertically can create long pages that are difficult to scan, while separate
pages introduce additional navigation steps.

**Solution:** Organize related content into a stable set of tabs with short, unambiguous labels. Clearly distinguish the
active tab using visual indicators such as an underline, border, or different shape rather than relying on color alone.
Preserve relevant state when switching between tabs. Use global navigation tabs to move between application sections and
modular tabs to switch between panels within the same page.

**Usage:** Use this pattern when users need to access one of several related modules at a time, particularly when the
modules have similar importance and dimensions. Keep the number of tabs limited, generally below ten, and avoid using
tabs when users must frequently compare information across multiple panels. For example, a course page can provide tabs
for Overview, Materials, Assignments, and Grades.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Navigation Tabs</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .tabs {
            display: flex;
            border-bottom: 2px solid #ddd;
            gap: 5px;
        }

        .tab {
            padding: 12px 18px;
            border: none;
            background: none;
            cursor: pointer;
        }

        .tab.active {
            border-bottom: 3px solid #245b91;
            font-weight: bold;
        }

        .panel {
            display: none;
            padding: 20px 0;
        }

        .panel.active {
            display: block;
        }
    </style>
</head>
<body>
<h1>Course</h1>

<div class="tabs" role="tablist">
    <button class="tab active" role="tab" aria-selected="true" aria-controls="overview" data-panel="overview">Overview
    </button>
    <button class="tab" role="tab" aria-selected="false" aria-controls="materials" data-panel="materials">Materials
    </button>
    <button class="tab" role="tab" aria-selected="false" aria-controls="assignments" data-panel="assignments">
        Assignments
    </button>
    <button class="tab" role="tab" aria-selected="false" aria-controls="grades" data-panel="grades">Grades</button>
</div>

<section id="overview" class="panel active" role="tabpanel">
    <h2>Course Overview</h2>
    <p>Information about the course and its objectives.</p>
</section>

<section id="materials" class="panel" role="tabpanel" hidden>
    <h2>Course Materials</h2>
    <p>Lecture notes and learning resources.</p>
</section>

<section id="assignments" class="panel" role="tabpanel" hidden>
    <h2>Assignments</h2>
    <p>Available exercises and submission deadlines.</p>
</section>

<section id="grades" class="panel" role="tabpanel" hidden>
    <h2>Grades</h2>
    <p>Your assessment results.</p>
</section>

<script>
    $(".tab").on("click", function () {
        const panelId = $(this).data("panel");

        $(".tab")
                .removeClass("active")
                .attr("aria-selected", "false");

        $(".panel")
                .removeClass("active")
                .prop("hidden", true);

        $(this)
                .addClass("active")
                .attr("aria-selected", "true");

        $("#" + panelId)
                .addClass("active")
                .prop("hidden", false);
    });
</script>
</body>
</html>
```

## 3. Breadcrumbs

**Rationale or Context:** Breadcrumbs display the hierarchical path from a starting point to the current page. Each
preceding level provides a link to a higher-level location, while the final item identifies the current page. They act
as a compact orientation aid within hierarchical information structures.

**Problem:** Users may arrive directly at a deeply nested page through a search engine, external link, or bookmark
without seeing the navigation steps that led to it. Without an indication of the page's position in the overall
structure, users may struggle to understand its context or return to a broader section.

**Solution:** Display a concise hierarchical path near the top of the page, usually above its main heading. Make each
preceding level a link and visually distinguish the current page, which should not normally be clickable. Use labels
consistent with the corresponding page titles and navigation terminology. Breadcrumbs represent the page's position in
the hierarchy, not the user's browsing history, and therefore do not replace the browser's Back button.

**Usage:** Use breadcrumbs in websites and applications with multiple hierarchical levels, such as online stores,
educational portals, documentation systems, and content repositories. They are particularly useful when users can enter
the application through external links and need to understand where the current page belongs.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Breadcrumbs</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        nav {
            margin-bottom: 25px;
            color: #666;
        }

        nav a {
            color: #245b91;
            text-decoration: none;
        }

        nav span {
            margin: 0 8px;
        }

        nav [aria-current="page"] {
            color: #222;
            font-weight: bold;
        }
    </style>
</head>
<body>
<nav aria-label="Breadcrumb">
    <a href="#home">Home</a>
    <span aria-hidden="true">›</span>
    <a href="#products">Products</a>
    <span aria-hidden="true">›</span>
    <a href="#appliances">Appliances</a>
    <span aria-hidden="true">›</span>
    <span aria-current="page">Coffee Machines</span>
</nav>

<h1>Coffee Machines</h1>
<p>Browse our collection of coffee machines.</p>
</body>
</html>
```

## 4. Escape Hatch

**Rationale or Context:** Escape Hatch provides a consistent and recognizable way for users to leave a restricted
navigation context and return to a familiar location. It is particularly important in interfaces where normal navigation
options are limited or temporarily unavailable.

**Problem:** A user can become trapped in a workflow, dialog, or specialized screen without an obvious way to leave.
When users cannot identify an exit, they may close the application, lose entered information, or abandon the task
entirely.

**Solution:** Provide a clearly labeled exit action that leads to a known destination or safely terminates the current
process. Keep the exit control in a consistent location and distinguish its purpose from ordinary navigation actions.
Preserve entered information where possible and request confirmation only when leaving could result in meaningful data
loss. Distinguish between Back, which returns to the previous step; Cancel, which abandons the current process; and
Undo, which reverses an action that has already been performed.

**Usage:** Use this pattern whenever navigation is restricted, including multi-step forms, registration, checkout
processes, full-screen interfaces, modal workflows, and error screens. For example, an online checkout process can
provide a persistent "Return to Cart" action that allows users to leave checkout without losing their entered delivery
information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Escape Hatch</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .workflow {
            padding: 25px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        #home {
            display: none;
        }
    </style>
</head>
<body>
<main id="checkout" class="workflow">
    <h1>Checkout</h1>
    <p>Your delivery details are saved in this demonstration.</p>
    <label>
        Delivery address:
        <input id="address" value="123 Main Street">
    </label>
    <p>
        <button id="return">Return to Cart</button>
    </p>
</main>

<main id="home" class="workflow">
    <h1>Shopping Cart</h1>
    <p>You have returned to your cart. Your delivery details were preserved.</p>
    <button id="continue">Continue Checkout</button>
</main>

<script>
    $("#return").on("click", function () {
        $("#checkout").hide();
        $("#home").show();
    });

    $("#continue").on("click", function () {
        $("#home").hide();
        $("#checkout").show();
    });
</script>
</body>
</html>
```

## 5. Modal Panel

**Rationale or Context:** A Modal Panel is a temporary interface displayed above the current content that requires users
to complete or dismiss a specific interaction before returning to the underlying application. It focuses attention on a
short, self-contained task while preserving the context from which it was opened.

**Problem:** Some operations require a decision, confirmation, or additional information before the application can
continue. Navigating to a separate page for a small operation can unnecessarily interrupt the user's workflow, while
presenting the operation inline may not provide sufficient focus or separation.

**Solution:** Display a panel above the current content with a clear title, explanation, and controls for completing or
cancelling the operation. Prevent interaction with the underlying interface while the modal is active. Provide an
explicit Cancel or Close action, manage keyboard focus so it enters the modal and returns to the element that opened it,
and support appropriate keyboard interaction. Do not rely exclusively on clicking outside the panel to dismiss it.

**Usage:** Use modal panels for short and focused operations such as confirming deletion, entering a filename, signing
in, or editing an object's properties. Avoid using them for long workflows, exploratory activities, or information that
users should be able to consult while continuing to interact with the underlying page.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modal Panel</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .overlay {
            display: none;
            position: fixed;
            inset: 0;
            background: rgba(0, 0, 0, .5);
        }

        .modal {
            background: white;
            max-width: 400px;
            margin: 15vh auto;
            padding: 25px;
            border-radius: 8px;
        }

        .overlay.open {
            display: block;
        }
    </style>
</head>
<body>
<h1>Document Manager</h1>
<button id="open">Delete Document</button>
<p id="status" aria-live="polite"></p>

<div class="overlay" id="overlay">
    <section class="modal" role="dialog" aria-modal="true" aria-labelledby="modal-title">
        <h2 id="modal-title">Delete Document?</h2>
        <p>This action will remove the selected document.</p>
        <button id="confirm">Delete</button>
        <button id="cancel">Cancel</button>
    </section>
</div>

<script>
    let opener;

    function closeModal() {
        $("#overlay").removeClass("open");
        $("body").css("overflow", "");
        opener.trigger("focus");
    }

    $("#open").on("click", function () {
        opener = $(this);
        $("#overlay").addClass("open");
        $("body").css("overflow", "hidden");
        $("#confirm").trigger("focus");
    });

    $("#cancel").on("click", closeModal);

    $("#confirm").on("click", function () {
        $("#status").text("Document deleted.");
        closeModal();
    });

    $(document).on("keydown", function (event) {
        if (event.key === "Escape" && $("#overlay").hasClass("open")) {
            closeModal();
        }
    });
</script>
</body>
</html>
```

## 6. Deep Links

**Rationale or Context:** Deep Links provide direct access to specific pages, resources, or states within an application
rather than requiring users to begin at its home page and navigate through intermediate sections. They connect users
directly to the information or functionality relevant to their current task.

**Problem:** Requiring users to navigate through several pages to reach a specific resource introduces unnecessary steps
and makes it difficult to share or revisit precise locations. A general link to an application or home page may not
preserve the context of the resource the user intended to access.

**Solution:** Provide stable, meaningful URLs or application links that identify specific resources or destinations.
Ensure that links can be shared, bookmarked, and opened directly, subject to appropriate authentication and
authorization. Preserve relevant context when navigating to the destination and provide a useful fallback when a
resource is unavailable.

**Usage:** Use deep links in documentation systems, online stores, educational platforms, collaboration tools, and
applications with individually addressable resources. For example, a link to a specific course assignment should open
that assignment directly rather than sending users to the course home page and requiring them to locate it manually.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Deep Links</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        li {
            margin: 12px 0;
        }
    </style>
</head>
<body>
<h1>Course Resources</h1>

<ul>
    <li><a href="#assignment-1">Assignment 1: Arrays</a></li>
    <li><a href="#assignment-2">Assignment 2: Linked Lists</a></li>
    <li><a href="#assignment-3">Assignment 3: Trees</a></li>
</ul>

<main id="resource">
    <h2>Select a resource</h2>
    <p>Use one of the links to open a specific assignment.</p>
</main>

<script>
    const resources = {
        "assignment-1": "Assignment 1: Arrays",
        "assignment-2": "Assignment 2: Linked Lists",
        "assignment-3": "Assignment 3: Trees"
    };

    function loadResource() {
        const id = location.hash.substring(1);

        if (resources[id]) {
            $("#resource").html(
                    $("<h2>").text(resources[id])
            );
            $("#resource").append(
                    $("<p>").text("You opened this resource directly.")
            );
        }
    }

    $(window).on("hashchange", loadResource);
    loadResource();
</script>
</body>
</html>
```

## 7. Navigation Menus

**Rationale or Context:** Navigation Menus organize links into primary sections and subordinate levels, allowing users
to move directly to different areas of an application. Horizontal and vertical dropdown menus, including accordion
menus, provide different ways to expose navigation options while managing limited screen space.

**Problem:** Displaying every available link simultaneously can consume too much space and overwhelm users. Showing only
primary sections, however, makes subordinate destinations difficult to discover. Different interface layouts also impose
different spatial constraints on how navigation options can be presented.

**Solution:** Organize navigation into clearly labeled sections and reveal subordinate options when users activate the
relevant menu item. Horizontal dropdown menus are commonly placed in a top navigation bar, while vertical dropdown menus
are suitable for side panels and interfaces with longer section names. Accordion menus expand and collapse sections
within a vertical navigation structure. Support mouse, touch, and keyboard interaction; hover must not be the only way
to open a submenu. Use clear indicators for items containing subordinate options and keep the current location
identifiable.

**Usage:** Use navigation menus in websites and applications with multiple sections and hierarchical destinations.
Horizontal dropdown menus are common in institutional websites and online stores, while vertical and accordion menus are
frequently used in administrative interfaces and applications with extensive navigation structures. For example, a
municipal website can provide an "Services" menu containing "Certificates", "Permits", and "Applications".

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Navigation Menus</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .menu {
            display: flex;
            gap: 5px;
            background: #eee;
            padding: 5px;
        }

        .menu-item {
            position: relative;
        }

        button {
            padding: 12px 18px;
            cursor: pointer;
            border: none;
            background: transparent;
        }

        .submenu {
            display: none;
            position: absolute;
            top: 100%;
            left: 0;
            min-width: 180px;
            background: white;
            border: 1px solid #ddd;
            z-index: 2;
        }

        .submenu a {
            display: block;
            padding: 12px;
            color: #222;
            text-decoration: none;
        }

        .submenu a:hover {
            background: #eee;
        }

        .menu-item.open .submenu {
            display: block;
        }

        #result {
            margin-top: 30px;
        }
    </style>
</head>
<body>
<h1>Municipal Services</h1>

<nav class="menu" aria-label="Main navigation">
    <div class="menu-item">
        <button aria-expanded="false">About</button>
        <div class="submenu">
            <a href="#history">History</a>
            <a href="#organization">Organization</a>
        </div>
    </div>

    <div class="menu-item">
        <button aria-expanded="false">Services ▾</button>
        <div class="submenu">
            <a href="#certificates">Certificates</a>
            <a href="#permits">Permits</a>
            <a href="#applications">Applications</a>
        </div>
    </div>

    <div class="menu-item">
        <button aria-expanded="false">Contact</button>
        <div class="submenu">
            <a href="#offices">Office Locations</a>
            <a href="#support">Support</a>
        </div>
    </div>
</nav>

<p id="result">Select a navigation item.</p>

<script>
    $(".menu").on("click", "button", function () {
        const item = $(this).parent();
        const wasOpen = item.hasClass("open");

        $(".menu-item")
                .removeClass("open")
                .find("button")
                .attr("aria-expanded", "false");

        if (!wasOpen) {
            item.addClass("open");
            $(this).attr("aria-expanded", "true");
        }
    });

    $(".submenu").on("click", "a", function (event) {
        event.preventDefault();
        $("#result").text("Selected: " + $(this).text());
        $(".menu-item").removeClass("open")
                .find("button").attr("aria-expanded", "false");
    });

    $(document).on("click", function (event) {
        if (!$(event.target).closest(".menu").length) {
            $(".menu-item").removeClass("open")
                    .find("button").attr("aria-expanded", "false");
        }
    });
</script>
</body>
</html>
```

## 8. Sequence Map

**Rationale or Context:** A Sequence Map displays the ordered steps of a multi-stage process and indicates the user's
current position and progress. It provides a visible representation of the workflow, helping users understand what has
already been completed and what remains.

**Problem:** Without an overview of a multi-step process, users may not know how many steps are required, where they
currently are, or what will happen next. This uncertainty can reduce confidence, increase errors, and cause users to
abandon the process.

**Solution:** Display a consistent sequence of named and, where appropriate, numbered steps throughout the workflow.
Visually distinguish the current step, completed steps, and remaining steps. Allow users to return to completed steps
when doing so is safe and preserve their previously entered information. Provide explicit Back and Next controls and
prevent users from bypassing mandatory stages.

**Usage:** Use this pattern in linear workflows such as registration, checkout, multi-page forms, surveys, service
applications, and configuration processes. It is frequently combined with the Wizard pattern. For example, a scholarship
application can display five stages: Personal Information, Academic Information, Documents, Review, and Submission.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sequence Map</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .steps {
            display: flex;
            gap: 8px;
            margin: 25px 0;
        }

        .step {
            flex: 1;
            padding: 12px 5px;
            text-align: center;
            background: #eee;
            border-radius: 5px;
        }

        .step.active {
            background: #245b91;
            color: white;
        }

        .step.completed {
            background: #d6ead6;
        }

        .step button {
            border: 0;
            background: none;
            cursor: pointer;
        }

        .step.active button {
            color: white;
        }

        .content {
            min-height: 100px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Scholarship Application</h1>

<div class="steps" aria-label="Application progress">
    <div class="step active">1. Personal</div>
    <div class="step">2. Academic</div>
    <div class="step">3. Documents</div>
    <div class="step">4. Review</div>
</div>

<section class="content">
    <h2 id="step-title">Personal Information</h2>
    <p id="step-description">Enter your personal details.</p>
</section>

<button id="back" disabled>Back</button>
<button id="next">Next</button>

<script>
    const steps = [
        ["Personal Information", "Enter your personal details."],
        ["Academic Information", "Provide your academic background."],
        ["Documents", "Review the required supporting documents."],
        ["Review", "Check your application before submission."]
    ];

    let current = 0;

    function render() {
        $(".step").each(function (index) {
            $(this)
                    .toggleClass("active", index === current)
                    .toggleClass("completed", index < current);
        });

        $("#step-title").text(steps[current][0]);
        $("#step-description").text(steps[current][1]);
        $("#back").prop("disabled", current === 0);
        $("#next").text(current === steps.length - 1 ? "Submit" : "Next");
    }

    $("#back").on("click", function () {
        if (current > 0) {
            current--;
            render();
        }
    });

    $("#next").on("click", function () {
        if (current < steps.length - 1) {
            current++;
            render();
        } else {
            $("#step-description").text("Application submitted.");
            $("#next").prop("disabled", true);
        }
    });

    render();
</script>
</body>
</html>
```

## 9. Fat Menus

**Rationale or Context:** Fat Menus, also known as Mega Menus or Mega Drop-Downs, are expanded dropdown menus that
display many related navigation links simultaneously, usually organized into multiple columns and logical groups. They
provide a broader overview of available destinations than conventional dropdown menus.

**Problem:** Large applications and websites often contain extensive hierarchies of categories, subcategories, and
services. Traditional dropdown menus provide insufficient space for displaying all relevant options, while cascading
submenus require users to navigate through several levels and make precise pointer movements.

**Solution:** Present a large dropdown panel containing logically grouped links organized into columns. Use clear group
headings, concise labels, and visual hierarchy through typography, spacing, and alignment. Add icons or descriptions
when they improve recognition. Keep the menu open while users move between its sections and support click, touch, and
keyboard interaction. On smaller screens, reorganize the groups vertically and allow them to expand when needed.

**Usage:** Use fat menus in large websites and applications with many categories and destinations, such as online
stores, institutional portals, and enterprise platforms. For example, an electronics store can display several columns
under "Phones", grouping links by manufacturer, product type, and accessories, while highlighting a featured product or
providing access to all categories.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fat Menu</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 850px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .navigation {
            position: relative;
        }

        #menu-toggle {
            padding: 14px 20px;
            cursor: pointer;
        }

        .mega-menu {
            display: none;
            position: absolute;
            top: 100%;
            left: 0;
            right: 0;
            padding: 20px;
            background: white;
            border: 1px solid #ddd;
            box-shadow: 0 4px 10px #0002;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            z-index: 2;
        }

        .mega-menu.open {
            display: grid;
        }

        .mega-menu a {
            display: block;
            padding: 7px 0;
            color: #245b91;
        }

        @media (max-width: 600px) {
            .mega-menu {
                position: static;
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<h1>Electronics Store</h1>

<nav class="navigation">
    <button id="menu-toggle" aria-expanded="false">Products ▾</button>

    <div class="mega-menu" id="mega-menu">
        <section>
            <h2>Computers</h2>
            <a href="#laptops">Laptops</a>
            <a href="#desktops">Desktop Computers</a>
            <a href="#monitors">Monitors</a>
        </section>

        <section>
            <h2>Phones</h2>
            <a href="#smartphones">Smartphones</a>
            <a href="#accessories">Accessories</a>
            <a href="#wearables">Wearables</a>
        </section>

        <section>
            <h2>Home Electronics</h2>
            <a href="#televisions">Televisions</a>
            <a href="#audio">Audio Systems</a>
            <a href="#appliances">Appliances</a>
        </section>
    </div>
</nav>

<p id="result">Select a product category.</p>

<script>
    $("#menu-toggle").on("click", function () {
        const open = $("#mega-menu").toggleClass("open").hasClass("open");
        $(this).attr("aria-expanded", String(open));
    });

    $("#mega-menu").on("click", "a", function (event) {
        event.preventDefault();
        $("#result").text("Selected: " + $(this).text());
        $("#mega-menu").removeClass("open");
        $("#menu-toggle").attr("aria-expanded", "false");
    });
</script>
</body>
</html>
```

## 10. Sitemap Footer

**Rationale or Context:** Sitemap Footer places a structured overview of important website sections and destinations in
the footer of each page. It provides an alternative navigation location for users who reach the bottom of a page and
need direct access to other parts of the website.

**Problem:** Primary navigation cannot always display every important destination without becoming overcrowded. Users
who reach the bottom of a long page may need to scroll back to the top to find navigation links, while some destinations
may remain difficult to discover through the primary menu alone.

**Solution:** Include a condensed site map in the footer, organized into groups with clear headings such as "Company",
"Services", and "Support". Display the most important sections and links rather than reproducing the entire site
hierarchy. Keep the footer consistent across pages and reorganize its groups vertically on smaller screens. Include
contact information, privacy, and legal links where appropriate.

**Usage:** Use this pattern on websites with several major sections and a moderate number of important destinations. It
is particularly useful for institutional websites, corporate portals, online services, and content-rich websites. For
example, a university website can provide footer groups for Studies, Exams, Students, and About Us, each containing
links to relevant pages.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sitemap Footer</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
        }

        main {
            max-width: 800px;
            margin: 40px auto;
            padding: 0 20px;
            min-height: 450px;
        }

        footer {
            background: #eee;
            padding: 30px;
        }

        .footer-grid {
            max-width: 800px;
            margin: auto;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
            gap: 20px;
        }

        footer a {
            display: block;
            margin: 10px 0;
            color: #245b91;
        }
    </style>
</head>
<body>
<main>
    <h1>University Portal</h1>
    <p>Welcome to the university information portal.</p>
</main>

<footer>
    <div class="footer-grid">
        <section>
            <h2>Studies</h2>
            <a href="#programs">Study Programs</a>
            <a href="#courses">Courses</a>
            <a href="#admissions">Admissions</a>
        </section>

        <section>
            <h2>Students</h2>
            <a href="#exams">Exams</a>
            <a href="#schedules">Schedules</a>
            <a href="#services">Student Services</a>
        </section>

        <section>
            <h2>About Us</h2>
            <a href="#university">University</a>
            <a href="#contact">Contact</a>
            <a href="#privacy">Privacy</a>
        </section>
    </div>
</footer>
</body>
</html>
```

## 11. Sign-In Tools

**Rationale or Context:** Sign-In Tools group access to the user's account and personal functions in a consistent and
recognizable location. They provide a stable entry point for authentication, profile management, personal settings,
notifications, and other account-related operations.

**Problem:** Users expect to find account-related functions quickly, regardless of which page they are viewing. When
sign-in controls and personal tools are scattered throughout the interface or mixed with primary navigation, users may
struggle to locate them and understand which account is currently active.

**Solution:** Place account controls in a consistent location, usually in the upper-right area of the application
header. Before authentication, provide clear options such as "Sign In" and "Register". After authentication, display the
user's name or avatar and provide access to Profile, Settings, and Sign Out. Place related tools such as notifications
and a shopping cart nearby when appropriate, using recognizable icons accompanied by accessible labels.

**Usage:** Use this pattern in websites and applications that support user accounts, including online stores,
collaboration platforms, educational portals, and business applications. For example, an online store can display "Sign
In" and "Register" before authentication and replace them with the user's account menu after successful sign-in, without
changing the primary navigation structure.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign-In Tools</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #ddd;
            padding-bottom: 15px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .account {
            position: relative;
        }

        .account-menu {
            display: none;
            position: absolute;
            right: 0;
            top: 100%;
            min-width: 150px;
            background: white;
            border: 1px solid #ddd;
            padding: 10px;
            z-index: 2;
        }

        .account-menu.open {
            display: block;
        }

        .account-menu button {
            display: block;
            width: 100%;
            text-align: left;
            border: 0;
            background: white;
        }
    </style>
</head>
<body>
<header>
    <strong>Online Store</strong>

    <div id="signed-out">
        <button id="sign-in">Sign In</button>
        <button id="register">Register</button>
    </div>

    <div class="account" id="signed-in" hidden>
        <button id="account-toggle" aria-expanded="false">Alex ▾</button>
        <div class="account-menu" id="account-menu">
            <button>Profile</button>
            <button>Settings</button>
            <button id="sign-out">Sign Out</button>
        </div>
    </div>
</header>

<p id="status" aria-live="polite">You are not signed in.</p>

<script>
    $("#sign-in, #register").on("click", function () {
        $("#signed-out").hide();
        $("#signed-in").prop("hidden", false);
        $("#status").text("Signed in as Alex.");
    });

    $("#account-toggle").on("click", function () {
        const open = $("#account-menu").toggleClass("open").hasClass("open");
        $(this).attr("aria-expanded", String(open));
    });

    $("#account-menu").on("click", "button", function () {
        const action = $(this).text();

        if (action === "Sign Out") {
            $("#signed-in").prop("hidden", true);
            $("#signed-out").show();
            $("#status").text("You are not signed in.");
        } else {
            $("#status").text("Opened " + action + ".");
        }

        $("#account-menu").removeClass("open");
        $("#account-toggle").attr("aria-expanded", "false");
    });
</script>
</body>
</html>
```

## 12. Command Palette

**Rationale or Context:** A Command Palette provides a centralized, searchable interface through which users can
discover and execute application commands. It offers direct access to actions without requiring users to navigate
through menus, toolbars, or multiple screens.

**Problem:** Applications with many commands and functions can make it difficult for users to remember where each action
is located. Repeated navigation through menus slows down experienced users, while beginners may not discover less
prominent features.

**Solution:** Provide a searchable command interface that displays relevant actions as users enter a query. Allow users
to open it through a visible control or a keyboard shortcut, navigate results using the keyboard, and execute a selected
command directly. Use clear command names and group related actions where necessary. Provide a predictable way to close
the palette and return to the previous context.

**Usage:** Use this pattern in productivity applications, development environments, design tools, document editors, and
complex business software. For example, a code editor can provide commands such as "Open File", "Find in Project",
"Toggle Terminal", and "Format Document" through one searchable interface.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Command Palette</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .overlay {
            display: none;
            position: fixed;
            inset: 0;
            background: #0007;
        }

        .palette {
            max-width: 500px;
            margin: 15vh auto;
            padding: 20px;
            background: white;
            border-radius: 8px;
        }

        #search {
            width: 100%;
            padding: 12px;
            box-sizing: border-box;
        }

        #commands button {
            display: block;
            width: 100%;
            text-align: left;
            margin-top: 5px;
        }

        .overlay.open {
            display: block;
        }
    </style>
</head>
<body>
<h1>Document Editor</h1>
<button id="open">Open Command Palette</button>
<p id="status">Ready.</p>

<div class="overlay" id="overlay">
    <section class="palette" role="dialog" aria-modal="true" aria-label="Command Palette">
        <input id="search" type="search" placeholder="Search commands..." autocomplete="off">
        <div id="commands">
            <button data-command="Open File">Open File</button>
            <button data-command="Find in Project">Find in Project</button>
            <button data-command="Toggle Terminal">Toggle Terminal</button>
            <button data-command="Format Document">Format Document</button>
        </div>
    </section>
</div>

<script>
    function closePalette() {
        $("#overlay").removeClass("open");
        $("#open").trigger("focus");
    }

    function openPalette() {
        $("#overlay").addClass("open");
        $("#search").val("").trigger("input").trigger("focus");
    }

    $("#open").on("click", openPalette);

    $(document).on("keydown", function (event) {
        if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "k") {
            event.preventDefault();
            openPalette();
        }

        if (event.key === "Escape") {
            closePalette();
        }
    });

    $("#search").on("input", function () {
        const query = $(this).val().toLowerCase();

        $("#commands button").each(function () {
            $(this).toggle($(this).data("command").toLowerCase().includes(query));
        });
    });

    $("#commands").on("click", "button", function () {
        $("#status").text("Executed: " + $(this).data("command"));
        closePalette();
    });
</script>
</body>
</html>
```

## 13. Progressive Disclosure in Menus

**Rationale or Context:** Progressive Disclosure in Menus reveals navigation options gradually, presenting the most
relevant choices first and exposing additional levels only when users request them. It reduces the amount of information
displayed at once while preserving access to less frequently used destinations.

**Problem:** Large menus containing every available option can overwhelm users and make important destinations difficult
to identify. Hiding all secondary options, however, can make the navigation structure difficult to understand and
prevent users from discovering available functionality.

**Solution:** Display primary menu items initially and reveal subordinate options when users expand or select a section.
Clearly indicate which items contain additional levels and preserve the relationship between parent and child options.
Allow users to expand and collapse sections without losing their current context. Avoid hiding essential or frequently
used destinations unnecessarily.

**Usage:** Use this pattern in applications with extensive navigation hierarchies, especially when space is limited or
users have different levels of experience. It is common in administrative interfaces, settings panels, file managers,
and mobile navigation drawers. For example, an administration menu can initially show Users, Content, and System, with
additional options revealed when a section is expanded.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Progressive Disclosure in Menus</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .menu-section {
            margin-bottom: 8px;
        }

        .menu-section > button {
            width: 100%;
            padding: 13px;
            text-align: left;
            cursor: pointer;
        }

        .submenu {
            display: none;
            padding: 8px 20px;
            background: #f2f2f2;
        }

        .submenu a {
            display: block;
            padding: 8px;
            color: #245b91;
        }
    </style>
</head>
<body>
<h1>Administration</h1>

<nav aria-label="Administration navigation">
    <div class="menu-section">
        <button aria-expanded="false">Users ▾</button>
        <div class="submenu">
            <a href="#all-users">All Users</a>
            <a href="#roles">Roles and Permissions</a>
            <a href="#invitations">Invitations</a>
        </div>
    </div>

    <div class="menu-section">
        <button aria-expanded="false">Content ▾</button>
        <div class="submenu">
            <a href="#articles">Articles</a>
            <a href="#categories">Categories</a>
            <a href="#media">Media Library</a>
        </div>
    </div>

    <div class="menu-section">
        <button aria-expanded="false">System ▾</button>
        <div class="submenu">
            <a href="#settings">Settings</a>
            <a href="#logs">System Logs</a>
        </div>
    </div>
</nav>

<script>
    $(".menu-section > button").on("click", function () {
        const section = $(this).next(".submenu");
        const expanded = $(this).attr("aria-expanded") === "true";

        section.slideToggle();
        $(this).attr("aria-expanded", String(!expanded));
    });
</script>
</body>
</html>
```

## 14. Shortcut Dropdown

**Rationale or Context:** Shortcut Dropdown provides a compact menu of frequently used destinations or actions that
users can access directly from a nearby control. It reduces the need to navigate through the full application hierarchy
when a small set of common options is sufficient.

**Problem:** Users often repeat the same navigation operations or need quick access to a small number of related
destinations. Requiring them to open the main navigation and traverse several levels for these common tasks introduces
unnecessary interaction steps.

**Solution:** Place a dropdown control near the relevant interface element and populate it with a limited set of
frequently used destinations or actions. Use concise labels, make the trigger recognizable, and support keyboard and
touch interaction. Keep the options relevant to the current context rather than duplicating the entire navigation
structure.

**Usage:** Use this pattern in productivity applications, document editors, project management systems, and interfaces
with frequently repeated operations. For example, a document editor can provide a shortcut dropdown for recently opened
documents, allowing users to switch between them without opening the full file browser.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shortcut Dropdown</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .dropdown {
            position: relative;
            display: inline-block;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .options {
            display: none;
            position: absolute;
            top: 100%;
            left: 0;
            min-width: 200px;
            background: white;
            border: 1px solid #ddd;
            z-index: 2;
        }

        .options button {
            display: block;
            width: 100%;
            text-align: left;
            border: 0;
            background: white;
        }

        .options button:hover {
            background: #eee;
        }

        .options.open {
            display: block;
        }
    </style>
</head>
<body>
<h1>Document Editor</h1>

<div class="dropdown">
    <button id="toggle" aria-expanded="false">Recent Documents ▾</button>
    <div class="options" id="options">
        <button data-document="Project Plan">Project Plan</button>
        <button data-document="Technical Specification">Technical Specification</button>
        <button data-document="Meeting Notes">Meeting Notes</button>
    </div>
</div>

<p id="result">Select a recent document.</p>

<script>
    $("#toggle").on("click", function () {
        const open = $("#options").toggleClass("open").hasClass("open");
        $(this).attr("aria-expanded", String(open));
    });

    $("#options").on("click", "button", function () {
        $("#result").text("Opened: " + $(this).data("document"));
        $("#options").removeClass("open");
        $("#toggle").attr("aria-expanded", "false");
    });

    $(document).on("click", function (event) {
        if (!$(event.target).closest(".dropdown").length) {
            $("#options").removeClass("open");
            $("#toggle").attr("aria-expanded", "false");
        }
    });
</script>
</body>
</html>
```

## 15. Animated Transition

**Rationale or Context:** Animated Transition uses a short visual animation to communicate the relationship between two
interface states. It makes changes in content, position, or hierarchy easier to follow by showing how one view
transforms into another rather than presenting an abrupt replacement.

**Problem:** Sudden changes between screens or interface states can interrupt the user's sense of continuity. Users may
not understand where new content came from, what changed, or how the current view relates to the previous one. However,
excessive or slow animation can delay interaction and become a distraction.

**Solution:** Use brief, purposeful animations that communicate the direction or relationship of a transition. For
example, expand a selected card into its detailed view or slide a panel in from the edge associated with its navigation
control. Provide a corresponding reverse transition when users return to the previous view. Keep animations short and
respect the user's reduced-motion preferences.

**Usage:** Use this pattern when the spatial or logical relationship between interface states helps users maintain
orientation. Common examples include expanding cards, opening side panels, navigating between screens, and zooming into
map locations. A selected card can expand into a detailed view and then return to its original position when the user
navigates back.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Animated Transition</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 25px;
            border: 1px solid #ddd;
            border-radius: 8px;
            cursor: pointer;
            transition: transform .2s ease, opacity .2s ease;
        }

        .card:hover {
            transform: translateY(-3px);
        }

        .details {
            display: none;
            padding: 25px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .details.open {
            animation: appear .2s ease;
        }

        @keyframes appear {
            from {
                opacity: 0;
                transform: translateY(10px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @media (prefers-reduced-motion: reduce) {
            *, *::before, *::after {
                animation-duration: .01ms !important;
                transition-duration: .01ms !important;
            }
        }
    </style>
</head>
<body>
<h1>Projects</h1>

<article class="card" id="card">
    <h2>Website Redesign</h2>
    <p>Select to view project details.</p>
</article>

<section class="details" id="details">
    <h2>Website Redesign</h2>
    <p>Project status: In Progress</p>
    <p>Team: Design and Development</p>
    <button id="back">Back to Projects</button>
</section>

<script>
    $("#card").on("click", function () {
        $(this).fadeOut(150, function () {
            $("#details").show().addClass("open");
        });
    });

    $("#back").on("click", function () {
        $("#details").fadeOut(150, function () {
            $(this).removeClass("open");
            $("#card").fadeIn(150);
        });
    });
</script>
</body>
</html>
```

## 16. Annotated Scrollbars

**Rationale or Context:** Annotated Scrollbars extend the conventional scrollbar by using it as a compact overview of
the document or content being navigated. Visual markers indicate the relative positions of important elements, allowing
users to identify relevant sections without repeatedly scrolling through the entire content.

**Problem:** In long documents and large virtual workspaces, users may lose their sense of position while scrolling. The
scrollbar indicates the current location and document length but does not normally reveal where important headings,
comments, errors, or search matches are located.

**Solution:** Add markers to the scrollbar at positions corresponding to important content. Use distinct visual
indicators for different types of annotations, such as search matches, errors, comments, and bookmarks. Allow users to
select markers to jump directly to the corresponding location. Ensure that markers remain distinguishable from the
scrollbar thumb and provide alternative navigation methods such as keyboard controls and previous/next actions.

**Usage:** Use this pattern in applications with long documents or large virtual workspaces, such as code editors, word
processors, document comparison tools, and long search results. For example, a code editor can display markers for
errors, warnings, and search matches along the scrollbar, giving users an overview of where relevant content is located.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Annotated Scrollbar</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .layout {
            display: grid;
            grid-template-columns: 1fr 35px;
            gap: 15px;
        }

        .document {
            height: 350px;
            overflow-y: auto;
            border: 1px solid #ddd;
            padding: 15px;
        }

        .document section {
            min-height: 180px;
            border-bottom: 1px solid #ddd;
        }

        .markers {
            position: relative;
            height: 350px;
            background: #eee;
        }

        .marker {
            position: absolute;
            left: 0;
            width: 100%;
            height: 6px;
            border: 0;
            padding: 0;
            cursor: pointer;
        }

        .error {
            background: #d33;
        }

        .match {
            background: #e9c32e;
        }

        .bookmark {
            background: #298a75;
        }
    </style>
</head>
<body>
<h1>Document Viewer</h1>

<div class="layout">
    <div class="document" id="document">
        <section id="section-1"><h2>Introduction</h2>
            <p>Document introduction and overview.</p></section>
        <section id="section-2"><h2>Requirements</h2>
            <p>Project requirements and specifications.</p></section>
        <section id="section-3"><h2>Implementation</h2>
            <p>Implementation details and technical notes.</p></section>
        <section id="section-4"><h2>Testing</h2>
            <p>Testing procedures and results.</p></section>
        <section id="section-5"><h2>Conclusion</h2>
            <p>Final conclusions and recommendations.</p></section>
    </div>

    <div class="markers" aria-label="Document annotations">
        <button class="marker match" style="top: 20%;" data-target="section-2"
                aria-label="Search match in Requirements"></button>
        <button class="marker error" style="top: 50%;" data-target="section-3"
                aria-label="Error in Implementation"></button>
        <button class="marker bookmark" style="top: 80%;" data-target="section-5"
                aria-label="Bookmark in Conclusion"></button>
    </div>
</div>

<script>
    $(".marker").on("click", function () {
        const target = $("#" + $(this).data("target"));
        $("#document").scrollTop(
                $("#document").scrollTop() + target.position().top
        );
    });
</script>
</body>
</html>
```

## 17. Back to Top

**Rationale or Context:** Back to Top provides a direct way to return to the beginning of a long page with a single
interaction. It restores access to the page heading, primary navigation, search controls, or other elements located near
the top.

**Problem:** On long pages, returning to the beginning requires repeated scrolling or multiple gestures. This can be
particularly inconvenient on mobile devices and in documents where the primary navigation is not fixed to the screen.

**Solution:** Provide a clearly recognizable "Back to Top" link or floating button that returns users to the beginning
of the page. The control can appear after the user has scrolled a meaningful distance and should be positioned so that
it does not cover important content or other navigation controls. Use a brief, smooth scrolling transition when
appropriate, respect reduced-motion preferences, and ensure that keyboard users can access the control and return focus
to the page heading.

**Usage:** Use this pattern on pages several screen heights long, such as articles, regulations, documentation, FAQs,
and extensive search results. It is especially useful on mobile devices. For example, a university regulation containing
dozens of articles can provide a floating button that returns users to the document heading and table of contents.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Back to Top</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        section {
            min-height: 450px;
            border-bottom: 1px solid #ddd;
        }

        #top-button {
            display: none;
            position: fixed;
            right: 25px;
            bottom: 25px;
            padding: 12px 18px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1 id="top">University Regulations</h1>

<section><h2>Article 1</h2>
    <p>General provisions.</p></section>
<section><h2>Article 2</h2>
    <p>Student rights and responsibilities.</p></section>
<section><h2>Article 3</h2>
    <p>Examination procedures.</p></section>
<section><h2>Article 4</h2>
    <p>Academic requirements.</p></section>

<button id="top-button">↑ Back to Top</button>

<script>
    $(window).on("scroll", function () {
        $("#top-button").toggle($(window).scrollTop() > window.innerHeight);
    });

    $("#top-button").on("click", function () {
        $("html, body").animate({scrollTop: 0}, 200, function () {
            $("#top").trigger("focus");
        });
    });
</script>
</body>
</html>
```

## 18. Menu Page

**Rationale or Context:** Menu Page presents a dedicated page containing a structured collection of links to the main
sections or functions of a website or application. It acts as a table of contents, allowing users to see the available
destinations in one place instead of navigating through nested menus.

**Problem:** When a website contains many sections, users may have difficulty discovering all available destinations
through the primary navigation alone. A limited menu may hide important options, while deeply nested navigation requires
users to move through several levels to reach their destination.

**Solution:** Provide a dedicated page containing clearly grouped links under descriptive headings. Keep the structure
simple and make important destinations easy to identify. Avoid unnecessary content or decorative elements that distract
from the purpose of the page. For larger systems, combine the menu page with search and other navigation mechanisms
rather than relying on it as the only navigation method.

**Usage:** Historically, this pattern was common in large directories and portal websites, where an entire page served
as a list of available sections. It can still be useful for an "All Services" page, application launcher, or compact
directory of important functions. For example, a university portal can provide a page listing Studies, Exams, Student
Services, Research, and Administration.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu Page</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 750px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
        }

        section {
            padding: 15px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        a {
            display: block;
            padding: 7px 0;
            color: #245b91;
        }
    </style>
</head>
<body>
<h1>All University Services</h1>

<div class="menu-grid">
    <section>
        <h2>Studies</h2>
        <a href="#programs">Study Programs</a>
        <a href="#courses">Courses</a>
        <a href="#enrollment">Enrollment</a>
    </section>

    <section>
        <h2>Exams</h2>
        <a href="#schedules">Exam Schedules</a>
        <a href="#results">Exam Results</a>
        <a href="#registration">Exam Registration</a>
    </section>

    <section>
        <h2>Student Services</h2>
        <a href="#documents">Documents</a>
        <a href="#scholarships">Scholarships</a>
        <a href="#support">Student Support</a>
    </section>
</div>
</body>
</html>
```

## 19. Pyramid

**Rationale or Context:** Pyramid is a navigation structure that combines a central overview or starting point with a
sequence of related items connected through Previous and Next controls. It allows users to move through content in a
predefined order while retaining access to the broader collection through a central location or overview.

**Problem:** Users navigating a sequence of related items may need both a guided, ordered path and the freedom to jump
directly to a specific item. A purely sequential structure provides limited flexibility, while an unstructured
collection may make it difficult to understand the intended order or relationship between items.

**Solution:** Provide a central overview that links to the available items and allows users to enter the sequence.
Within individual items, provide Previous and Next controls for sequential navigation and a link back to the complete
overview. Clearly communicate the current position and the total number of items so users understand the structure and
know how much content remains.

**Usage:** The Pyramid pattern has historically been used in online courses, galleries, and collections of related
content where both sequential browsing and direct access are useful. It combines characteristics of hub-based and
sequential navigation. Although it is treated as a historical design pattern in some pattern classifications, the
pyramid structure remains relevant as a navigation model.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pyramid Navigation</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        #overview, #lesson {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        #lesson {
            display: none;
        }

        button {
            padding: 10px 15px;
            margin: 5px;
            cursor: pointer;
        }

        .navigation {
            margin-top: 25px;
        }
    </style>
</head>
<body>
<h1>Course: Introduction to Programming</h1>

<section id="overview">
    <h2>Course Overview</h2>
    <ol id="lesson-list">
        <li>
            <button data-index="0">Lesson 1: Variables</button>
        </li>
        <li>
            <button data-index="1">Lesson 2: Conditions</button>
        </li>
        <li>
            <button data-index="2">Lesson 3: Loops</button>
        </li>
    </ol>
</section>

<section id="lesson">
    <h2 id="lesson-title"></h2>
    <p id="lesson-content"></p>

    <div class="navigation">
        <button id="previous">Previous</button>
        <span id="position"></span>
        <button id="next">Next</button>
    </div>

    <button id="overview-button">All Lessons</button>
</section>

<script>
    const lessons = [
        ["Variables", "Learn how to declare and use variables."],
        ["Conditions", "Learn how to control program flow with conditions."],
        ["Loops", "Learn how to repeat instructions using loops."]
    ];

    let current = 0;

    function showLesson(index) {
        current = index;

        $("#overview").hide();
        $("#lesson").show();

        $("#lesson-title").text("Lesson " + (index + 1) + ": " + lessons[index][0]);
        $("#lesson-content").text(lessons[index][1]);
        $("#position").text((index + 1) + " of " + lessons.length);

        $("#previous").prop("disabled", index === 0);
        $("#next").prop("disabled", index === lessons.length - 1);
    }

    $("#lesson-list").on("click", "button", function () {
        showLesson(Number($(this).data("index")));
    });

    $("#previous").on("click", function () {
        if (current > 0) showLesson(current - 1);
    });

    $("#next").on("click", function () {
        if (current < lessons.length - 1) showLesson(current + 1);
    });

    $("#overview-button").on("click", function () {
        $("#lesson").hide();
        $("#overview").show();
    });
</script>
</body>
</html>
```
