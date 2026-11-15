# Information Architecture Patterns

**Information Architecture (IA)** is the practice of organizing, structuring, labeling, and presenting information
within digital products so users can find what they need and understand how content is related. A well-designed
information architecture reflects users' mental models rather than the internal structure of the organization, reducing
confusion and the cognitive effort required to navigate complex systems.

IA is built around four interconnected systems: **organization**, which groups content into meaningful structures and
categories; **labeling**, which uses clear and consistent terms to describe information and functionality;
**navigation**, which provides paths through the content; and **search**, which enables users to find information
directly. Together, these systems establish a predictable structure and help users understand where information belongs
and how to access it.

Content can be organized using three fundamental structures: **hierarchical**, which arranges information from general
categories to more specific levels; **sequential**, which guides users through a predefined series of steps; and
**matrix**, which allows users to access the same content through multiple criteria, such as topic, date, or type. The
choice depends on the content, user needs, and tasks the system supports. Effective organization also relies on
meaningful categorization and consistent labels that use familiar language rather than internal terminology.

Information architecture patterns provide reusable solutions for common content organization and presentation problems.
They include approaches such as **Feature, Search, and Browse**, which offers multiple ways to discover content;
**Streams and Feeds**, which presents continuously updated information; **Dashboard**, which brings together important
information from multiple sources; **Wizard**, which divides complex tasks into guided steps; and **Alternative Views**,
which presents the same information in different formats. Other patterns support specialized needs, such as media
browsing, tagging, help systems, and direct access to frequently used mobile functions.

The central goal of information architecture is to make information understandable, discoverable, and accessible. Its
effectiveness depends on organizing content around users' expectations, providing consistent terminology, and offering
appropriate ways to browse, navigate, and search.

## 1. Feature, Search, and Browse

**Rationale or Context:** Feature, Search, and Browse combines three complementary ways of accessing information:
discovering highlighted content, searching for specific information, and browsing through categories. It is commonly
used on home pages, content portals, and online stores where users have different intentions and levels of familiarity
with the available content.

**Problem:** Some users know exactly what they are looking for and want to search directly, while others prefer
exploring categories or discovering highlighted content. An interface that provides only one access method limits users
and makes it harder for them to find relevant information.

**Solution:** Divide the interface into three clearly distinguishable areas: a featured section for important or
promoted content, a search field for direct access, and a browsing section containing categories or topics. Keep search
readily accessible and allow users to move naturally between searching and browsing.

**Usage:** Use this pattern on home pages, content portals, online stores, and applications with large collections of
information. For example, an electronics store can display a promotional offer, provide a search field with suggestions,
and show categories such as Laptops, Phones, and Televisions. Users can search for a known product, browse a category,
or discover something through the featured content.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Feature, Search, and Browse</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 40px auto;
            padding: 0 20px;
        }

        section {
            margin-bottom: 20px;
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        input {
            width: 100%;
            padding: 10px;
            box-sizing: border-box;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .categories {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }
    </style>
</head>
<body>
<h1>Discover Products</h1>

<section>
    <h2>Featured</h2>
    <p>Special offer: 20% off selected laptops.</p>
    <button id="featured">View offer</button>
</section>

<section>
    <h2>Search</h2>
    <input id="search" type="search" placeholder="Search products...">
    <ul id="results"></ul>
</section>

<section>
    <h2>Browse Categories</h2>
    <div class="categories">
        <button data-category="Laptops">Laptops</button>
        <button data-category="Phones">Phones</button>
        <button data-category="Televisions">Televisions</button>
    </div>
    <p id="selection" aria-live="polite"></p>
</section>

<script>
    const products = ["Laptop Pro", "Laptop Air", "Phone X", "Phone Mini", "Smart Television"];

    $("#search").on("input", function () {
        const query = $(this).val().trim().toLowerCase();
        const matches = products.filter(product =>
                product.toLowerCase().includes(query)
        );

        $("#results").empty();

        if (query) {
            if (matches.length) {
                matches.forEach(product => $("<li>").text(product).appendTo("#results"));
            } else {
                $("<li>").text("No results found.").appendTo("#results");
            }
        }
    });

    $("[data-category]").on("click", function () {
        $("#selection").text("Browsing: " + $(this).data("category"));
    });

    $("#featured").on("click", function () {
        $("#selection").text("Featured offer selected.");
    });
</script>
</body>
</html>
```

## 2. Streams and Feeds

**Rationale or Context:** Streams and Feeds present continuously updated information as a chronological or ranked
sequence of independent content items. They are common in social networks, news aggregators, email applications,
collaboration platforms, and activity logs, where users need to keep up with information from multiple sources.

**Problem:** A large and continuously growing amount of information makes it difficult for users to stay informed.
Important content can become buried among newer entries, and automatically updating feeds can interrupt reading or make
users lose their current position.

**Solution:** Present content as a vertical sequence of independent entries containing relevant information such as the
source, timestamp, preview, and available actions. Preserve the user's reading position when new items arrive and
indicate their availability without automatically moving existing content. Provide filtering and, where appropriate, a
choice between chronological and ranked ordering.

**Usage:** Use this pattern when users need to monitor frequently changing information from multiple sources. Examples
include social media feeds, news aggregators, email inboxes, and activity streams. A collaboration application can
display messages chronologically and indicate that new messages are available without moving the user's current reading
position.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Streams and Feeds</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .feed-item {
            padding: 15px;
            border-bottom: 1px solid #ddd;
        }

        .feed-item small {
            color: #666;
        }

        button {
            padding: 10px;
            cursor: pointer;
        }

        #new-posts {
            display: none;
            margin: 15px 0;
        }
    </style>
</head>
<body>
<h1>Activity Feed</h1>

<button id="new-posts">3 new posts available</button>

<div id="feed">
    <article class="feed-item">
        <strong>Alice</strong>
        <p>Published a new project update.</p>
        <small>10:30 AM</small>
    </article>
    <article class="feed-item">
        <strong>Bob</strong>
        <p>Commented on the latest discussion.</p>
        <small>10:15 AM</small>
    </article>
    <article class="feed-item">
        <strong>Carol</strong>
        <p>Shared a useful resource.</p>
        <small>09:45 AM</small>
    </article>
</div>

<script>
    const newPosts = [
        {author: "David", message: "Created a new discussion.", time: "10:45 AM"},
        {author: "Emma", message: "Shared a project document.", time: "10:40 AM"},
        {author: "Frank", message: "Updated a task.", time: "10:35 AM"}
    ];

    $("#new-posts").on("click", function () {
        newPosts.forEach(post => {
            const item = $("<article>", {class: "feed-item"});

            $("<strong>").text(post.author).appendTo(item);
            $("<p>").text(post.message).appendTo(item);
            $("<small>").text(post.time).appendTo(item);

            $("#feed").prepend(item);
        });

        $(this).hide();
    });

    // Simulate new content arriving without moving the feed.
    setTimeout(() => $("#new-posts").show(), 1500);
</script>
</body>
</html>
```

## 3. Dashboard

**Rationale or Context:** A Dashboard consolidates information from multiple sources into a single overview. It presents
important metrics, statuses, notifications, and activities in separate visual components, allowing users to understand
the current state of a system without visiting multiple pages.

**Problem:** When information is distributed across multiple pages, reports, and services, users must repeatedly
navigate between them to understand what is happening. Important changes and warnings can be overlooked, making
monitoring and decision-making less efficient.

**Solution:** Organize relevant information into a collection of independent visual components, such as metric cards,
charts, status indicators, alerts, and activity lists. Establish a clear visual hierarchy that emphasizes the most
important information and allows secondary details to remain accessible without overwhelming the interface. Where
appropriate, provide filters and configurable components.

**Usage:** Use dashboards in administrative portals, business intelligence systems, monitoring applications, financial
platforms, and personal productivity tools. For example, an instructor's dashboard can display courses, assignments
awaiting evaluation, upcoming deadlines, and recent activity. The layout should reflect the user's primary monitoring
and decision-making tasks.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 900px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .dashboard {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 15px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .value {
            font-size: 28px;
            font-weight: bold;
        }

        button {
            padding: 8px 12px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Dashboard</h1>
<button id="refresh">Refresh data</button>

<div class="dashboard">
    <section class="card">
        <h2>Active Users</h2>
        <p class="value" id="users">1,240</p>
    </section>
    <section class="card">
        <h2>Pending Tasks</h2>
        <p class="value" id="tasks">18</p>
    </section>
    <section class="card">
        <h2>Completed Tasks</h2>
        <p class="value" id="completed">86</p>
    </section>
    <section class="card">
        <h2>System Status</h2>
        <p class="value">Operational</p>
    </section>
</div>

<script>
    $("#refresh").on("click", function () {
        $("#users").text("1,258");
        $("#tasks").text("15");
        $("#completed").text("89");
    });
</script>
</body>
</html>
```

## 4. Wizard

**Rationale or Context:** A Wizard organizes a complex task into a sequence of smaller, manageable steps. Each step
focuses on a specific part of the process, helping users understand what information is required and how much work
remains before completion.

**Problem:** Presenting many fields, decisions, and dependencies on a single page can overwhelm users and increase the
likelihood of errors. Some decisions depend on previous answers, making it difficult to present the entire process as
one continuous form.

**Solution:** Divide the process into a limited number of clearly identified steps, each with a descriptive title and
relevant input fields. Provide navigation controls such as Back, Next, and Finish, together with a progress indicator or
sequence map. Preserve previously entered information when users navigate between steps and provide a final review
before submission.

**Usage:** Use this pattern for relatively complex tasks that users perform infrequently or for the first time, such as
registration, installation, checkout, configuration, and application setup. A purchasing process can guide users through
their cart, delivery address, shipping method, and payment details before displaying a final confirmation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Wizard</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .step {
            display: none;
            padding: 20px 0;
        }

        .step.active {
            display: block;
        }

        input {
            display: block;
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            box-sizing: border-box;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        .progress {
            margin: 20px 0;
        }
    </style>
</head>
<body>
<h1>Account Setup</h1>
<p class="progress" id="progress">Step 1 of 3</p>

<form id="wizard">
    <section class="step active">
        <h2>Personal Information</h2>
        <input name="name" placeholder="Full name" required>
    </section>

    <section class="step">
        <h2>Contact Information</h2>
        <input name="email" type="email" placeholder="Email address" required>
    </section>

    <section class="step">
        <h2>Review</h2>
        <p id="review"></p>
    </section>

    <button type="button" id="back" disabled>Back</button>
    <button type="button" id="next">Next</button>
</form>

<script>
    const steps = $(".step");
    let currentStep = 0;

    function showStep() {
        steps.removeClass("active").eq(currentStep).addClass("active");

        $("#progress").text(`Step ${currentStep + 1} of ${steps.length}`);
        $("#back").prop("disabled", currentStep === 0);
        $("#next").text(currentStep === steps.length - 1 ? "Finish" : "Next");
    }

    $("#next").on("click", function () {
        const currentFields = steps.eq(currentStep).find(":input[required]");

        for (const field of currentFields) {
            if (!field.checkValidity()) {
                field.reportValidity();
                return;
            }
        }

        if (currentStep < steps.length - 1) {
            currentStep++;

            if (currentStep === steps.length - 1) {
                const name = $("#wizard [name='name']").val();
                const email = $("#wizard [name='email']").val();
                $("#review").text(`Name: ${name} | Email: ${email}`);
            }

            showStep();
        } else {
            alert("Setup completed!");
        }
    });

    $("#back").on("click", function () {
        if (currentStep > 0) {
            currentStep--;
            showStep();
        }
    });
</script>
</body>
</html>
```

## 5. Categorization

**Recommended pattern · Rank 5/16**

**Rationale or Context:** Categorization organizes information into meaningful groups based on shared characteristics,
topics, purposes, or other relationships. It provides a predictable structure that helps users understand the available
content and navigate from general categories to more specific items.

**Problem:** Large collections of unorganized information are difficult to explore. When categories are unclear,
inconsistent, or overlap excessively, users struggle to predict where information belongs and where they should look for
it.

**Solution:** Group related information into clearly named categories and, when necessary, organize them into
hierarchical levels and subcategories. Use terminology that reflects the users' mental models rather than internal
organizational structures. Keep category boundaries understandable and provide alternative access when an item
reasonably belongs to multiple categories.

**Usage:** Use categorization in online stores, document repositories, educational platforms, content management
systems, and knowledge bases. For example, an online store can organize products into Electronics, Clothing, and Home
Appliances, with more specific subcategories under each group. Categories should reflect how customers naturally think
about and search for products.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Categorization</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .categories {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
            margin-bottom: 20px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        li {
            padding: 8px;
        }
    </style>
</head>
<body>
<h1>Product Categories</h1>

<div class="categories">
    <button data-category="All">All</button>
    <button data-category="Electronics">Electronics</button>
    <button data-category="Clothing">Clothing</button>
    <button data-category="Home">Home Appliances</button>
</div>

<ul id="products"></ul>

<script>
    const items = [
        {name: "Laptop", category: "Electronics"},
        {name: "Smartphone", category: "Electronics"},
        {name: "Jacket", category: "Clothing"},
        {name: "T-Shirt", category: "Clothing"},
        {name: "Vacuum Cleaner", category: "Home"}
    ];

    function render(category) {
        $("#products").empty();

        items
                .filter(item => category === "All" || item.category === category)
                .forEach(item => $("<li>").text(item.name).appendTo("#products"));
    }

    $("[data-category]").on("click", function () {
        render($(this).data("category"));
    });

    render("All");
</script>
</body>
</html>
```

## 6. Alternative Views

**Recommended pattern · Rank 6/16**

**Rationale or Context:** Alternative Views allow the same information to be presented in different visual or structural
representations. Each view emphasizes different characteristics of the underlying data, allowing users to select the
representation that best supports their current task.

**Problem:** A single presentation format cannot satisfy every user scenario. A list may be suitable for comparing
details, while a grid may be better for visual recognition, and a calendar may be more useful for understanding events
over time. Simply changing the size of rows or columns does not provide genuinely different perspectives.

**Solution:** Provide a small number of distinct views that operate on the same underlying data model. Use clear
controls such as tabs, buttons, or icons to switch between representations. Preserve relevant state, including
selections, filters, and search criteria, when changing views so that users do not lose their context.

**Usage:** Use this pattern in file managers, document editors, content management systems, project management
applications, and booking platforms. For example, a file manager can display the same files as a list containing
detailed metadata or as a grid containing visual previews. Switching views should change only the presentation, not the
underlying information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Alternative Views</title>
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
            margin-right: 5px;
        }

        #items {
            margin-top: 20px;
        }

        #items.grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(140px, 1fr));
            gap: 10px;
        }

        .item {
            padding: 15px;
            border: 1px solid #ddd;
            margin-bottom: 8px;
        }

        #items.grid .item {
            margin: 0;
        }
    </style>
</head>
<body>
<h1>Project Files</h1>

<button data-view="list">List View</button>
<button data-view="grid">Grid View</button>

<div id="items" class="list">
    <article class="item">Project Plan.pdf</article>
    <article class="item">Design.png</article>
    <article class="item">Requirements.docx</article>
    <article class="item">Presentation.pptx</article>
</div>

<script>
    $("[data-view]").on("click", function () {
        $("#items")
                .removeClass("list grid")
                .addClass($(this).data("view"));
    });
</script>
</body>
</html>
```

## 7. Media Browser

**Recommended pattern · Rank 7/16**

**Rationale or Context:** A Media Browser provides a visual interface for navigating and managing large collections of
images, videos, and other media files. It emphasizes visual recognition through thumbnails and previews while providing
access to metadata, filtering, grouping, and actions on individual items or collections.

**Problem:** Traditional text-based lists and file browsers are inefficient for collections where visual recognition is
more important than filenames. Users may need to inspect, organize, compare, and manage hundreds or thousands of media
items without opening each file individually.

**Solution:** Present media items in a central thumbnail grid with controls for filtering, sorting, and grouping.
Provide a larger preview of the selected item, together with relevant metadata and available actions. A lightbox or
expanded viewer can allow users to inspect media without losing their position in the collection.

**Usage:** Use this pattern in photo management applications, digital asset management systems, media libraries, content
management systems, and platforms for sharing visual content. For example, a photo library can organize images by date,
display thumbnail previews, and allow users to open an image in a larger viewer while navigating between neighboring
items.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Media Browser</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 850px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .gallery {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(130px, 1fr));
            gap: 12px;
        }

        .gallery img {
            width: 100%;
            height: 110px;
            object-fit: cover;
            cursor: pointer;
            border-radius: 6px;
        }

        #viewer {
            margin-top: 20px;
            padding: 15px;
            border: 1px solid #ddd;
        }

        #preview {
            max-width: 100%;
            max-height: 350px;
            display: none;
        }
    </style>
</head>
<body>
<h1>Media Library</h1>

<div class="gallery">
    <img src="https://picsum.photos/id/10/500/350" alt="Forest">
    <img src="https://picsum.photos/id/20/500/350" alt="Books">
    <img src="https://picsum.photos/id/30/500/350" alt="Mountain">
    <img src="https://picsum.photos/id/40/500/350" alt="Beach">
</div>

<section id="viewer">
    <h2 id="title">Select an image</h2>
    <img id="preview" alt="">
</section>

<script>
    $(".gallery img").on("click", function () {
        $("#preview")
                .attr("src", $(this).attr("src"))
                .attr("alt", $(this).attr("alt"))
                .show();

        $("#title").text($(this).attr("alt"));
    });
</script>
</body>
</html>
```

## 8. Settings Editor

**Recommended pattern · Rank 8/16**

**Rationale or Context:** A Settings Editor provides a dedicated interface for viewing and modifying application
preferences and configuration options. It organizes settings into meaningful groups so users can understand what can be
changed and how each choice affects the application.

**Problem:** When configuration options are scattered throughout an application or presented without clear organization,
users have difficulty finding and managing them. A large collection of unrelated settings can also make the interface
overwhelming and increase the likelihood of unintended changes.

**Solution:** Group related settings into clearly labeled sections and provide appropriate controls for each type of
value, such as checkboxes, switches, dropdowns, and text fields. Use descriptive labels and explanations, distinguish
between immediate and saved changes, and provide clear feedback when settings are updated. Where necessary, include
reset or restore-default options.

**Usage:** Use this pattern in applications that expose user preferences or administrative configuration. Examples
include notification settings, privacy preferences, language selection, display options, and system configuration. A
user profile settings page can group account information, notifications, appearance, and security into separate
sections.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Settings Editor</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 0 20px;
        }

        section {
            padding: 15px;
            border: 1px solid #ddd;
            margin-bottom: 15px;
            border-radius: 8px;
        }

        label {
            display: block;
            margin: 12px 0;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
        }

        #status {
            margin-top: 15px;
        }
    </style>
</head>
<body>
<h1>Application Settings</h1>

<form id="settings">
    <section>
        <h2>Notifications</h2>
        <label><input type="checkbox" name="emailNotifications" checked> Email notifications</label>
        <label><input type="checkbox" name="pushNotifications"> Push notifications</label>
    </section>

    <section>
        <h2>Appearance</h2>
        <label>
            Theme:
            <select name="theme">
                <option value="light">Light</option>
                <option value="dark">Dark</option>
            </select>
        </label>
    </section>

    <button type="submit">Save Settings</button>
    <button type="reset">Reset Form</button>
</form>

<p id="status" aria-live="polite"></p>

<script>
    $("#settings").on("submit", function (event) {
        event.preventDefault();

        const settings = {
            emailNotifications: this.emailNotifications.checked,
            pushNotifications: this.pushNotifications.checked,
            theme: this.theme.value
        };

        // Demonstration only: production settings require persistent storage.
        $("#status").text("Settings saved: " + JSON.stringify(settings));
    });

    $("#settings").on("reset", function () {
        $("#status").text("Settings restored to their initial values.");
    });
</script>
</body>
</html>
```

## 9. Tagging

**Recommended pattern · Rank 9/16**

**Rationale or Context:** Tagging allows content to be associated with descriptive keywords that represent its topics,
characteristics, or relationships. Unlike hierarchical categories, tags can connect an item to multiple subjects without
requiring it to belong to only one predefined location.

**Problem:** A rigid category hierarchy may not adequately represent content that belongs to several topics or has
multiple relevant characteristics. Users may also have difficulty finding information when they do not know which
category contains it.

**Solution:** Allow users or administrators to associate one or more descriptive tags with content. Display tags
consistently and make them selectable so users can discover related items. Support searching and filtering by tags, and
establish conventions for naming and managing tags to prevent unnecessary duplication and inconsistent terminology.

**Usage:** Use tagging in blogs, document repositories, photo libraries, knowledge bases, and content management
systems. For example, an article about web security might have the tags `Security`, `Web Development`, and
`Authentication`, allowing it to appear in multiple relevant searches and collections.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tagging</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .tag {
            display: inline-block;
            padding: 6px 10px;
            margin: 4px;
            background: #eee;
            border-radius: 15px;
            cursor: pointer;
        }

        .tag.active {
            background: #333;
            color: white;
        }

        .item {
            padding: 15px;
            border: 1px solid #ddd;
            margin: 10px 0;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<h1>Articles</h1>
<div id="tags"></div>
<div id="articles"></div>

<script>
    const articles = [
        {title: "Web Security Basics", tags: ["Security", "Web Development"]},
        {title: "Building REST APIs", tags: ["Web Development", "Backend"]},
        {title: "Authentication Methods", tags: ["Security", "Backend"]}
    ];

    let selectedTag = null;

    function render() {
        $("#articles").empty();

        articles
                .filter(article => !selectedTag || article.tags.includes(selectedTag))
                .forEach(article => {
                    const item = $("<article>", {class: "item"});
                    $("<h3>").text(article.title).appendTo(item);
                    $("<p>").text(article.tags.join(", ")).appendTo(item);
                    $("#articles").append(item);
                });

        $(".tag").removeClass("active");
        $("[data-tag]").filter(function () {
            return $(this).data("tag") === selectedTag;
        }).addClass("active");
    }

    const tags = [...new Set(articles.flatMap(article => article.tags))];

    tags.forEach(tag => {
        $("<button>", {class: "tag", text: tag})
                .attr("data-tag", tag)
                .appendTo("#tags");
    });

    $("#tags").on("click", "[data-tag]", function () {
        selectedTag = selectedTag === $(this).data("tag") ? null : $(this).data("tag");
        render();
    });

    render();
</script>
</body>
</html>
```

## 10. FAQ

**Recommended pattern · Rank 10/16**

**Rationale or Context:** Frequently Asked Questions (FAQ) organizes answers to common user questions into an accessible
collection. It provides direct access to recurring information without requiring users to contact support or navigate
through extensive documentation.

**Problem:** Users repeatedly encounter similar questions about a product, service, or process. When answers are
difficult to find, they may contact support unnecessarily, abandon tasks, or misunderstand how the system works.

**Solution:** Collect common questions and provide concise, clearly written answers organized into relevant topics.
Present questions as selectable items, allowing users to reveal answers when needed. For larger collections, provide
search or category filters so users can locate relevant information quickly.

**Usage:** Use this pattern on product websites, support portals, service pages, educational platforms, and
administrative applications. An online service can organize questions into categories such as Account Management,
Payments, Security, and Troubleshooting. Questions should reflect actual user concerns rather than internal product
terminology.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FAQ</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .question {
            width: 100%;
            text-align: left;
            padding: 15px;
            margin-top: 8px;
            cursor: pointer;
        }

        .answer {
            display: none;
            padding: 15px;
            background: #f5f5f5;
        }
    </style>
</head>
<body>
<h1>Frequently Asked Questions</h1>

<section>
    <button class="question" aria-expanded="false">How do I create an account?</button>
    <div class="answer">Select Register, provide the required information, and follow the verification instructions.
    </div>

    <button class="question" aria-expanded="false">How can I reset my password?</button>
    <div class="answer">Select Forgot Password on the sign-in page and follow the instructions sent to your email.</div>

    <button class="question" aria-expanded="false">Can I change my email address?</button>
    <div class="answer">Yes. Open Account Settings and update your email address.</div>
</section>

<script>
    $(".question").on("click", function () {
        const answer = $(this).next(".answer");
        const expanded = $(this).attr("aria-expanded") === "true";

        $(".answer").not(answer).slideUp();
        $(".question").not(this).attr("aria-expanded", "false");

        answer.slideToggle();
        $(this).attr("aria-expanded", String(!expanded));
    });
</script>
</body>
</html>
```

## 11. Canvas Plus Palette

**Recommended pattern · Rank 11/16**

**Rationale or Context:** Canvas Plus Palette organizes an interactive workspace around a central working area and a
collection of tools or elements that users can apply directly to it. The canvas represents the primary work surface,
while the palette provides access to available objects, tools, and operations.

**Problem:** Complex creative tasks involving diagrams, images, models, or other visual objects can become fragmented
when users must repeatedly navigate menus and dialog boxes. Users need a more direct way to select tools, manipulate
objects, and see the results of their actions within the working area.

**Solution:** Provide a central canvas surrounded by a palette of tools and, where appropriate, a properties panel for
the selected object. Allow users to add, move, select, and manipulate objects directly on the canvas. Support relevant
operations such as dragging, grouping, zooming, and panning while keeping tools clearly separated from the working area.

**Usage:** Use this pattern in graphic editors, diagramming applications, presentation tools, computer-aided design
systems, and visual programming environments. For example, a diagram editor can provide shapes in a palette, a central
canvas for arranging them, and a properties panel for changing the selected shape's appearance. The canvas should remain
the primary focus of the interface.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Canvas Plus Palette</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        .workspace {
            display: grid;
            grid-template-columns: 150px 1fr;
            gap: 15px;
        }

        .palette, .canvas {
            border: 1px solid #ccc;
            padding: 15px;
            min-height: 350px;
        }

        .tool {
            display: block;
            width: 100%;
            padding: 10px;
            margin-bottom: 8px;
            cursor: pointer;
        }

        .canvas {
            position: relative;
            background: #fafafa;
            overflow: hidden;
        }

        .shape {
            position: absolute;
            padding: 15px;
            background: #dce9f8;
            border: 1px solid #4775a8;
            cursor: move;
            user-select: none;
        }

        .shape.selected {
            outline: 2px solid #333;
        }
    </style>
</head>
<body>
<h1>Diagram Editor</h1>

<div class="workspace">
    <aside class="palette">
        <h2>Palette</h2>
        <button class="tool" data-shape="Rectangle">Rectangle</button>
        <button class="tool" data-shape="Circle">Circle</button>
    </aside>

    <main>
        <h2>Canvas</h2>
        <div class="canvas" id="canvas"></div>
    </main>
</div>

<script>
    let selected = null;

    $(".tool").on("click", function () {
        const shape = $("<div>", {
            class: "shape",
            text: $(this).data("shape")
        });

        shape.css({
            left: 20 + $("#canvas .shape").length * 15 + "px",
            top: 20 + $("#canvas .shape").length * 15 + "px"
        });

        $("#canvas").append(shape);
    });

    $("#canvas").on("click", ".shape", function (event) {
        event.stopPropagation();

        $(".shape").removeClass("selected");
        selected = $(this).addClass("selected");
    });

    $("#canvas").on("click", function () {
        $(".shape").removeClass("selected");
        selected = null;
    });

    $("#canvas").on("mousedown", ".shape", function (event) {
        const shape = $(this);
        const startX = event.pageX;
        const startY = event.pageY;
        const initialLeft = parseInt(shape.css("left"), 10);
        const initialTop = parseInt(shape.css("top"), 10);

        shape.addClass("selected");

        $(document).on("mousemove.canvas", function (moveEvent) {
            shape.css({
                left: initialLeft + moveEvent.pageX - startX,
                top: initialTop + moveEvent.pageY - startY
            });
        });

        $(document).one("mouseup", function () {
            $(document).off(".canvas");
        });

        event.preventDefault();
    });
</script>
</body>
</html>
```

## 12. Help Systems

**Additional pattern · Rank 12/16**

**Rationale or Context:** Help Systems organize assistance into multiple levels so users can access the amount and type
of guidance appropriate to their experience and current needs. Different forms of help can coexist, ranging from short
explanations embedded in the interface to detailed documentation and interactive tutorials.

**Problem:** Beginners often need detailed explanations and step-by-step guidance, while experienced users prefer quick
reminders and direct access to specific information. A single help mechanism may be too limited for beginners or too
intrusive for experienced users.

**Solution:** Provide multiple levels of assistance, such as tooltips and short hints, contextual help related to the
current screen, extended documentation and frequently asked questions, and interactive walkthroughs. Maintain consistent
terminology and make assistance available when and where users need it.

**Usage:** Use this pattern in complex applications such as content management systems, analytical platforms, business
software, and creative tools. A software editor can provide brief tooltips for individual controls, contextual
explanations for specific features, and a documentation section for more advanced operations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Help Systems</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 650px;
            margin: 40px auto;
            padding: 0 20px;
        }

        button {
            padding: 10px 15px;
            cursor: pointer;
            margin: 5px;
        }

        .help {
            display: none;
            padding: 15px;
            margin-top: 10px;
            background: #f1f1f1;
        }

        .field {
            margin: 20px 0;
        }
    </style>
</head>
<body>
<h1>Editor</h1>

<div class="field">
    <label for="title">Document title</label>
    <input id="title" title="Enter a descriptive document title.">
    <button id="field-help">Field Help</button>
    <div class="help" id="field-info">
        Choose a short title that clearly describes the document.
    </div>
</div>

<button id="guide">Show Quick Guide</button>
<button id="documentation">Open Documentation</button>

<div class="help" id="guide-info">
    <h2>Quick Guide</h2>
    <p>1. Enter a document title.</p>
    <p>2. Add your content.</p>
    <p>3. Save your document.</p>
</div>

<div class="help" id="documentation-info">
    <h2>Documentation</h2>
    <p>Use the editor to create, modify, and organize documents. Save your work regularly to avoid losing changes.</p>
</div>

<script>
    $("#field-help").on("click", function () {
        $("#field-info").slideToggle();
    });

    $("#guide").on("click", function () {
        $("#guide-info").slideToggle();
    });

    $("#documentation").on("click", function () {
        $("#documentation-info").slideToggle();
    });
</script>
</body>
</html>
```

## 13. Archive

**Additional pattern · Rank 13/16**

**Rationale or Context:** Archive provides access to older, inactive, or historical content without keeping it mixed
with current information. It preserves content that may still be useful for reference, auditing, or historical research
while reducing clutter in active areas of an application.

**Problem:** As content accumulates, active collections become increasingly difficult to navigate. Deleting older
information may remove records that users still need, while keeping everything in the active interface can make current
information harder to identify.

**Solution:** Move inactive or older content into a separate archive while preserving its information and relationships.
Provide browsing, searching, filtering, and sorting capabilities so users can retrieve archived items when necessary.
Clearly distinguish archived content from active content and define whether archived items can be restored or modified.

**Usage:** Use this pattern in email applications, document management systems, project management tools, news websites,
and administrative platforms. For example, a project management application can archive completed projects while
allowing users to search historical records or restore a project when additional work is required. Production archiving
requires persistent storage and appropriate retention policies.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Archive</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .item {
            padding: 12px;
            border: 1px solid #ddd;
            margin: 8px 0;
            display: flex;
            justify-content: space-between;
        }

        button {
            padding: 7px 12px;
            cursor: pointer;
        }

        section {
            margin-top: 25px;
        }
    </style>
</head>
<body>
<h1>Project Records</h1>

<section>
    <h2>Active Projects</h2>
    <div id="active">
        <div class="item">
            <span>Website Redesign</span>
            <button class="archive">Archive</button>
        </div>
        <div class="item">
            <span>Mobile Application</span>
            <button class="archive">Archive</button>
        </div>
    </div>
</section>

<section>
    <h2>Archived Projects</h2>
    <div id="archived"></div>
</section>

<script>
    $("#active").on("click", ".archive", function () {
        const item = $(this).closest(".item");
        $(this).removeClass("archive").addClass("restore").text("Restore");
        $("#archived").append(item);
    });

    $("#archived").on("click", ".restore", function () {
        const item = $(this).closest(".item");
        $(this).removeClass("restore").addClass("archive").text("Archive");
        $("#active").append(item);
    });
</script>
</body>
</html>
```

## 14. Mobile Direct Access

**Additional pattern · Rank 14/16**

**Rationale or Context:** Mobile Direct Access minimizes the number of interactions required to reach an application's
primary function. It is particularly relevant to mobile interfaces, where users often interact with limited screen
space, short sessions, and one hand while moving between locations.

**Problem:** Requiring users to navigate through multiple menus and screens before reaching the main function introduces
unnecessary effort. At the same time, secondary features must remain available without competing with the primary task.

**Solution:** Open the application directly into its main function or most relevant screen. Where appropriate, use
available contextual information, such as location, time, or previous selections, to reduce manual input. Keep secondary
functions accessible through less prominent navigation elements without obstructing the primary interaction. Provide
alternative input when contextual permissions are unavailable.

**Usage:** Use this pattern in mobile applications centered around one dominant task, such as public transportation,
weather, QR payments, scanning, and navigation. A public transportation application can immediately display nearby stops
and upcoming departures while allowing users to select a stop manually if location access is unavailable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mobile Direct Access</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 500px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .main {
            padding: 25px;
            border: 1px solid #ddd;
            border-radius: 10px;
        }

        button, select {
            padding: 12px;
            margin: 5px 0;
            width: 100%;
        }

        #details {
            margin-top: 15px;
        }
    </style>
</head>
<body>
<main class="main">
    <h1>Nearby Bus Stops</h1>
    <p id="location-status">Finding nearby stops...</p>

    <button id="locate">Use My Location</button>

    <h2>Choose a Stop Manually</h2>
    <select id="stop">
        <option value="">Select a stop</option>
        <option value="Central Station">Central Station</option>
        <option value="University">University</option>
        <option value="City Center">City Center</option>
    </select>

    <div id="details" aria-live="polite"></div>
</main>

<script>
    const departures = {
        "Central Station": "Next bus: 5 minutes",
        "University": "Next bus: 8 minutes",
        "City Center": "Next bus: 3 minutes"
    };

    function showDepartures(stop) {
        $("#details").text(departures[stop] || "");
    }

    $("#locate").on("click", function () {
        if (!navigator.geolocation) {
            $("#location-status").text("Location is unavailable. Select a stop manually.");
            return;
        }

        $("#location-status").text("Requesting location permission...");

        navigator.geolocation.getCurrentPosition(
                () => {
                    $("#location-status").text("Nearby stops are available.");
                    $("#stop").val("Central Station").trigger("change");
                },
                () => {
                    $("#location-status").text("Location access unavailable. Select a stop manually.");
                }
        );
    });

    $("#stop").on("change", function () {
        showDepartures($(this).val());
    });

    // The main task is immediately accessible without requiring location access.
    $("#location-status").text("Select a nearby stop or use your location.");
</script>
</body>
</html>
```

## 15. Many Workspaces

**Additional pattern · Rank 15/16**

**Rationale or Context:** Many Workspaces allows users to organize information and activities into multiple independent
working environments. Each workspace can represent a different project, team, client, context, or responsibility,
helping users separate unrelated content and maintain a clear working structure.

**Problem:** Applications used for multiple projects or contexts can become cluttered when all information, tools, and
activities are displayed together. Users may struggle to distinguish between unrelated tasks, accidentally modify
content belonging to another context, or lose track of which project they are currently working on.

**Solution:** Provide separate workspaces with clearly identifiable names and accessible switching controls. Each
workspace should maintain its own relevant content, configuration, and context while following consistent interaction
patterns. Make the active workspace visually clear and allow users to create, rename, and switch between workspaces
according to their permissions.

**Usage:** Use this pattern in project management applications, collaboration platforms, development environments,
design tools, and systems used by multiple teams or clients. For example, a project management application can provide
separate workspaces for different projects, each containing its own tasks, members, documents, and activity history. A
production implementation must maintain workspace boundaries and enforce access permissions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Many Workspaces</title>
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
            margin: 5px;
        }

        .workspace {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
            margin-top: 20px;
        }

        .active {
            background: #333;
            color: white;
        }
    </style>
</head>
<body>
<h1>Workspaces</h1>

<div id="workspace-list">
    <button data-workspace="Development">Development</button>
    <button data-workspace="Design">Design</button>
    <button data-workspace="Research">Research</button>
</div>

<section class="workspace">
    <h2 id="workspace-name">Development</h2>
    <p id="workspace-content">Development tasks and technical documentation.</p>
</section>

<script>
    const workspaces = {
        Development: "Development tasks and technical documentation.",
        Design: "Design files, prototypes, and visual assets.",
        Research: "Research notes, references, and findings."
    };

    function switchWorkspace(name) {
        $("#workspace-name").text(name);
        $("#workspace-content").text(workspaces[name]);

        $("[data-workspace]").removeClass("active");
        $(`[data-workspace="${name}"]`).addClass("active");
    }

    $("#workspace-list").on("click", "[data-workspace]", function () {
        switchWorkspace($(this).data("workspace"));
    });

    switchWorkspace("Development");
</script>
</body>
</html>
```

## 16. Tag Cloud

**Historical pattern · Rank 16/16**

**Rationale or Context:** A Tag Cloud presents a collection of tags as a visual arrangement in which the size or
prominence of each tag represents its relative frequency, popularity, or importance. It provides an overview of the
topics associated with a collection of content and allows users to navigate through tags directly.

**Problem:** A conventional list of tags can make it difficult to identify which topics are most common or prominent
within a collection. Users may also have difficulty discovering relevant topics when a large number of tags are
presented without any visual distinction.

**Solution:** Display tags in a visually grouped area and use variations in font size or other visual properties to
communicate their relative importance. Make each tag selectable so users can access the content associated with it.
Ensure that visual prominence does not replace readable labels or make less frequent topics inaccessible.

**Usage:** Historically, this pattern was common in blogs, social bookmarking services, and content portals. It can
still be useful for visualizing topic frequency or providing exploratory navigation, although searchable tag lists and
structured filters are generally more practical for modern interfaces with large collections of tags.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tag Cloud</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .cloud {
            display: flex;
            flex-wrap: wrap;
            align-items: center;
            gap: 15px;
            padding: 25px;
            border: 1px solid #ddd;
        }

        .tag {
            cursor: pointer;
            color: #245b91;
        }

        .tag:hover {
            text-decoration: underline;
        }

        #result {
            margin-top: 20px;
        }
    </style>
</head>
<body>
<h1>Popular Topics</h1>

<div class="cloud">
    <span class="tag" data-tag="Java" style="font-size: 32px;">Java</span>
    <span class="tag" data-tag="Web Development" style="font-size: 25px;">Web Development</span>
    <span class="tag" data-tag="Security" style="font-size: 21px;">Security</span>
    <span class="tag" data-tag="Databases" style="font-size: 18px;">Databases</span>
    <span class="tag" data-tag="Algorithms" style="font-size: 27px;">Algorithms</span>
    <span class="tag" data-tag="Networking" style="font-size: 16px;">Networking</span>
    <span class="tag" data-tag="Design" style="font-size: 14px;">Design</span>
</div>

<p id="result" aria-live="polite">Select a topic to explore related content.</p>

<script>
    $(".tag").on("click", function () {
        $("#result").text("Showing content tagged: " + $(this).data("tag"));
    });
</script>
</body>
</html>
```
