# Perception and memory

Perception and memory patterns address how people notice, interpret, organize, and remember information when interacting
with digital systems. They use principles of attention, visual perception, cognitive processing, and memory to make
interfaces easier to understand and use. These patterns help designers structure information, guide attention, and
reduce the mental effort required to complete tasks.

## 1. Attention

### Tunnelling

**Rationale or Context:** When people focus on a particular task or objective, their attention can become concentrated
on the information directly related to it. This focused attention, sometimes described as attentional tunnelling, can
make unrelated information less noticeable.

**Problem:** Users may overlook important information, controls, or alternative actions when an interface contains
competing elements that distract from their primary task.

**Solution:** Reduce competing visual stimuli and emphasize the information and controls relevant to the current task.
Keep essential secondary information accessible without allowing it to interfere with the primary interaction.

**Usage:** Use in checkout processes, multi-step forms, focused workspaces, task-oriented interfaces, and situations
where users need to concentrate on a specific activity.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Tunnelling</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .task {
            padding: 24px;
            border: 1px solid #ccc;
        }

        .task input {
            display: block;
            width: 100%;
            box-sizing: border-box;
            padding: 10px;
            margin: 12px 0;
        }

        .task button {
            padding: 10px 16px;
            cursor: pointer;
        }

        .secondary {
            color: #666;
            font-size: 14px;
        }
    </style>
</head>
<body>
<h2>Complete your order</h2>

<div class="task">
    <h3>Delivery information</h3>
    <p>Enter the address where your order should be delivered.</p>

    <label for="address">Delivery address</label>
    <input id="address" placeholder="Street and number">

    <label for="city">City</label>
    <input id="city" placeholder="City">

    <button id="continue">Continue</button>
    <p id="result" aria-live="polite"></p>
</div>

<p class="secondary">
    Need assistance? Delivery information and support are available separately.
</p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#continue").on("click", function () {
        const address = $("#address").val().trim();
        const city = $("#city").val().trim();

        if (!address || !city) {
            $("#result").text("Enter both your address and city.");
            return;
        }

        $("#result").text("Delivery information completed.");
    });
</script>
</body>
</html>
```

### Reduction

**Rationale or Context:** Reducing the amount of information and the number of simultaneous choices can make an
interface easier to understand. People have limited attentional and cognitive resources, so unnecessary visual and
informational complexity can interfere with their ability to identify relevant information.

**Problem:** Interfaces containing too many controls, options, messages, or visual elements can overwhelm users and make
important information difficult to locate.

**Solution:** Remove unnecessary elements, simplify content, and prioritize the information needed for the current
context. Use progressive disclosure when additional details are useful but not immediately necessary.

**Usage:** Use in dashboards, navigation systems, forms, settings pages, data-heavy interfaces, and other experiences
where reducing complexity improves comprehension.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Reduction</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .panel {
            padding: 18px;
            border: 1px solid #ccc;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }

        .details {
            display: none;
            margin-top: 14px;
        }
    </style>
</head>
<body>
<h2>Account overview</h2>

<div class="panel">
    <h3>Current balance</h3>
    <p><strong>$2,450.00</strong></p>
    <button id="toggle">Show additional details</button>

    <div class="details" id="details">
        <p>Available balance: $2,200.00</p>
        <p>Pending transactions: $250.00</p>
        <p>Last updated: Today</p>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#toggle").on("click", function () {
        const expanded = $("#details").is(":visible");

        $("#details").slideToggle();
        $(this).text(
                expanded ? "Show additional details" : "Hide additional details"
        );
    });
</script>
</body>
</html>
```

### Isolation Effect

**Rationale or Context:** An element that visually differs from surrounding elements is more likely to attract attention
and be remembered. This principle is associated with the Von Restorff effect, which describes how distinctive items can
stand out among otherwise similar items.

**Problem:** Important information or actions may be overlooked when they have the same visual appearance and prominence
as less important elements.

**Solution:** Make important elements visually distinctive through contrast, size, spacing, typography, or other
appropriate visual characteristics. Use differentiation selectively so that the intended element stands out without
creating excessive visual competition.

**Usage:** Use for primary actions, important notifications, selected options, featured content, and critical
information that users need to identify quickly.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Isolation Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .actions {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }

        button {
            padding: 12px 18px;
            cursor: pointer;
            border: 1px solid #aaa;
        }

        .primary {
            background: #1759a6;
            color: white;
            border-color: #1759a6;
            font-weight: bold;
        }
    </style>
</head>
<body>
<h2>Document actions</h2>

<div class="actions">
    <button>Preview</button>
    <button>Download</button>
    <button class="primary" id="publish">Publish document</button>
    <button>Close</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#publish").on("click", function () {
        $("#result").text("Document published successfully.");
    });
</script>
</body>
</html>
```

### Picture Superiority Effect

**Rationale or Context:** People often remember visual information more effectively than equivalent information
presented only as text. Images can provide recognizable representations of objects, concepts, and relationships, making
information easier to interpret and recall.

**Problem:** Text-heavy interfaces may make it difficult for users to recognize products, understand unfamiliar
concepts, or remember information presented without visual context.

**Solution:** Support important information with relevant images, illustrations, diagrams, or other visual
representations. Ensure that visuals communicate meaningful information rather than merely decorating the interface, and
provide appropriate text alternatives for accessibility.

**Usage:** Use in product catalogs, educational content, tutorials, dashboards, instructions, and interfaces where
visual recognition helps users understand or remember information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Picture Superiority Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
        }

        .cards {
            display: flex;
            gap: 16px;
            flex-wrap: wrap;
        }

        .card {
            width: 190px;
            border: 1px solid #ccc;
            padding: 12px;
        }

        .card img {
            width: 100%;
            height: 120px;
            object-fit: cover;
        }
    </style>
</head>
<body>
<h2>Identify the planets</h2>

<div class="cards">
    <div class="card">
        <img src="https://images-assets.nasa.gov/image/PIA18033/PIA18033~orig.jpg"
             alt="Jupiter with its visible cloud bands">
        <h3>Jupiter</h3>
        <p>The largest planet in the Solar System.</p>
    </div>

    <div class="card">
        <img src="https://images-assets.nasa.gov/image/PIA01492/PIA01492~orig.jpg"
             alt="Saturn with its prominent ring system">
        <h3>Saturn</h3>
        <p>Known for its prominent ring system.</p>
    </div>
</div>
</body>
</html>
```

### Zeigarnik Effect

**Rationale or Context:** The Zeigarnik effect describes the tendency to remember interrupted or unfinished tasks more
readily than completed tasks. An incomplete activity can remain cognitively active, creating a sense that something
still needs to be resolved.

**Problem:** Users may lose track of unfinished activities when an interface does not clearly communicate their current
state or provide a way to resume where they stopped.

**Solution:** Make incomplete tasks visible and communicate their progress. Preserve relevant user input and provide
clear ways to continue or complete interrupted activities without forcing users to restart.

**Usage:** Use in multi-step forms, onboarding checklists, learning platforms, project management tools, and other
experiences where users may leave tasks unfinished and return later.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Zeigarnik Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        progress {
            width: 100%;
            height: 20px;
        }

        .task {
            padding: 16px;
            border: 1px solid #ccc;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Profile completion</h2>

<div class="task">
    <p id="status">Step 1 of 3: Personal information</p>
    <progress id="progress" value="1" max="3"></progress>

    <div id="stepContent">
        <label for="name">Your name</label>
        <input id="name" placeholder="Enter your name">
    </div>

    <button id="continue">Continue</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const steps = [
        {
            title: "Personal information",
            content: '<label for="name">Your name</label><input id="name" placeholder="Enter your name">'
        },
        {
            title: "Contact information",
            content: '<label for="email">Email address</label><input id="email" type="email" placeholder="Enter your email">'
        },
        {
            title: "Preferences",
            content: '<label for="role">Preferred role</label><select id="role"><option value="">Select a role</option><option>Developer</option><option>Designer</option><option>Manager</option></select>'
        }
    ];

    let current = 0;

    function renderStep() {
        $("#status").text(
                `Step ${current + 1} of ${steps.length}: ${steps[current].title}`
        );

        $("#progress").val(current + 1);
        $("#stepContent").html(steps[current].content);
        $("#continue").text(
                current === steps.length - 1 ? "Complete profile" : "Continue"
        );
    }

    $("#continue").on("click", function () {
        const input = $("#stepContent").find("input, select");

        if (!input.val()?.trim()) {
            input.trigger("focus");
            return;
        }

        if (current < steps.length - 1) {
            current++;
            renderStep();
        } else {
            $("#status").text("Profile completed.");
            $("#stepContent").text("All profile steps have been completed.");
            $("#continue").prop("disabled", true);
        }
    });

    renderStep();
</script>
</body>
</html>
```

## 2. Comprehension

### Chunking

**Rationale or Context:** Chunking is the process of organizing individual pieces of information into meaningful groups.
People can process and remember information more effectively when related elements are presented as structured units
rather than as a long sequence of unrelated details.

**Problem:** Large amounts of unstructured information can increase cognitive load and make it difficult for users to
understand relationships between individual elements.

**Solution:** Group related information into logical sections and present it using meaningful headings, spacing, labels,
and visual boundaries. Break long content into manageable units while preserving the relationships between them.

**Usage:** Use in forms, navigation menus, dashboards, technical documentation, settings pages, and other interfaces
that present multiple related pieces of information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Chunking</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .group {
            padding: 16px;
            margin: 12px 0;
            border: 1px solid #ccc;
        }

        .group h3 {
            margin-top: 0;
        }
    </style>
</head>
<body>
<h2>Account settings</h2>

<section class="group">
    <h3>Personal information</h3>
    <p>Name</p>
    <p>Email address</p>
    <p>Phone number</p>
</section>

<section class="group">
    <h3>Security</h3>
    <p>Password</p>
    <p>Two-factor authentication</p>
    <p>Active sessions</p>
</section>

<section class="group">
    <h3>Notifications</h3>
    <p>Email notifications</p>
    <p>Push notifications</p>
    <p>Notification frequency</p>
</section>
</body>
</html>
```

### Anchoring

**Rationale or Context:** Anchoring describes the tendency to rely heavily on an initial piece of information when
making subsequent judgments. The first value, estimate, or reference point encountered can influence how people evaluate
later information, even when that initial reference is arbitrary or not especially relevant.

**Problem:** Users may evaluate prices, quantities, or alternatives in relation to an initial reference rather than
assessing their actual value independently.

**Solution:** Present relevant reference information that helps users evaluate alternatives accurately. When displaying
comparisons, make the basis of comparison clear and avoid using misleading reference values to manipulate perceived
value.

**Usage:** Use in pricing interfaces, product comparisons, financial information, estimates, and other situations where
users evaluate values relative to a reference point.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Anchoring</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .card {
            padding: 18px;
            border: 1px solid #ccc;
        }

        .price {
            font-size: 24px;
            font-weight: bold;
        }

        .reference {
            color: #666;
            text-decoration: line-through;
        }
    </style>
</head>
<body>
<h2>Product pricing</h2>

<div class="card">
    <h3>Annual subscription</h3>
    <p class="reference">$120 per year</p>
    <p class="price">$90 per year</p>
    <p>Save $30 compared with the regular annual price.</p>
    <p>Both prices refer to the same subscription period.</p>
</div>
</body>
</html>
```

### Serial Positioning Effect

**Rationale or Context:** The serial position effect describes how the position of information in a sequence influences
how well it is remembered. People tend to recall items at the beginning and end of a sequence more readily than items in
the middle. These tendencies are commonly associated with the primacy and recency effects.

**Problem:** Important information placed in the middle of a long sequence may receive less attention or be remembered
less effectively than information presented at the beginning or end.

**Solution:** Place particularly important information at positions where it is more likely to be noticed and
remembered. Organize long sequences carefully and avoid hiding critical instructions or actions among numerous less
important elements.

**Usage:** Use in navigation menus, instructional content, onboarding sequences, option lists, presentations, and other
interfaces where the order of information matters.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Serial Positioning Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        li {
            padding: 10px;
            margin: 5px 0;
            background: #f2f4f7;
        }

        li.important {
            font-weight: bold;
            background: #e5eefb;
        }
    </style>
</head>
<body>
<h2>Account creation steps</h2>

<ol>
    <li class="important">Enter your account information</li>
    <li>Choose your preferences</li>
    <li>Review optional settings</li>
    <li>Explore available features</li>
    <li class="important">Confirm and create your account</li>
</ol>
</body>
</html>
```

### Recognition over Recall

**Rationale or Context:** Recognition is generally easier than recalling information from memory without external cues.
Interfaces that display available choices, previously used information, or recognizable controls reduce the amount of
information users must remember independently.

**Problem:** Users may struggle when they must remember commands, values, navigation paths, or previously encountered
information without being given any visual or contextual assistance.

**Solution:** Make relevant options and information visible when users need them. Use recognizable labels, suggestions,
menus, recent items, and contextual controls instead of requiring users to memorize information or commands.

**Usage:** Use in navigation, search interfaces, command tools, forms, autocomplete fields, and other experiences where
visible options can reduce reliance on memory.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Recognition over Recall</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            display: block;
            width: 100%;
            text-align: left;
            padding: 12px;
            margin: 8px 0;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Choose a recent project</h2>

<p>Select a project from your recent activity instead of entering its name from memory.</p>

<div id="projects">
    <button data-project="WorkSphere Platform">WorkSphere Platform</button>
    <button data-project="Learning Management System">Learning Management System</button>
    <button data-project="Personal Portfolio">Personal Portfolio</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#projects button").on("click", function () {
        $("#result").text("Selected project: " + $(this).data("project"));
    });
</script>
</body>
</html>
```

### Pattern Recognition

**Rationale or Context:** People naturally identify recurring structures, similarities, and relationships in
information. Recognizing familiar patterns allows users to interpret new information more quickly by connecting it to
previously encountered structures.

**Problem:** Interfaces that use inconsistent representations or unfamiliar arrangements can make it difficult for users
to identify relationships and understand how information is organized.

**Solution:** Use consistent visual structures, familiar conventions, and repeated representations for related
information. Maintain recognizable patterns across different parts of the interface so users can transfer their
understanding from one context to another.

**Usage:** Use in dashboards, data visualization, navigation, forms, status indicators, and interfaces where users
repeatedly interpret similar information.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pattern Recognition</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .card {
            padding: 14px;
            margin: 10px 0;
            border: 1px solid #ccc;
        }

        .status {
            font-weight: bold;
        }

        .active {
            color: green;
        }

        .pending {
            color: #a66a00;
        }

        .failed {
            color: #b3261e;
        }
    </style>
</head>
<body>
<h2>Service status</h2>

<div class="card">
    <h3>Authentication service</h3>
    <p class="status active">Operational</p>
</div>

<div class="card">
    <h3>Reporting service</h3>
    <p class="status pending">Maintenance</p>
</div>

<div class="card">
    <h3>Notification service</h3>
    <p class="status failed">Unavailable</p>
</div>

<p>Each service uses the same status-label structure.</p>
</body>
</html>
```

### Sequencing

**Rationale or Context:** The order in which information and actions are presented influences how easily people can
understand and complete a process. Presenting steps in a logical sequence helps users build understanding progressively
and reduces uncertainty about what should happen next.

**Problem:** Users may become confused or make mistakes when tasks are presented in an arbitrary order or when later
steps depend on information that has not yet been introduced.

**Solution:** Organize information and actions according to their logical dependencies. Present prerequisite steps
before dependent steps, communicate the current position in the process, and make the next action clear.

**Usage:** Use in registration, checkout, onboarding, configuration, tutorials, and other workflows involving multiple
dependent steps.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Sequencing</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        progress {
            width: 100%;
            height: 20px;
        }

        .step {
            padding: 18px;
            border: 1px solid #ccc;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Account setup</h2>
<progress id="progress" value="1" max="3"></progress>

<div class="step">
    <p id="stepNumber">Step 1 of 3</p>
    <h3 id="title">Create your account</h3>
    <p id="description">Provide your account details.</p>
    <button id="next">Continue</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const steps = [
        ["Create your account", "Provide your account details."],
        ["Configure your profile", "Choose your profile preferences."],
        ["Review your settings", "Confirm that your information is correct."]
    ];

    let current = 0;

    function render() {
        $("#stepNumber").text(`Step ${current + 1} of ${steps.length}`);
        $("#title").text(steps[current][0]);
        $("#description").text(steps[current][1]);
        $("#progress").val(current + 1);
        $("#next").text(current === steps.length - 1 ? "Finish" : "Continue");
    }

    $("#next").on("click", function () {
        if (current < steps.length - 1) {
            current++;
            render();
        } else {
            $(".step").html("<h3>Account setup completed</h3><p>All steps have been completed.</p>");
        }
    });

    render();
</script>
</body>
</html>
```

### Conceptual Metaphor

**Rationale or Context:** A conceptual metaphor uses a familiar concept or real-world experience to help users
understand an unfamiliar digital system. By connecting abstract functionality to something people already understand, an
interface can make complex interactions easier to interpret.

**Problem:** Users may struggle to understand unfamiliar functionality when an interface presents abstract concepts
without recognizable references or meaningful relationships.

**Solution:** Represent unfamiliar functionality through familiar concepts, objects, or interactions. Use metaphors
consistently and ensure that the visual representation corresponds to the actual behavior of the system rather than
creating misleading expectations.

**Usage:** Use in file management, desktop environments, shopping interfaces, communication tools, and other systems
where familiar real-world concepts can help users understand digital functionality.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Conceptual Metaphor</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
        }

        .file {
            display: inline-block;
            padding: 18px;
            margin: 8px;
            background: #f2f4f7;
            cursor: pointer;
        }

        .trash {
            padding: 18px;
            margin-top: 20px;
            border: 2px dashed #999;
        }
    </style>
</head>
<body>
<h2>Document workspace</h2>
<p>Manage digital documents using the familiar metaphor of files and a trash bin.</p>

<div id="files">
    <div class="file" data-name="Report.pdf">📄 Report.pdf</div>
    <div class="file" data-name="Notes.txt">📄 Notes.txt</div>
    <div class="file" data-name="Presentation.pptx">📄 Presentation.pptx</div>
</div>

<div class="trash" id="trash">
    🗑️ Trash bin — select a document to move it here.
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $(".file").on("click", function () {
        const name = $(this).data("name");

        $(this).remove();
        $("#result").text(`${name} moved to the trash bin.`);
    });
</script>
</body>
</html>
```
