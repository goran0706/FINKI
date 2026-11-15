# Navigation

Navigation allows users to locate and access specific features, sections, and content within an application or website.
It establishes the structure of the interface, communicates relationships between different areas, and helps users
understand their current location. Effective navigation provides predictable movement through the information hierarchy
while keeping important destinations accessible.

## Tabs

### 1. Navigation Tabs

**Rationale or Context:** Navigation Tabs provide a flat navigation structure in which the main sections of a website or
application are represented as horizontally arranged tabs. The selected tab indicates the user's current location.

**Problem:** Users need to move between a limited number of related sections while maintaining a clear understanding of
which section is currently active.

**Solution:** Display the available sections as horizontally arranged tabs. Highlight the selected tab and maintain a
consistent tab structure across the relevant pages.

**Usage:** Use navigation tabs when there are approximately 2–9 sections with relatively short names and users need a
persistent indication of their current location. Avoid using them for long lists, content-specific navigation, or
sections that require a deeper hierarchy.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Navigation Tabs</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        .tab.active {
            background: #ddd;
        }

        .panel {
            display: none;
            padding: 15px;
        }

        .panel.active {
            display: block;
        }
    </style>
</head>
<body>
<nav>
    <button class="tab active" data-panel="home">Home</button>
    <button class="tab" data-panel="products">Products</button>
    <button class="tab" data-panel="contact">Contact</button>
</nav>

<section id="home" class="panel active">Home content</section>
<section id="products" class="panel">Products content</section>
<section id="contact" class="panel">Contact content</section>

<script>
    $(".tab").on("click", function () {
        const target = $(this).data("panel");

        $(".tab").removeClass("active");
        $(this).addClass("active");

        $(".panel").removeClass("active");
        $("#" + target).addClass("active");
    });
</script>
</body>
</html>
```

### 2. Module Tabs

**Rationale or Context:** Module Tabs divide a single content area into several related sections. Unlike navigation tabs
that commonly represent website-level destinations, module tabs organize different views of the same module or
functional area.

**Problem:** A module may contain several related sections of information, but displaying all of them simultaneously can
consume excessive space and make the interface difficult to scan.

**Solution:** Present a horizontal tab bar above a shared content area. Selecting a tab replaces the content displayed
in that area without navigating to a separate page. Maintain the same tab structure while switching between sections.

**Usage:** Use module tabs when there are approximately 2–9 related sections with similar structures that can be viewed
independently. They are particularly useful when space is limited and users need to switch between views without a page
refresh.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Module Tabs</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div id="tabs">
    <button data-content="overview">Overview</button>
    <button data-content="members">Members</button>
    <button data-content="activity">Activity</button>
</div>

<div id="content">Overview of the module.</div>

<script>
    const content = {
        overview: "Overview of the module.",
        members: "List of module members.",
        activity: "Recent module activity."
    };

    $("#tabs button").on("click", function () {
        const selected = $(this).data("content");

        $("#content").text(content[selected]);
    });
</script>
</body>
</html>
```

## Jumping in hierarchy

### 3. Breadcrumbs

**Rationale or Context:** Breadcrumbs display the hierarchical path from a higher-level location to the user's current
page. They provide contextual navigation and make the relationship between the current page and its parent sections
visible.

**Problem:** Users navigating through deeply nested content may lose track of their location or need to repeatedly use
the browser's back button to return to a higher-level section.

**Solution:** Display a sequence of links representing the hierarchy leading to the current page. Each link provides
direct access to an ancestor location, while the current page is identified as the final item.

**Usage:** Use breadcrumbs in websites and applications with multiple levels of hierarchical navigation, such as
documentation, product catalogues, file systems, and administrative interfaces. Avoid using them when the information
architecture is flat or the user's location is already obvious.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Breadcrumbs</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<nav aria-label="Breadcrumb">
    <a href="#" data-page="Home">Home</a> /
    <a href="#" data-page="Products">Products</a> /
    <a href="#" data-page="Laptops">Laptops</a> /
    <span>Model X</span>
</nav>

<p id="status"></p>

<script>
    $("nav a").on("click", function (event) {
        event.preventDefault();

        $("#status").text(
                "Navigating to " + $(this).data("page")
        );
    });
</script>
</body>
</html>
```

### 4. Fat Footer

**Rationale or Context:** A Fat Footer is an expanded footer containing multiple groups of navigation links, often
organized by category. It provides access to important destinations and supporting information from the bottom of a
page.

**Problem:** Users reaching the bottom of a long page may need access to other sections, resources, or organizational
information without returning to the top of the page.

**Solution:** Provide a large footer divided into meaningful groups of links. Organize destinations by category and
include relevant secondary navigation, contact information, or supporting resources.

**Usage:** Use fat footers on content-rich websites with many important destinations. They are particularly useful when
the main navigation cannot reasonably contain every available link. Avoid duplicating the entire navigation structure
without a clear organizational purpose.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Fat Footer</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<main>
    <h1>Website content</h1>
    <p>Main page content.</p>
</main>

<footer>
    <section>
        <h3>Products</h3>
        <a href="#">Overview</a><br>
        <a href="#">Features</a><br>
        <a href="#">Pricing</a>
    </section>

    <section>
        <h3>Company</h3>
        <a href="#">About</a><br>
        <a href="#">Careers</a><br>
        <a href="#">Contact</a>
    </section>

    <section>
        <h3>Support</h3>
        <a href="#">Documentation</a><br>
        <a href="#">Help Center</a>
    </section>
</footer>

<script>
    $("footer a").on("click", function (event) {
        event.preventDefault();
        alert("Selected: " + $(this).text());
    });
</script>
</body>
</html>
```

### 5. Modal

**Rationale or Context:** A Modal is a dialog or interface element displayed above the current page. It temporarily
interrupts interaction with the underlying content and directs the user's attention toward a specific task or decision.

**Problem:** Certain interactions require focused attention or additional information, but navigating to a separate page
would interrupt the user's current workflow.

**Solution:** Display the required content in an overlay while keeping the underlying page visible but inactive. Provide
an explicit way to complete, cancel, or dismiss the interaction.

**Usage:** Use modals for focused tasks such as confirmations, short forms, and important decisions. Avoid using them
for lengthy content or interactions that require frequent reference to the underlying page. Provide keyboard
accessibility and support closing with the Escape key when appropriate.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Modal</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        #overlay {
            display: none;
            position: fixed;
            inset: 0;
            background: rgba(0, 0, 0, 0.5);
            padding: 50px;
        }

        #modal {
            background: white;
            padding: 20px;
            max-width: 400px;
            margin: auto;
        }
    </style>
</head>
<body>
<button id="open">Open dialog</button>

<div id="overlay">
    <div id="modal" role="dialog" aria-modal="true"
         aria-labelledby="title">
        <h2 id="title">Confirm action</h2>
        <p>Do you want to continue?</p>
        <button id="confirm">Confirm</button>
        <button id="close">Cancel</button>
    </div>
</div>

<script>
    $("#open").on("click", function () {
        $("#overlay").show();
    });

    $("#close").on("click", function () {
        $("#overlay").hide();
    });

    $("#confirm").on("click", function () {
        $("#overlay").hide();
        alert("Action confirmed.");
    });

    $(document).on("keydown", function (event) {
        if (event.key === "Escape") {
            $("#overlay").hide();
        }
    });
</script>
</body>
</html>
```

### 6. Notifications

**Rationale or Context:** Notifications communicate relevant events, updates, or messages to users. They provide
information about changes in the application or events that may require the user's attention.

**Problem:** Users may not notice important events when information is presented only within the current page or when
they are working in another part of the application.

**Solution:** Display a notification when a relevant event occurs. Use clear messages and distinguish between
informational updates, warnings, errors, and successful operations.

**Usage:** Use notifications for important system events, background operations, status changes, and user-related
updates. Keep messages concise, avoid unnecessary interruptions, and provide access to additional details when required.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Notifications</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="notify">Show notification</button>

<div id="notification" role="status" style="display:none">
    Your changes have been saved.
    <button id="dismiss">Dismiss</button>
</div>

<script>
    $("#notify").on("click", function () {
        $("#notification").fadeIn();
    });

    $("#dismiss").on("click", function () {
        $("#notification").fadeOut();
    });
</script>
</body>
</html>
```

### 7. Shortcut Dropdown

**Rationale or Context:** A Shortcut Dropdown provides quick access to a small collection of related destinations or
actions through a compact control. It allows users to reach secondary options without permanently displaying every
available item.

**Problem:** Displaying every navigation option can consume excessive space, while hiding secondary destinations behind
complex navigation structures can make them difficult to discover.

**Solution:** Present a control that reveals a list of related shortcuts when activated. Keep the available options
clearly labeled and make the menu easy to dismiss.

**Usage:** Use shortcut dropdowns when a small group of secondary destinations or actions should be accessible from a
compact interface element. Avoid placing essential navigation exclusively in an obscure dropdown.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Shortcut Dropdown</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="toggle">Quick links ▼</button>

<ul id="menu" style="display:none">
    <li><a href="#" data-page="Dashboard">Dashboard</a></li>
    <li><a href="#" data-page="Reports">Reports</a></li>
    <li><a href="#" data-page="Settings">Settings</a></li>
</ul>

<p id="status"></p>

<script>
    $("#toggle").on("click", function () {
        $("#menu").toggle();
    });

    $("#menu a").on("click", function (event) {
        event.preventDefault();

        $("#status").text(
                "Selected: " + $(this).data("page")
        );

        $("#menu").hide();
    });
</script>
</body>
</html>
```

### 8. Home Link

**Rationale or Context:** A Home Link provides a consistent navigation path to the main landing page or starting point
of an application or website. It gives users a predictable way to return to the top-level destination.

**Problem:** Users navigating through multiple sections may need a reliable way to return to the main page without
repeatedly using browser navigation.

**Solution:** Provide a clearly identifiable link to the application's home page, commonly through a logo, a navigation
item, or a dedicated home control.

**Usage:** Use home links in websites and applications with multiple destinations or hierarchical sections. Keep their
location and behavior consistent throughout the interface.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home Link</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<nav>
    <a href="#" id="home">Home</a>
    <a href="#" data-page="Products">Products</a>
    <a href="#" data-page="Contact">Contact</a>
</nav>

<h1 id="content">Welcome home</h1>

<script>
    $("#home").on("click", function (event) {
        event.preventDefault();
        $("#content").text("Welcome home");
    });

    $("nav a[data-page]").on("click", function (event) {
        event.preventDefault();
        $("#content").text($(this).data("page"));
    });
</script>
</body>
</html>
```

## Menus

### 9. Vertical Dropdown Menu

**Rationale or Context:** A Vertical Dropdown Menu displays secondary navigation options beneath a parent item. It
allows a website to expose deeper navigation levels without permanently occupying space with every available
destination.

**Problem:** A website may contain multiple sections and subsections, but displaying all navigation links simultaneously
can make the interface crowded.

**Solution:** Display the main navigation items in a horizontal row and reveal a vertically arranged submenu when a
parent item is activated or hovered over.

**Usage:** Use vertical dropdown menus for relatively small hierarchical navigation structures, particularly when there
are approximately 2–9 main sections. Support both pointer and keyboard interaction. Avoid relying exclusively on hover
because it can be difficult to use on touch devices.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Vertical Dropdown Menu</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<nav>
    <button id="products">Products ▼</button>

    <ul id="submenu" style="display:none">
        <li><a href="#">Laptops</a></li>
        <li><a href="#">Phones</a></li>
        <li><a href="#">Accessories</a></li>
    </ul>
</nav>

<script>
    $("#products").on("click", function () {
        $("#submenu").slideToggle(150);
    });

    $(document).on("click", function (event) {
        if (!$(event.target).closest("nav").length) {
            $("#submenu").slideUp(150);
        }
    });
</script>
</body>
</html>
```

### 10. Accordion Menu

**Rationale or Context:** An Accordion Menu organizes navigation into expandable sections. Each section reveals its
child links when activated, allowing users to browse a hierarchy without displaying every option simultaneously.

**Problem:** A navigation structure may contain multiple sections with several subsections, making a permanently
expanded menu too large for the available space.

**Solution:** Present parent sections as expandable items. When a user selects a section, reveal its child links and
optionally collapse other expanded sections.

**Usage:** Use accordion menus for hierarchical navigation with several parent sections and a limited number of levels.
They are particularly useful in sidebars and interfaces with constrained vertical space. Avoid using them when users
need to compare or access many sections simultaneously.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Accordion Menu</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<nav>
    <button class="section">Products ▼</button>
    <ul class="submenu" style="display:none">
        <li>Laptops</li>
        <li>Phones</li>
    </ul>

    <button class="section">Services ▼</button>
    <ul class="submenu" style="display:none">
        <li>Consulting</li>
        <li>Support</li>
    </ul>

    <button class="section">Company ▼</button>
    <ul class="submenu" style="display:none">
        <li>About</li>
        <li>Careers</li>
    </ul>
</nav>

<script>
    $(".section").on("click", function () {
        const submenu = $(this).next(".submenu");

        $(".submenu").not(submenu).slideUp(150);
        submenu.slideToggle(150);
    });
</script>
</body>
</html>
```

### 11. Horizontal Dropdown Menu

**Rationale or Context:** A Horizontal Dropdown Menu reveals submenu options beside a parent navigation item, extending
the navigation structure horizontally. It allows users to access deeper levels of a hierarchy while keeping the primary
navigation compact.

**Problem:** A website may have several main sections with nested subsections, but displaying the entire hierarchy
permanently can consume too much space.

**Solution:** Display primary navigation items in a vertical list and reveal the corresponding submenu horizontally when
a parent item is activated.

**Usage:** Use horizontal dropdown menus when navigation has a small number of hierarchical levels and users need to
access subsections without navigating through multiple intermediate pages. Support keyboard and touch interaction rather
than relying only on hover.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Horizontal Dropdown Menu</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<nav>
    <ul>
        <li>
            <button class="parent">Products →</button>
            <ul class="submenu" style="display:none">
                <li>Laptops</li>
                <li>Phones</li>
                <li>Accessories</li>
            </ul>
        </li>
        <li>
            <button class="parent">Services →</button>
            <ul class="submenu" style="display:none">
                <li>Consulting</li>
                <li>Support</li>
            </ul>
        </li>
    </ul>
</nav>

<script>
    $(".parent").on("click", function () {
        const submenu = $(this).next(".submenu");

        $(".submenu").not(submenu).hide();
        submenu.toggle();
    });
</script>
</body>
</html>
```

## Content

### 12. Adaptable View

**Rationale or Context:** An Adaptable View allows users to change how information is presented without changing the
underlying data. Different views can emphasize different aspects of the same content.

**Problem:** Users may have different preferences or tasks that require different ways of examining the same
information. A single fixed presentation may not support all of these needs effectively.

**Solution:** Provide alternative representations of the same dataset, such as a list, grid, or table. Allow users to
switch between views while preserving the underlying content and relevant state.

**Usage:** Use adaptable views in catalogues, dashboards, file managers, and other interfaces where users benefit from
multiple presentation formats. Make the available views distinguishable and preserve important filters or selections
when switching.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Adaptable View</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        .grid {
            display: flex;
            gap: 10px;
        }

        .grid .item {
            padding: 20px;
            background: #eee;
        }

        .list .item {
            padding: 5px;
            border-bottom: 1px solid #ccc;
        }
    </style>
</head>
<body>
<button data-view="list">List view</button>
<button data-view="grid">Grid view</button>

<div id="items" class="list">
    <div class="item">Product A</div>
    <div class="item">Product B</div>
    <div class="item">Product C</div>
</div>

<script>
    $("button[data-view]").on("click", function () {
        $("#items")
                .removeClass("list grid")
                .addClass($(this).data("view"));
    });
</script>
</body>
</html>
```

### 13. Article List

**Rationale or Context:** An Article List presents multiple articles or content items in a structured, scannable format.
Each entry provides enough information for users to identify its subject and decide whether to open it.

**Problem:** Users need to browse a collection of articles, but presenting complete articles simultaneously would make
it difficult to scan and compare available content.

**Solution:** Display articles as a list containing relevant information such as titles, summaries, publication dates,
and links to full content.

**Usage:** Use article lists for news websites, blogs, documentation, knowledge bases, and other content-oriented
applications. Organize entries consistently and provide pagination or other navigation when the collection becomes
large.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Article List</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<ul id="articles">
    <li>
        <h3>Introduction to Databases</h3>
        <p>Learn the fundamentals of database systems.</p>
    </li>
    <li>
        <h3>Understanding APIs</h3>
        <p>Explore how applications communicate.</p>
    </li>
    <li>
        <h3>Web Security Basics</h3>
        <p>Discover common web security principles.</p>
    </li>
</ul>

<script>
    $("#articles li").on("click", function () {
        $(this).find("p").slideToggle();
    });
</script>
</body>
</html>
```

### 14. Tagging

**Rationale or Context:** Tagging associates content with descriptive labels that represent its subjects,
characteristics, or categories. Tags provide an additional way to organize and discover related information.

**Problem:** Content may belong to multiple subjects or concepts, making a single hierarchical category insufficient for
describing all relevant relationships.

**Solution:** Associate one or more descriptive tags with each content item. Allow users to browse or filter content
based on these labels.

**Usage:** Use tagging in content management systems, blogs, knowledge bases, and collaborative platforms where items
can belong to multiple topics. Keep tag names consistent and avoid creating excessive synonyms for the same concept.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Tagging</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button class="tag" data-tag="Java">Java</button>
<button class="tag" data-tag="JavaScript">JavaScript</button>
<button class="tag" data-tag="Python">Python</button>

<ul>
    <li data-tags="Java">Java fundamentals</li>
    <li data-tags="JavaScript">JavaScript basics</li>
    <li data-tags="Java Python">Programming concepts</li>
</ul>

<script>
    $(".tag").on("click", function () {
        const selected = $(this).data("tag");

        $("li").each(function () {
            const tags = $(this).data("tags").split(" ");

            $(this).toggle(tags.includes(selected));
        });
    });
</script>
</body>
</html>
```

### 15. Pagination

**Rationale or Context:** Pagination divides a large collection of content into separate pages. It allows users to
navigate through manageable groups of results instead of loading or displaying the entire collection at once.

**Problem:** Displaying a very large collection simultaneously can make browsing difficult and increase rendering or
loading costs.

**Solution:** Divide the collection into pages containing a defined number of items. Provide navigation controls for
moving between pages and indicate the current page.

**Usage:** Use pagination for large result sets, article collections, product catalogues, and administrative tables. It
is particularly useful when users need a clear sense of position within a finite collection. Avoid pagination when
continuous browsing is more appropriate.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Pagination</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<ul id="items"></ul>

<button id="previous">Previous</button>
<span id="page"></span>
<button id="next">Next</button>

<script>
    const items = Array.from(
            {length: 12},
            (_, index) => "Item " + (index + 1)
    );

    const pageSize = 4;
    let currentPage = 0;

    function render() {
        const start = currentPage * pageSize;

        $("#items").empty();

        items.slice(start, start + pageSize).forEach(item => {
            $("#items").append($("<li>").text(item));
        });

        $("#page").text(
                "Page " + (currentPage + 1) + " of " +
                Math.ceil(items.length / pageSize)
        );

        $("#previous").prop("disabled", currentPage === 0);
        $("#next").prop(
                "disabled",
                start + pageSize >= items.length
        );
    }

    $("#previous").on("click", function () {
        currentPage--;
        render();
    });

    $("#next").on("click", function () {
        currentPage++;
        render();
    });

    render();
</script>
</body>
</html>
```

### 16. Categorization

**Rationale or Context:** Categorization organizes content into predefined groups based on shared characteristics. It
provides a structured way to browse information and understand relationships between related items.

**Problem:** A large collection of unrelated or unorganized content can make it difficult for users to locate relevant
information.

**Solution:** Assign content to meaningful categories and present those categories as navigation or filtering options.
Keep the classification structure understandable and consistent.

**Usage:** Use categorization in product catalogues, documentation, content management systems, and other interfaces
containing collections of related items. Use a clear hierarchy when categories contain subcategories, and avoid
unnecessary fragmentation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Categorization</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<select id="category">
    <option value="all">All categories</option>
    <option value="electronics">Electronics</option>
    <option value="books">Books</option>
</select>

<ul id="products">
    <li data-category="electronics">Laptop</li>
    <li data-category="electronics">Phone</li>
    <li data-category="books">Programming Book</li>
    <li data-category="books">Design Book</li>
</ul>

<script>
    $("#category").on("change", function () {
        const category = $(this).val();

        $("#products li").each(function () {
            const matches =
                    category === "all" ||
                    $(this).data("category") === category;

            $(this).toggle(matches);
        });
    });
</script>
</body>
</html>
```

### 17. Cards

**Rationale or Context:** Cards group related information and actions into self-contained visual units. They allow users
to scan collections of content while maintaining a consistent structure for each item.

**Problem:** Presenting multiple content items in an unstructured layout makes it difficult to distinguish individual
items and identify their relevant information or actions.

**Solution:** Display each item within a separate container that groups its title, description, image, metadata, and
relevant actions. Maintain a consistent structure across the collection.

**Usage:** Use cards for dashboards, product listings, article previews, profiles, and collections of related content.
Keep card content focused and ensure that interactive areas and actions are clearly identifiable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Cards</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div class="card">
    <h3>Product A</h3>
    <p>First product description.</p>
    <button class="details">View details</button>
</div>

<div class="card">
    <h3>Product B</h3>
    <p>Second product description.</p>
    <button class="details">View details</button>
</div>

<p id="status"></p>

<script>
    $(".details").on("click", function () {
        const title = $(this).siblings("h3").text();

        $("#status").text("Selected: " + title);
    });
</script>
</body>
</html>
```

### 18. Carousel

**Rationale or Context:** A Carousel displays a collection of items within a shared viewing area and allows users to
move between them sequentially. It presents multiple items without requiring all of them to occupy the screen
simultaneously.

**Problem:** A limited display area may not provide enough space to show every item in a collection at once.

**Solution:** Display one or more items within a viewing area and provide controls for navigating forward or backward
through the collection. Indicate the user's current position when appropriate.

**Usage:** Use carousels for featured content, product images, promotional items, and other collections where sequential
browsing is appropriate. Avoid hiding essential information in a carousel that users may not discover, and provide
accessible navigation controls.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Carousel</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div id="carousel">
    <div class="slide">Slide 1</div>
    <div class="slide" style="display:none">Slide 2</div>
    <div class="slide" style="display:none">Slide 3</div>
</div>

<button id="previous">Previous</button>
<button id="next">Next</button>

<script>
    const slides = $(".slide");
    let current = 0;

    function showSlide() {
        slides.hide().eq(current).show();
    }

    $("#next").on("click", function () {
        current = (current + 1) % slides.length;
        showSlide();
    });

    $("#previous").on("click", function () {
        current = (current - 1 + slides.length) % slides.length;
        showSlide();
    });

    showSlide();
</script>
</body>
</html>
```

### 19. Progressive Disclosure

**Rationale or Context:** Progressive Disclosure reveals information and functionality gradually, presenting users with
the most relevant content first and making additional details available when needed.

**Problem:** Showing every available option or detail simultaneously can overwhelm users and make important information
difficult to identify.

**Solution:** Display essential information by default and reveal secondary information through user actions, such as
expanding sections, selecting options, or opening additional details.

**Usage:** Use progressive disclosure in complex forms, settings pages, advanced search interfaces, and applications
with optional or infrequently used functionality. Keep important information discoverable and avoid hiding essential
actions behind unnecessary interactions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Progressive Disclosure</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Basic settings</h3>

<label>
    Username:
    <input type="text">
</label>

<button id="advanced">Show advanced settings</button>

<div id="details" style="display:none">
    <h3>Advanced settings</h3>
    <label>
        API endpoint:
        <input type="url">
    </label>
    <br>
    <label>
        Debug mode:
        <input type="checkbox">
    </label>
</div>

<script>
    $("#advanced").on("click", function () {
        $("#details").slideToggle();

        $(this).text(
                $("#details").is(":visible")
                        ? "Hide advanced settings"
                        : "Show advanced settings"
        );
    });
</script>
</body>
</html>
```

### 20. Continuous Scrolling

**Rationale or Context:** Continuous Scrolling loads or reveals additional content as users move through a page. It
allows users to browse a collection without explicitly navigating between separate pages.

**Problem:** Requiring users to navigate through multiple pages can interrupt browsing, particularly when they are
exploring a large collection of related content.

**Solution:** Append additional content as the user approaches the end of the currently displayed collection. Maintain
the existing content and provide an indication when more items are being loaded.

**Usage:** Use continuous scrolling for feeds, social timelines, and collections where users benefit from uninterrupted
browsing. Avoid it when users need precise location, direct access to specific pages, or easy comparison between distant
items. Provide an accessible alternative and consider performance when the collection becomes large.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Continuous Scrolling</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<ul id="items"></ul>
<p id="status">Scroll down to load more.</p>

<script>
    let nextItem = 1;
    let loading = false;

    function loadItems() {
        if (loading) return;

        loading = true;

        for (let i = 0; i < 5; i++) {
            $("#items").append(
                    $("<li>").text("Item " + nextItem++)
            );
        }

        loading = false;
    }

    $(window).on("scroll", function () {
        const nearBottom =
                $(window).scrollTop() + $(window).height() >=
                $(document).height() - 100;

        if (nearBottom) {
            loadItems();
        }
    });

    loadItems();
</script>
</body>
</html>
```

### 21. Tag Cloud

**Rationale or Context:** A Tag Cloud displays a collection of tags, often varying their visual size or emphasis to
represent their relative frequency, importance, or popularity. It provides an overview of the subjects associated with a
content collection.

**Problem:** Users may need an overview of the most common topics in a collection without browsing every individual
item.

**Solution:** Display tags together in a compact visual arrangement. Use visual emphasis to communicate relevant
differences, and make each tag selectable to navigate to or filter associated content.

**Usage:** Use tag clouds when users benefit from discovering prominent topics or browsing content through descriptive
labels. Avoid using them when there are too many tags or when the visual differences do not communicate a meaningful
relationship.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Tag Cloud</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        .tag {
            margin: 5px;
            cursor: pointer;
        }

        .small {
            font-size: 12px;
        }

        .medium {
            font-size: 18px;
        }

        .large {
            font-size: 26px;
        }
    </style>
</head>
<body>
<div id="cloud">
    <span class="tag small">Testing</span>
    <span class="tag large">Java</span>
    <span class="tag medium">Databases</span>
    <span class="tag large">Programming</span>
    <span class="tag small">Security</span>
</div>

<p id="status"></p>

<script>
    $(".tag").on("click", function () {
        $("#status").text("Selected topic: " + $(this).text());
    });
</script>
</body>
</html>
```

### 22. Event Calendar

**Rationale or Context:** An Event Calendar presents scheduled events in a chronological calendar layout. It helps users
understand when events occur and how they relate to other dates or activities.

**Problem:** A simple list of events may not communicate their distribution over time or make it easy to identify events
occurring on particular dates.

**Solution:** Organize events by date using a calendar representation. Allow users to navigate between relevant time
periods and inspect the events associated with individual dates.

**Usage:** Use event calendars for scheduling, appointments, conferences, bookings, and other time-based activities.
Make dates and event details clear, support relevant time zones, and provide an alternative list view when appropriate.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Event Calendar</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>November 2026</h3>

<table border="1">
    <tr>
        <th>Mon</th>
        <th>Tue</th>
        <th>Wed</th>
        <th>Thu</th>
        <th>Fri</th>
        <th>Sat</th>
        <th>Sun</th>
    </tr>
    <tr>
        <td>9</td>
        <td>10</td>
        <td>11</td>
        <td>12</td>
        <td>13</td>
        <td>14</td>
        <td>15</td>
    </tr>
    <tr>
        <td>16</td>
        <td>17</td>
        <td>18</td>
        <td>19</td>
        <td>20</td>
        <td>21</td>
        <td>22</td>
    </tr>
</table>

<p id="status"></p>

<script>
    $("td").on("click", function () {
        $("#status").text(
                "Selected day: " + $(this).text()
        );
    });
</script>
</body>
</html>
```

### 23. Archive

**Rationale or Context:** An Archive provides access to older or inactive content that is no longer part of the primary
active view. It preserves historical information while keeping the main interface focused on current content.

**Problem:** Older items can clutter active lists and make it difficult for users to focus on current information, but
permanently deleting them may result in the loss of useful historical records.

**Solution:** Move inactive or older items into an archive area where users can browse, search, or restore them when
appropriate.

**Usage:** Use archives for messages, documents, projects, records, and other content that should be retained but does
not need to remain in the primary interface. Clearly distinguish archiving from deletion and communicate retention
policies when relevant.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Archive</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Active items</h3>
<ul id="active">
    <li>
        Project A
        <button class="archive">Archive</button>
    </li>
    <li>
        Project B
        <button class="archive">Archive</button>
    </li>
</ul>

<h3>Archived items</h3>
<ul id="archived"></ul>

<script>
    $("#active").on("click", ".archive", function () {
        const item = $(this).parent();

        item.find("button").remove();
        $("#archived").append(item);
    });
</script>
</body>
</html>
```

### 24. Thumbnail

**Rationale or Context:** A Thumbnail is a reduced representation of a larger image, document, or media item. It
provides a visual preview that allows users to identify content without loading or displaying the full-sized resource.

**Problem:** Displaying full-sized media for every item in a collection can consume excessive screen space and increase
loading costs.

**Solution:** Present smaller preview images that represent the associated content. Allow users to open or inspect the
full-sized resource when they select a thumbnail.

**Usage:** Use thumbnails in image galleries, document collections, video listings, and file browsers. Maintain
sufficient image quality for recognition and provide meaningful alternative text for accessibility.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Thumbnail</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<img class="thumbnail"
     src="https://placehold.co/100x70"
     alt="Image preview"
     data-full="https://placehold.co/600x400"
     style="cursor:pointer">

<div id="preview" style="display:none">
    <img id="fullImage" src="" alt="Full-size image">
    <button id="close">Close</button>
</div>

<script>
    $(".thumbnail").on("click", function () {
        $("#fullImage").attr("src", $(this).data("full"));
        $("#preview").show();
    });

    $("#close").on("click", function () {
        $("#preview").hide();
        $("#fullImage").attr("src", "");
    });
</script>
</body>
</html>
```

### 25. Favorites

**Rationale or Context:** Favorites allow users to mark selected items for quick access later. They provide a personal
way to organize frequently used or particularly relevant content.

**Problem:** Users may need to revisit specific items within a large collection, but repeatedly searching or navigating
to those items can be inconvenient.

**Solution:** Provide a control that allows users to add or remove items from a favorites collection. Make the selected
state visible and provide a dedicated location for accessing saved items.

**Usage:** Use favorites in product catalogues, content platforms, file managers, and applications where users benefit
from maintaining a personal collection of important items. Persist selections when appropriate and make the favorite
state easy to change.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Favorites</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<ul>
    <li>
        Article A
        <button class="favorite">☆</button>
    </li>
    <li>
        Article B
        <button class="favorite">☆</button>
    </li>
</ul>

<h3>Favorites</h3>
<ul id="favorites"></ul>

<script>
    $(".favorite").on("click", function () {
        const button = $(this);
        const item = button.parent();
        const name = item.clone().children().remove().end().text().trim();

        if (button.text() === "☆") {
            button.text("★");
            $("#favorites").append($("<li>").text(name));
        } else {
            button.text("☆");

            $("#favorites li").filter(function () {
                return $(this).text() === name;
            }).remove();
        }
    });
</script>
</body>
</html>
```

## Gestures

### 26. Pull to Refresh

**Rationale or Context:** Pull to Refresh allows users to request updated content by dragging a scrollable view downward
beyond its normal starting position. It provides a gesture-based alternative to a dedicated refresh control.

**Problem:** Users may want to retrieve the latest information without navigating away from the current view or
searching for a refresh button.

**Solution:** Detect a downward pull gesture when the content is already at the top of its scroll position. Trigger a
refresh operation when the gesture passes a defined threshold and provide feedback while the content is being updated.

**Usage:** Use pull to refresh in mobile applications and touch-oriented interfaces that display frequently updated
content, such as feeds, message lists, and dashboards. Provide an alternative refresh mechanism and avoid triggering the
action during ordinary scrolling.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pull to Refresh</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="status">Pull down to refresh.</p>
<div id="content">
    <p>Content item 1</p>
    <p>Content item 2</p>
    <p>Content item 3</p>
    <p>Content item 4</p>
    <p>Content item 5</p>
    <p>Content item 6</p>
    <p>Content item 7</p>
    <p>Content item 8</p>
    <p>Content item 9</p>
    <p>Content item 10</p>
</div>

<script>
    let startY = 0;
    let pulling = false;

    $(document).on("touchstart", function (event) {
        if ($(window).scrollTop() === 0) {
            startY = event.originalEvent.touches[0].clientY;
            pulling = true;
        }
    });

    $(document).on("touchend", function (event) {
        if (!pulling) return;

        const endY = event.originalEvent.changedTouches[0].clientY;
        const distance = endY - startY;

        if (distance > 80 && $(window).scrollTop() === 0) {
            $("#status").text("Refreshing...");

            setTimeout(function () {
                $("#status").text("Content updated.");
            }, 1000);
        }

        pulling = false;
    });
</script>
</body>
</html>
```
