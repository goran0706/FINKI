# Dealing with data

Data can be searched, formatted, overviewed, and browsed in a variety of ways. These patterns help users find relevant
information, understand structured data, explore visual content, and interact with large collections of information.

## 1. Tables

### Table Filter

**Rationale or Context:** Tables are useful for presenting structured information, but they become difficult to navigate
when they contain many records. Filtering allows users to narrow the displayed data according to specific criteria
without having to inspect every row.

**Problem:** Users need to find records matching particular values or conditions within a large table. Manually scanning
every row is inefficient and increases the likelihood of overlooking relevant information.

**Solution:** Provide filtering controls that allow users to enter search terms or select criteria. Update the displayed
rows to show only records matching the selected filters, and provide a way to clear the filters and restore the complete
dataset.

**Usage:** Use table filtering when users need to locate specific records in datasets such as customer directories,
transaction histories, inventory lists, or administrative tables. For complex datasets, provide multiple filters and
clearly indicate when no results match.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Table Filter</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        input {
            padding: 0.5rem;
            margin-bottom: 1rem;
            width: 250px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 0.75rem;
            text-align: left;
        }

        th {
            background: #eee;
        }

        #empty {
            display: none;
            color: #777;
        }
    </style>
</head>
<body>
<h1>Employees</h1>

<input type="search" id="filter" placeholder="Search employees...">

<table>
    <thead>
    <tr>
        <th>Name</th>
        <th>Department</th>
        <th>Position</th>
    </tr>
    </thead>
    <tbody>
    <tr>
        <td>Alice</td>
        <td>Engineering</td>
        <td>Developer</td>
    </tr>
    <tr>
        <td>Bob</td>
        <td>Marketing</td>
        <td>Designer</td>
    </tr>
    <tr>
        <td>Charlie</td>
        <td>Engineering</td>
        <td>Architect</td>
    </tr>
    <tr>
        <td>Diana</td>
        <td>Finance</td>
        <td>Accountant</td>
    </tr>
    <tr>
        <td>Edward</td>
        <td>Marketing</td>
        <td>Manager</td>
    </tr>
    </tbody>
</table>

<p id="empty">No matching records found.</p>

<script>
    $(function () {
        $("#filter").on("input", function () {
            const query = $(this).val().toLowerCase();
            let visibleRows = 0;

            $("tbody tr").each(function () {
                const matches = $(this).text().toLowerCase().includes(query);

                $(this).toggle(matches);

                if (matches) {
                    visibleRows++;
                }
            });

            $("#empty").toggle(visibleRows === 0);
        });
    });
</script>
</body>
</html>
```

### Alternating Row Colors

**Rationale or Context:** Tables containing many rows can be difficult to read because users may lose track of which
values belong to the same record when moving horizontally across the table. Alternating row colors create a visual
distinction between adjacent rows.

**Problem:** When consecutive table rows have identical backgrounds, users can accidentally associate values from
different rows, particularly in wide tables with multiple columns.

**Solution:** Apply alternating background colors to consecutive rows, commonly using a subtle difference between odd
and even rows. This creates visual separation while preserving the table's structure and readability.

**Usage:** Use alternating row colors in data-heavy tables, reports, financial records, and administrative interfaces.
Keep the contrast subtle so that the background colors improve readability without competing with the actual data.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Alternating Row Colors</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        table {
            border-collapse: collapse;
            width: 100%;
        }

        th, td {
            padding: 0.75rem;
            text-align: left;
        }

        th {
            background: #333;
            color: white;
        }

        tbody tr:nth-child(odd) {
            background: #f2f2f2;
        }

        tbody tr:nth-child(even) {
            background: white;
        }
    </style>
</head>
<body>
<h1>Sales Report</h1>

<table>
    <thead>
    <tr>
        <th>Employee</th>
        <th>Region</th>
        <th>Sales</th>
    </tr>
    </thead>
    <tbody>
    <tr>
        <td>Alice</td>
        <td>North</td>
        <td>$12,500</td>
    </tr>
    <tr>
        <td>Bob</td>
        <td>South</td>
        <td>$9,800</td>
    </tr>
    <tr>
        <td>Charlie</td>
        <td>East</td>
        <td>$15,200</td>
    </tr>
    <tr>
        <td>Diana</td>
        <td>West</td>
        <td>$11,400</td>
    </tr>
    <tr>
        <td>Edward</td>
        <td>North</td>
        <td>$13,700</td>
    </tr>
    </tbody>
</table>
</body>
</html>
```

### Sort By Column

**Rationale or Context:** Users often need to examine records in a particular order, such as sorting employees
alphabetically or arranging transactions by date or amount. Column sorting allows users to change the presentation order
without modifying the underlying data.

**Problem:** Tables are commonly displayed in a default order that does not correspond to the user's current task.
Manually locating the highest, lowest, newest, or alphabetically first values becomes inefficient as the number of
records increases.

**Solution:** Make sortable column headings interactive. When a user selects a heading, sort the rows according to that
column's values. Selecting the same heading again reverses the sorting direction. Provide a visual indicator showing the
active column and sorting direction.

**Usage:** Use column sorting in tables containing comparable values, such as names, dates, quantities, prices, and
statuses. Ensure that numeric and date values are sorted according to their actual data types rather than their
displayed text representations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sort By Column</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        table {
            border-collapse: collapse;
            width: 100%;
        }

        th, td {
            padding: 0.75rem;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #eee;
            cursor: pointer;
        }

        th:hover {
            background: #ddd;
        }
    </style>
</head>
<body>
<h1>Products</h1>

<table>
    <thead>
    <tr>
        <th data-type="text">Product</th>
        <th data-type="text">Category</th>
        <th data-type="number">Price</th>
    </tr>
    </thead>
    <tbody>
    <tr>
        <td>Keyboard</td>
        <td>Accessories</td>
        <td>75</td>
    </tr>
    <tr>
        <td>Monitor</td>
        <td>Displays</td>
        <td>250</td>
    </tr>
    <tr>
        <td>Mouse</td>
        <td>Accessories</td>
        <td>35</td>
    </tr>
    <tr>
        <td>Laptop</td>
        <td>Computers</td>
        <td>1200</td>
    </tr>
    </tbody>
</table>

<script>
    $(function () {
        $("th").on("click", function () {
            const column = $(this).index();
            const type = $(this).data("type");
            const ascending = !$(this).data("ascending");

            const rows = $("tbody tr").get();

            rows.sort(function (a, b) {
                let first = $(a).children().eq(column).text().trim();
                let second = $(b).children().eq(column).text().trim();

                if (type === "number") {
                    first = Number(first);
                    second = Number(second);
                } else {
                    first = first.toLowerCase();
                    second = second.toLowerCase();
                }

                if (first < second) return ascending ? -1 : 1;
                if (first > second) return ascending ? 1 : -1;
                return 0;
            });

            $("tbody").append(rows);

            $("th").removeData("ascending").text(function () {
                return $(this).text().replace(/[ ▲▼]$/, "");
            });

            $(this)
                    .data("ascending", ascending)
                    .text($(this).text() + (ascending ? " ▲" : " ▼"));
        });
    });
</script>
</body>
</html>
```

## 2. Formatting data

### Frequently Asked Questions (FAQ)

**Rationale or Context:** Users frequently need answers to common questions before they can complete a task or
understand a service. Organizing these answers into a dedicated section makes information easier to discover and reduces
the need to contact support.

**Problem:** Important information may be distributed across multiple pages or buried within lengthy documentation.
Users have difficulty locating answers, while support teams repeatedly receive questions that could have been resolved
through accessible documentation.

**Solution:** Present common questions together with their corresponding answers. Group related questions into logical
categories and use expandable sections when the list is long, allowing users to reveal answers without overwhelming the
page.

**Usage:** Use FAQ sections for product documentation, customer support, onboarding, pricing explanations, and service
information. Write questions from the user's perspective, keep answers focused, and provide links to more detailed
documentation when necessary.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Frequently Asked Questions</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
            max-width: 700px;
        }

        .question {
            display: block;
            width: 100%;
            padding: 1rem;
            border: 1px solid #ddd;
            background: #f5f5f5;
            text-align: left;
            cursor: pointer;
            font-size: 1rem;
        }

        .answer {
            display: none;
            padding: 1rem;
            border: 1px solid #ddd;
        }
    </style>
</head>
<body>
<h1>Frequently Asked Questions</h1>

<section>
    <button class="question" aria-expanded="false">
        What is this service?
    </button>
    <div class="answer">
        This service helps users manage their daily activities.
    </div>

    <button class="question" aria-expanded="false">
        How do I create an account?
    </button>
    <div class="answer">
        Select the registration option and complete the required information.
    </div>

    <button class="question" aria-expanded="false">
        How can I contact support?
    </button>
    <div class="answer">
        Contact the support team through the help section.
    </div>
</section>

<script>
    $(function () {
        $(".question").on("click", function () {
            const answer = $(this).next(".answer");
            const expanded = $(this).attr("aria-expanded") === "true";

            $(this).attr("aria-expanded", !expanded);
            answer.stop(true, true).slideToggle(200);
        });
    });
</script>
</body>
</html>
```

### Dashboard

**Rationale or Context:** Users responsible for monitoring a system or organization need a consolidated overview of
important information. A dashboard brings relevant data together so users can understand the current situation without
navigating through multiple pages.

**Problem:** Information is often distributed across separate reports, tables, and application sections. Users must
repeatedly navigate between these sources to identify important metrics, recognize changes, and monitor performance.

**Solution:** Present the most relevant information in a single overview using visual components such as metric cards,
charts, tables, and status indicators. Organize the information according to user priorities and make important changes
or exceptions easy to recognize.

**Usage:** Use dashboards for operational monitoring, business analytics, project management, financial reporting, and
administrative systems. Display metrics that support actual decisions, distinguish current values from historical
trends, and avoid presenting excessive information without a clear purpose.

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
            padding: 2rem;
            background: #f5f5f5;
        }

        .dashboard {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 1rem;
        }

        .card {
            background: white;
            padding: 1.5rem;
            border-radius: 8px;
        }

        .value {
            font-size: 2rem;
            font-weight: bold;
            margin: 0.5rem 0;
        }

        .positive {
            color: green;
        }

        .negative {
            color: #c0392b;
        }
    </style>
</head>
<body>
<h1>Business Dashboard</h1>

<main class="dashboard">
    <section class="card">
        <h2>Revenue</h2>
        <p class="value">$48,500</p>
        <p class="positive">+12% from last month</p>
    </section>

    <section class="card">
        <h2>Customers</h2>
        <p class="value">1,240</p>
        <p class="positive">+8% from last month</p>
    </section>

    <section class="card">
        <h2>Orders</h2>
        <p class="value">385</p>
        <p class="negative">-3% from last month</p>
    </section>

    <section class="card">
        <h2>Pending Tasks</h2>
        <p class="value">24</p>
        <p>Awaiting completion</p>
    </section>
</main>

<script>
    $(function () {
        $(".card").on("click", function () {
            $(this).css("outline", "2px solid #555");

            $(".card").not(this).css("outline", "none");
        });
    });
</script>
</body>
</html>
```

### Copy Box

**Rationale or Context:** Users sometimes need to reuse information displayed in an interface, such as configuration
values, access tokens, commands, reference numbers, or generated text. A copy box makes this information easy to select
and copy without requiring manual text selection.

**Problem:** Copying values manually can be inconvenient and error-prone, particularly when the content is long or
contains special characters. Users may accidentally omit characters or copy additional surrounding text.

**Solution:** Display the relevant content in a clearly separated box with a dedicated copy action. When the user
activates the action, copy the intended value to the clipboard and provide confirmation that the operation succeeded.

**Usage:** Use copy boxes for API keys, code snippets, configuration values, invitation links, reference identifiers,
and other reusable content. Clearly identify what will be copied, avoid exposing sensitive values unnecessarily, and
provide a fallback when clipboard access is unavailable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Copy Box</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .copy-box {
            display: flex;
            align-items: center;
            gap: 1rem;
            max-width: 500px;
            padding: 1rem;
            background: #f2f2f2;
            border-radius: 6px;
        }

        code {
            flex: 1;
            overflow-wrap: anywhere;
        }

        button {
            padding: 0.5rem 1rem;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>API Configuration</h1>

<div class="copy-box">
    <code id="value">API_KEY_123456789</code>
    <button id="copy">Copy</button>
</div>

<p id="status" role="status" aria-live="polite"></p>

<script>
    $(function () {
        $("#copy").on("click", async function () {
            const value = $("#value").text();

            try {
                await navigator.clipboard.writeText(value);
                $("#status").text("Copied to clipboard.");
            } catch {
                const temporary = $("<textarea>")
                        .val(value)
                        .appendTo("body");

                temporary[0].select();

                const copied = document.execCommand("copy");
                temporary.remove();

                $("#status").text(
                        copied ? "Copied to clipboard." : "Unable to copy. Select the text manually."
                );
            }
        });
    });
</script>
</body>
</html>
```

## 3. Images

### Gallery

**Rationale or Context:** Collections of images are easier to explore when they are presented together in a consistent
visual layout. A gallery allows users to browse multiple images while preserving space and maintaining a clear overview
of the collection.

**Problem:** Displaying images individually requires excessive scrolling or navigation. Large collections become
difficult to browse when images are presented without consistent sizing, spacing, or organization.

**Solution:** Arrange images in a structured grid or other visual layout. Use thumbnails to provide an overview and
allow users to select an image for a larger presentation when necessary.

**Usage:** Use image galleries for portfolios, product collections, photographs, media libraries, and visual archives.
Maintain consistent thumbnail proportions, provide meaningful alternative text, and consider lazy loading when
displaying large collections.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gallery</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .gallery {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
            gap: 1rem;
        }

        .gallery img {
            width: 100%;
            height: 150px;
            object-fit: cover;
            cursor: pointer;
        }

        #viewer {
            display: none;
            position: fixed;
            inset: 0;
            background: rgba(0, 0, 0, 0.9);
            align-items: center;
            justify-content: center;
        }

        #viewer img {
            max-width: 90%;
            max-height: 85%;
        }

        #close {
            position: absolute;
            top: 1rem;
            right: 1rem;
        }
    </style>
</head>
<body>
<h1>Photo Gallery</h1>

<div class="gallery">
    <img src="https://picsum.photos/id/1015/600/400" alt="Mountain landscape">
    <img src="https://picsum.photos/id/1016/600/400" alt="Forest landscape">
    <img src="https://picsum.photos/id/1018/600/400" alt="Mountain river">
    <img src="https://picsum.photos/id/1020/600/400" alt="Wildlife">
</div>

<div id="viewer" role="dialog" aria-modal="true" aria-label="Image viewer">
    <button id="close" aria-label="Close image">Close</button>
    <img src="" alt="">
</div>

<script>
    $(function () {
        $(".gallery img").on("click", function () {
            $("#viewer img")
                    .attr("src", $(this).attr("src"))
                    .attr("alt", $(this).attr("alt"));

            $("#viewer").css("display", "flex");
        });

        $("#close, #viewer").on("click", function (event) {
            if (event.target === this) {
                $("#viewer").hide();
            }
        });

        $(document).on("keydown", function (event) {
            if (event.key === "Escape") {
                $("#viewer").hide();
            }
        });
    });
</script>
</body>
</html>
```

### Slideshow

**Rationale or Context:** When a collection of images needs to be presented within a limited space, a slideshow allows
users to view images sequentially rather than displaying the entire collection simultaneously.

**Problem:** Displaying every image at once can consume significant screen space and distract users from the surrounding
content. Users need a way to explore the collection without navigating away from the current page.

**Solution:** Display one image at a time and provide controls for moving to the previous or next image. Optionally
include automatic progression, indicators showing the current position, and controls for pausing or resuming playback.

**Usage:** Use slideshows for product imagery, featured content, presentations, and visual storytelling. Keep controls
visible, indicate the current slide, and avoid automatic transitions that interfere with reading or user interaction.
Automatically advancing slides should be pausable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Slideshow</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
            text-align: center;
        }

        .slideshow {
            max-width: 600px;
            margin: auto;
        }

        .slideshow img {
            width: 100%;
            height: 350px;
            object-fit: cover;
        }

        button {
            padding: 0.6rem 1rem;
            margin: 0.5rem;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Featured Images</h1>

<div class="slideshow">
    <img id="slide" src="https://picsum.photos/id/1015/600/400" alt="Mountain landscape">

    <div>
        <button id="previous">Previous</button>
        <span id="counter" aria-live="polite">1 / 3</span>
        <button id="next">Next</button>
    </div>

    <button id="play">Start slideshow</button>
</div>

<script>
    $(function () {
        const slides = [
            {src: "https://picsum.photos/id/1015/600/400", alt: "Mountain landscape"},
            {src: "https://picsum.photos/id/1016/600/400", alt: "Forest landscape"},
            {src: "https://picsum.photos/id/1018/600/400", alt: "Mountain river"}
        ];

        let current = 0;
        let timer = null;

        function showSlide(index) {
            current = (index + slides.length) % slides.length;

            $("#slide")
                    .attr("src", slides[current].src)
                    .attr("alt", slides[current].alt);

            $("#counter").text(`${current + 1} / ${slides.length}`);
        }

        $("#previous").on("click", function () {
            showSlide(current - 1);
        });

        $("#next").on("click", function () {
            showSlide(current + 1);
        });

        $("#play").on("click", function () {
            if (timer) {
                clearInterval(timer);
                timer = null;
                $(this).text("Start slideshow");
            } else {
                timer = setInterval(function () {
                    showSlide(current + 1);
                }, 3000);

                $(this).text("Pause slideshow");
            }
        });
    });
</script>
</body>
</html>
```

### Image Zoom

**Rationale or Context:** Some images contain details that are difficult to inspect at their default display size. Image
zoom allows users to examine a larger or more detailed version without leaving the current page.

**Problem:** Users cannot adequately inspect small details when images are displayed at a fixed size. This is
particularly problematic for product photographs, maps, diagrams, and other images where visual details influence
decisions.

**Solution:** Provide an interaction that enlarges the image or displays a magnified portion of it. Depending on the
context, this can be implemented through a larger overlay, a zoomed image, or a magnifying lens that follows the
pointer.

**Usage:** Use image zoom for product photography, technical illustrations, maps, and detailed visual content. Ensure
that the enlarged image retains sufficient resolution and that users can easily return to the normal view.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Image Zoom</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .zoom-container {
            width: 500px;
            max-width: 100%;
            overflow: hidden;
            cursor: zoom-in;
        }

        .zoom-container img {
            width: 100%;
            display: block;
            transition: transform 0.2s ease;
            transform-origin: center center;
        }

        .zoom-container.zoomed {
            cursor: zoom-out;
        }

        .zoom-container.zoomed img {
            transform: scale(2);
        }
    </style>
</head>
<body>
<h1>Image Zoom</h1>

<p>Select the image to zoom in. Select it again to restore its size.</p>

<div class="zoom-container">
    <img src="https://picsum.photos/id/1015/1000/700" alt="Mountain landscape">
</div>

<script>
    $(function () {
        $(".zoom-container").on("click", function () {
            $(this).toggleClass("zoomed");
        });

        $(".zoom-container").on("mousemove", function (event) {
            if (!$(this).hasClass("zoomed")) return;

            const offset = $(this).offset();
            const width = $(this).width();
            const height = $(this).height();

            const x = ((event.pageX - offset.left) / width) * 100;
            const y = ((event.pageY - offset.top) / height) * 100;

            $(this).find("img").css("transform-origin", `${x}% ${y}%`);
        });
    });
</script>
</body>
</html>
```

## 4. Search

### Autocomplete

**Rationale or Context:** Users often need to search for information using names, terms, or other values that may be
difficult to remember or spell precisely. Autocomplete assists users by suggesting possible matches while they enter a
query.

**Problem:** Entering complete search terms requires users to remember exact names and values. Typographical errors,
unfamiliar terminology, and large datasets can make it difficult to find the intended result.

**Solution:** Display suggestions based on the text currently entered into a search field. Update the suggestions as the
user types and allow them to select a matching result instead of entering the entire value manually.

**Usage:** Use autocomplete for entity selection, location searches, product searches, command interfaces, and other
fields where suggestions can help users identify valid values. For large datasets, suggestions should generally be
retrieved asynchronously from a server, with appropriate handling for loading states, empty results, and keyboard
navigation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Autocomplete</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .search-container {
            position: relative;
            width: 300px;
        }

        input {
            width: 100%;
            padding: 0.75rem;
            box-sizing: border-box;
        }

        #suggestions {
            display: none;
            position: absolute;
            width: 100%;
            background: white;
            border: 1px solid #ddd;
            list-style: none;
            padding: 0;
            margin: 0;
        }

        #suggestions li {
            padding: 0.75rem;
            cursor: pointer;
        }

        #suggestions li:hover,
        #suggestions li.active {
            background: #eee;
        }
    </style>
</head>
<body>
<h1>Autocomplete</h1>

<div class="search-container">
    <input type="text" id="search" placeholder="Search a city..."
           autocomplete="off" aria-autocomplete="list"
           aria-controls="suggestions">

    <ul id="suggestions" role="listbox"></ul>
</div>

<script>
    $(function () {
        const cities = [
            "London",
            "New York",
            "Paris",
            "Berlin",
            "Tokyo",
            "Rome",
            "Madrid",
            "Toronto"
        ];

        $("#search").on("input", function () {
            const query = $(this).val().toLowerCase();

            $("#suggestions").empty();

            if (!query) {
                $("#suggestions").hide();
                return;
            }

            const matches = cities.filter(city =>
                    city.toLowerCase().includes(query)
            );

            matches.forEach(city => {
                $("<li>")
                        .text(city)
                        .attr("role", "option")
                        .appendTo("#suggestions");
            });

            $("#suggestions").toggle(matches.length > 0);
        });

        $("#suggestions").on("click", "li", function () {
            $("#search").val($(this).text());
            $("#suggestions").hide();
        });

        $(document).on("click", function (event) {
            if (!$(event.target).closest(".search-container").length) {
                $("#suggestions").hide();
            }
        });
    });
</script>
</body>
</html>
```

### Search Filters

**Rationale or Context:** Search results often contain more information than users need, especially when searching large
collections of products, documents, records, or other entities. Filters allow users to narrow the result set according
to relevant attributes.

**Problem:** A search query may return many results that technically match the entered terms but do not satisfy the
user's actual requirements. Users must inspect each result individually or repeatedly refine their search query.

**Solution:** Provide filters that allow users to restrict search results by attributes such as category, price, date,
status, or location. Apply the selected criteria to the result set and make active filters visible so users can
understand and modify their current search.

**Usage:** Use search filters in product catalogs, document repositories, administrative interfaces, job listings, and
other applications with large searchable datasets. Support combining multiple filters, clearly distinguish active and
inactive filters, and provide a convenient way to reset the selection. For large or frequently changing datasets,
filtering should be performed by the backend rather than only against the currently loaded records.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Filters</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .filters {
            display: flex;
            gap: 1rem;
            margin-bottom: 1.5rem;
        }

        select, input, button {
            padding: 0.6rem;
        }

        .product {
            padding: 1rem;
            border: 1px solid #ddd;
            margin-bottom: 0.5rem;
        }

        .product h3 {
            margin: 0 0 0.5rem;
        }
    </style>
</head>
<body>
<h1>Product Search</h1>

<div class="filters">
    <input type="search" id="search" placeholder="Search products...">

    <select id="category">
        <option value="">All categories</option>
        <option value="Electronics">Electronics</option>
        <option value="Accessories">Accessories</option>
    </select>

    <select id="max-price">
        <option value="">Any price</option>
        <option value="50">Up to $50</option>
        <option value="100">Up to $100</option>
        <option value="500">Up to $500</option>
    </select>

    <button id="reset">Reset</button>
</div>

<div id="results">
    <article class="product" data-category="Electronics" data-price="250">
        <h3>Laptop</h3>
        <p>Electronics · $250</p>
    </article>

    <article class="product" data-category="Accessories" data-price="35">
        <h3>Mouse</h3>
        <p>Accessories · $35</p>
    </article>

    <article class="product" data-category="Electronics" data-price="450">
        <h3>Monitor</h3>
        <p>Electronics · $450</p>
    </article>

    <article class="product" data-category="Accessories" data-price="75">
        <h3>Keyboard</h3>
        <p>Accessories · $75</p>
    </article>
</div>

<p id="empty" hidden>No matching products found.</p>

<script>
    $(function () {
        function filterProducts() {
            const query = $("#search").val().toLowerCase();
            const category = $("#category").val();
            const maxPrice = Number($("#max-price").val()) || Infinity;

            let visible = 0;

            $(".product").each(function () {
                const name = $(this).find("h3").text().toLowerCase();
                const itemCategory = $(this).data("category");
                const price = Number($(this).data("price"));

                const matches =
                        name.includes(query) &&
                        (!category || itemCategory === category) &&
                        price <= maxPrice;

                $(this).toggle(matches);

                if (matches) {
                    visible++;
                }
            });

            $("#empty").prop("hidden", visible !== 0);
        }

        $("#search, #category, #max-price").on("input change", filterProducts);

        $("#reset").on("click", function () {
            $("#search").val("");
            $("#category").val("");
            $("#max-price").val("");

            filterProducts();
        });
    });
</script>
</body>
</html>
```
