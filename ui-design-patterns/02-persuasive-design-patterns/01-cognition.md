# Cognition

Cognitive patterns use knowledge of psychological tendencies and decision-making processes to influence how people
interpret information, evaluate alternatives, and make decisions. They should be applied transparently, without
misleading users or obstructing informed choices.

## 1. Loss Aversion

### Status-Quo Bias

**Rationale or Context:** People tend to prefer the existing state of affairs because changing it requires effort,
introduces uncertainty, and creates the possibility of losing something familiar. When several alternatives are
available, users may accept the default option rather than evaluate every alternative.

**Problem:** Users may hesitate to make a decision when changing their current arrangement appears complicated or risky,
even when an alternative could provide greater value.

**Solution:** Present a clearly identified default option that preserves the user's current state or provides a
reasonable starting point. Explain the consequences of changing it and make alternative choices accessible without
deliberately obscuring them.

**Usage:** Use when presenting preferences, subscription changes, configuration options, or other decisions where users
may prefer to retain their existing settings.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Status-Quo Bias</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .option {
            padding: 14px;
            border: 1px solid #ccc;
            margin: 10px 0;
        }

        .selected {
            border-color: #287a45;
            background: #eef8f0;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Notification preferences</h2>
<p>Your current preference is selected by default.</p>

<label class="option selected">
    <input type="radio" name="notifications" value="weekly" checked>
    Weekly summary
</label>

<label class="option">
    <input type="radio" name="notifications" value="daily">
    Daily notifications
</label>

<label class="option">
    <input type="radio" name="notifications" value="none">
    No notifications
</label>

<button id="save">Save preferences</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("input[name='notifications']").on("change", function () {
        $(".option").removeClass("selected");
        $(this).closest(".option").addClass("selected");
    });

    $("#save").on("click", function () {
        $("#result").text(
                "Selected preference: " +
                $("input[name='notifications']:checked").val()
        );
    });
</script>
</body>
</html>
```

### Optimism Bias

**Rationale or Context:** People tend to overestimate the likelihood of positive outcomes and underestimate the
likelihood of negative ones. This tendency can influence how users evaluate risks, estimate completion times, and make
commitments.

**Problem:** Users may underestimate the effort, time, or risks involved in an activity, leading to unrealistic
expectations and poor decisions.

**Solution:** Present realistic estimates, relevant historical information, and clear explanations of potential
outcomes. Positive expectations can be supported while still communicating uncertainty and possible difficulties.

**Usage:** Use when communicating delivery estimates, project progress, financial projections, health-related outcomes,
or other situations where users must evaluate uncertain future events.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Optimism Bias</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .panel {
            padding: 16px;
            background: #f2f4f7;
        }
    </style>
</head>
<body>
<h2>Project completion estimate</h2>
<div class="panel">
    <p><strong>Estimated completion:</strong> 5–7 working days</p>
    <p><strong>Based on:</strong> 12 comparable projects</p>
    <p><strong>Historical range:</strong> 4–11 working days</p>
    <p>The estimate is not a guarantee. Additional requirements may affect delivery.</p>
</div>
</body>
</html>
```

### Framing

**Rationale or Context:** People can evaluate the same information differently depending on how it is presented.
Describing an outcome in terms of gains or losses can influence the perceived attractiveness of an option, even when the
underlying facts remain unchanged.

**Problem:** Users may misunderstand or evaluate an option differently because information is presented from only one
perspective.

**Solution:** Choose a presentation that makes the relevant value understandable and meaningful. When a decision has
important consequences, provide enough context for users to understand both the benefits and the costs rather than
relying on persuasive wording alone.

**Usage:** Use when presenting prices, savings, risks, performance statistics, subscription benefits, or comparisons
between alternatives.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Framing</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .card {
            padding: 18px;
            border: 1px solid #ccc;
            margin: 12px 0;
        }
    </style>
</head>
<body>
<h2>Service reliability</h2>

<div class="card">
    <h3>Positive framing</h3>
    <p>99 out of 100 requests are completed successfully.</p>
</div>

<div class="card">
    <h3>Negative framing</h3>
    <p>1 out of 100 requests may fail.</p>
</div>

<p>Both statements describe the same success rate.</p>
</body>
</html>
```

### IKEA effect

**Rationale or Context:** People tend to place greater value on products or results they have helped create. The effort
invested in assembling, configuring, or personalizing something can increase its perceived value and the user's sense of
ownership.

**Problem:** Users may have little attachment to a generic product or experience, particularly when they have not
contributed to shaping it.

**Solution:** Allow users to participate in creating or customizing the result. Provide meaningful configuration options
and make the user's contribution visible, while ensuring that the required effort remains reasonable.

**Usage:** Use in product customization, profile configuration, website builders, workspace setup, and other experiences
where users can create something that reflects their preferences.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>IKEA Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .preview {
            padding: 24px;
            margin: 16px 0;
            border: 1px solid #ccc;
        }
    </style>
</head>
<body>
<h2>Customize your workspace</h2>

<label>
    Workspace name:
    <input id="name" value="My Workspace">
</label>

<br><br>

<label>
    Theme:
    <select id="theme">
        <option value="#eaf1ff">Blue</option>
        <option value="#eaf8ee">Green</option>
        <option value="#fff1e6">Orange</option>
    </select>
</label>

<div class="preview" id="preview">
    <h3 id="previewName">My Workspace</h3>
    <p>Your customized workspace.</p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#name").on("input", function () {
        $("#previewName").text($(this).val() || "My Workspace");
    });

    $("#theme").on("change", function () {
        $("#preview").css("background-color", $(this).val());
    });
</script>
</body>
</html>
```

### Decoy Effect

**Rationale or Context:** When choosing between alternatives, people may change their preference after a third, less
attractive option is introduced. This third option, known as the decoy, makes one of the original alternatives appear
more valuable by comparison.

**Problem:** Users may find it difficult to compare alternatives when their differences are not immediately apparent.

**Solution:** Present alternatives with clearly distinguishable features and prices. A comparison can help users
understand the relative value of each option, but the options should represent genuine offerings rather than
deliberately misleading alternatives.

**Usage:** Use when presenting subscription tiers, product packages, service plans, or other comparable alternatives.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Decoy Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 700px;
            margin: 40px auto;
        }

        .plans {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }

        .plan {
            flex: 1;
            min-width: 170px;
            padding: 16px;
            border: 1px solid #ccc;
        }

        button {
            padding: 8px 12px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Choose a plan</h2>

<div class="plans">
    <div class="plan">
        <h3>Basic</h3>
        <p>$8 / month</p>
        <p>5 projects</p>
        <button>Select Basic</button>
    </div>

    <div class="plan">
        <h3>Standard</h3>
        <p>$15 / month</p>
        <p>10 projects</p>
        <button>Select Standard</button>
    </div>

    <div class="plan">
        <h3>Premium</h3>
        <p>$16 / month</p>
        <p>Unlimited projects</p>
        <button>Select Premium</button>
    </div>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $(".plan button").on("click", function () {
        $("#result").text("Selected: " + $(this).text().replace("Select ", ""));
    });
</script>
</body>
</html>
```

### Loss Aversion

**Rationale or Context:** People generally experience the negative impact of losing something more strongly than the
positive impact of gaining something of equivalent value. This asymmetry influences risk assessment and decision-making.

**Problem:** Users may be more motivated to avoid losing an existing benefit than to pursue an equivalent new benefit. A
design that communicates only potential gains may therefore fail to convey the perceived consequences of a decision.

**Solution:** Explain what users gain and what they may lose when choosing an option. Make consequences concrete and
accurate, particularly when users are deciding whether to continue, discontinue, or change a service.

**Usage:** Use when communicating subscription changes, expiring benefits, trial periods, account closure, or decisions
involving the loss of accumulated progress or access.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Loss Aversion</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .panel {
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
<h2>Membership cancellation</h2>

<div class="panel">
    <p>If you cancel, your membership will end on November 30.</p>
    <ul>
        <li>You will lose access to premium features.</li>
        <li>Your saved projects will remain available on the free plan.</li>
        <li>You can reactivate your membership at any time.</li>
    </ul>
    <button id="cancel">Continue cancellation</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#cancel").on("click", function () {
        $("#result").text("Cancellation confirmation would be requested next.");
    });
</script>
</body>
</html>
```

### Sunk Cost Effect

**Rationale or Context:** People may continue investing time, money, or effort in an activity because they have already
invested resources in it. These past investments cannot be recovered, but they can influence decisions about whether to
continue.

**Problem:** Users may persist with an unsuitable product, activity, or process because abandoning it would make their
previous investment feel wasted.

**Solution:** Help users evaluate the current and future value of continuing rather than focusing exclusively on what
they have already invested. Provide clear progress information and reasonable ways to pause, change direction, or stop.

**Usage:** Use when designing long-running workflows, subscriptions, learning experiences, project management tools, or
processes involving accumulated effort.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Sunk Cost Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            margin: 5px;
            padding: 9px 12px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Project decision</h2>
<p>You have invested 12 hours in this project.</p>
<p>What would you like to do next?</p>

<button data-choice="continue">Continue</button>
<button data-choice="pause">Pause</button>
<button data-choice="stop">Stop</button>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("button").on("click", function () {
        const choice = $(this).data("choice");
        const messages = {
            continue: "You chose to continue based on the project's future value.",
            pause: "The project has been paused.",
            stop: "You chose to stop the project."
        };

        $("#result").text(messages[choice]);
    });
</script>
</body>
</html>
```

### Endowment Effect

**Rationale or Context:** People tend to value something more highly once they perceive it as their own. Ownership can
increase the perceived value of an object, account, feature, or other possession beyond what the same item might be
worth to someone who does not own it.

**Problem:** Users may be reluctant to exchange, remove, or give up something they already possess, even when an
alternative provides comparable or greater value.

**Solution:** Make ownership and accumulated value visible. When users are considering a change, clearly explain what
they currently have and what they would receive in exchange.

**Usage:** Use in product customization, personal collections, account management, saved content, and experiences where
users accumulate or own digital items.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Endowment Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .item {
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
<h2>Your collection</h2>

<div class="item">
    <h3>Digital badge: Explorer</h3>
    <p>This badge belongs to your collection.</p>
    <button id="remove">Remove from collection</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#remove").on("click", function () {
        if (confirm("Are you sure you want to remove your badge?")) {
            $(".item").remove();
            $("#result").text("The badge was removed from your collection.");
        }
    });
</script>
</body>
</html>
```

### Negativity bias

**Rationale or Context:** Negative information and experiences often have a stronger psychological impact than equally
significant positive information. People may pay more attention to problems, criticism, risks, and failures than to
positive outcomes.

**Problem:** Users may focus disproportionately on negative aspects of an experience, allowing isolated problems to
overshadow useful information or overall performance.

**Solution:** Present negative feedback accurately and constructively, while providing relevant context and actionable
next steps. Do not hide problems, but avoid allowing a single negative signal to distort the overall picture.

**Usage:** Use when displaying performance reports, reviews, ratings, validation messages, system errors, or feedback
about user activity.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Negativity Bias</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .metric {
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }
    </style>
</head>
<body>
<h2>Monthly performance</h2>

<div class="metric">
    <strong>Completed tasks:</strong> 92%
</div>
<div class="metric">
    <strong>Delayed tasks:</strong> 8%
</div>
<div class="metric">
    <strong>Overall status:</strong> On track
</div>

<h3>Area requiring attention</h3>
<p>Most delays occurred during approval. Reviewing the approval process may reduce future delays.</p>
</body>
</html>
```

## 2. Other cognitive biases

### Illusion of control

**Rationale or Context:** People may believe they have more influence over an outcome than they actually do,
particularly when they can interact with a system or make choices during an uncertain process.

**Problem:** Users may misunderstand the extent to which their actions affect an outcome, especially when an interface
provides controls that appear meaningful but have little or no actual influence.

**Solution:** Make the relationship between user actions and system outcomes clear. Provide genuine controls where
possible and communicate when an outcome is determined by external factors or randomness.

**Usage:** Use when designing simulations, configuration interfaces, progress controls, recommendation systems, or
experiences involving uncertain outcomes.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Illusion of Control</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Random draw</h2>
<p>Choose when to perform the draw. The result is random and cannot be controlled by timing.</p>
<button id="draw">Draw a number</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#draw").on("click", function () {
        const number = Math.floor(Math.random() * 6) + 1;
        $("#result").text("Result: " + number);
    });
</script>
</body>
</html>
```

### Set Completion

**Rationale or Context:** People are often motivated to complete collections, sequences, and sets of related items. An
incomplete collection can create a desire to acquire the missing elements and reach a visible state of completion.

**Problem:** Users may lack motivation to continue collecting or completing related activities when their progress is
not visible or the remaining requirements are unclear.

**Solution:** Present related items as a collection and make completed and missing elements distinguishable. Show
progress toward completion and explain how remaining items can be obtained.

**Usage:** Use in achievement systems, educational milestones, collectible content, onboarding checklists, and other
experiences involving a finite set of items or tasks.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Set Completion</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .item {
            display: inline-block;
            padding: 14px;
            margin: 5px;
            border: 1px solid #ccc;
        }

        .done {
            background: #e5f5e9;
        }
    </style>
</head>
<body>
<h2>Learning collection</h2>
<div id="collection">
    <span class="item done">HTML</span>
    <span class="item done">CSS</span>
    <span class="item">JavaScript</span>
    <span class="item">Accessibility</span>
</div>

<p id="progress"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    function updateProgress() {
        const total = $(".item").length;
        const completed = $(".item.done").length;
        $("#progress").text(`${completed} of ${total} topics completed.`);
    }

    $(".item").on("click", function () {
        $(this).toggleClass("done");
        updateProgress();
    });

    updateProgress();
</script>
</body>
</html>
```

### Present Bias

**Rationale or Context:** People tend to give greater weight to immediate rewards and costs than to outcomes that will
occur in the future. A smaller benefit available now may therefore appear more attractive than a larger benefit that
requires waiting.

**Problem:** Users may postpone activities that provide long-term value because their immediate effort or cost feels
more significant than a future benefit.

**Solution:** Make future benefits more tangible and introduce immediate, meaningful feedback or progress indicators.
Break long-term goals into smaller steps that provide a sense of accomplishment along the way.

**Usage:** Use in educational platforms, fitness applications, financial planning tools, productivity systems, and other
experiences where users work toward delayed outcomes.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Present Bias</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Learning goal</h2>
<p>Complete a short lesson now to make progress toward your weekly learning goal.</p>
<p id="progress">Completed lessons: 0 of 5</p>
<button id="complete">Complete one lesson</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let completed = 0;

    $("#complete").on("click", function () {
        if (completed < 5) completed++;

        $("#progress").text(`Completed lessons: ${completed} of 5`);

        if (completed === 5) {
            $("#progress").append(" — Weekly goal achieved!");
            $(this).prop("disabled", true);
        }
    });
</script>
</body>
</html>
```

### Delay Discounting

**Rationale or Context:** People tend to perceive rewards as less valuable when they are delayed. The longer someone
must wait to receive a benefit, the less attractive that benefit may appear compared with an immediate alternative.

**Problem:** Users may abandon long-term goals or choose smaller immediate rewards because delayed benefits feel less
valuable.

**Solution:** Make delayed rewards concrete by showing their value, expected delivery time, and progress toward
receiving them. Where appropriate, introduce intermediate milestones that provide smaller benefits before the final
outcome.

**Usage:** Use in loyalty programs, savings tools, educational platforms, subscription rewards, and other experiences
involving delayed benefits.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Delay Discounting</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .option {
            padding: 14px;
            border: 1px solid #ccc;
            margin: 10px 0;
        }

        button {
            padding: 8px 12px;
        }
    </style>
</head>
<body>
<h2>Choose your reward</h2>

<div class="option">
    <p><strong>Immediate:</strong> 10 points today</p>
    <button data-reward="10 points today">Choose</button>
</div>

<div class="option">
    <p><strong>Delayed:</strong> 20 points in 30 days</p>
    <button data-reward="20 points in 30 days">Choose</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("button").on("click", function () {
        $("#result").text("Selected reward: " + $(this).data("reward"));
    });
</script>
</body>
</html>
```

### Need for Closure

**Rationale or Context:** People often prefer clear, definite answers and completed outcomes over uncertainty or
ambiguity. An unresolved question or incomplete process can create psychological discomfort and motivate users to seek
closure.

**Problem:** Users may feel uncertain or dissatisfied when a process does not communicate whether it is complete, what
remains to be done, or what will happen next.

**Solution:** Provide clear status information, completion indicators, and explicit next steps. When a definitive answer
is not yet available, communicate the reason for the uncertainty and explain when or how an update will be provided.

**Usage:** Use in multi-step forms, application processes, support requests, transactions, and other workflows where
users need confirmation of an outcome.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Need for Closure</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Application status</h2>
<p id="status">Step 1 of 2: Details received. Confirmation is still required.</p>
<button id="confirm">Confirm details</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#confirm").on("click", function () {
        $("#status").text("Application complete. Your details have been confirmed.");
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Curiosity

**Rationale or Context:** People are motivated to seek information when they perceive a gap between what they know and
what they want to know. An intriguing question, incomplete explanation, or unexpected detail can encourage further
exploration.

**Problem:** Users may overlook useful content when its relevance or potential value is not immediately apparent.

**Solution:** Present meaningful questions, previews, or partial information that communicate why additional content is
worth exploring. The information revealed after interaction should satisfy the expectation created by the initial
presentation.

**Usage:** Use in educational content, search interfaces, product discovery, recommendations, and editorial experiences
where exploration is a valuable part of the interaction.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Curiosity</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }

        .answer {
            display: none;
            padding: 12px;
            background: #f2f4f7;
        }
    </style>
</head>
<body>
<h2>Did you know?</h2>
<p>Why do many people remember unfinished tasks?</p>
<button id="reveal">Reveal the explanation</button>

<div class="answer" id="answer">
    The Zeigarnik effect describes the tendency to remember interrupted or unfinished tasks more readily than completed
    ones.
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#reveal").on("click", function () {
        $("#answer").slideToggle();
        $(this).text($("#answer").is(":visible") ? "Hide explanation" : "Reveal the explanation");
    });
</script>
</body>
</html>
```

### Priming Effect

**Rationale or Context:** Exposure to a stimulus can influence how people interpret or respond to a subsequent stimulus,
often without conscious awareness. Words, images, concepts, and contextual cues can activate associations that affect
later judgments.

**Problem:** Users may not immediately recognize the relevance of information or may interpret an interaction without
the context needed to understand it.

**Solution:** Introduce relevant contextual cues before an important decision or interaction. Use consistent language,
visual associations, and meaningful introductory information to prepare users for what follows.

**Usage:** Use in onboarding, educational interfaces, product discovery, and workflows where preceding information can
help users understand a later action.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Priming Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .panel {
            padding: 16px;
            background: #f2f4f7;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="panel" id="intro">
    <h2>Think about saving energy</h2>
    <p>Small changes in daily habits can reduce energy consumption.</p>
    <button id="continue">Continue</button>
</div>

<div class="panel" id="question" hidden>
    <h2>Choose an energy-saving action</h2>
    <button class="choice">Turn off unused lights</button>
    <button class="choice">Leave devices running</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#continue").on("click", function () {
        $("#intro").hide();
        $("#question").show();
    });

    $(".choice").on("click", function () {
        $("#result").text("You selected: " + $(this).text());
    });
</script>
</body>
</html>
```

### Value Attribution

**Rationale or Context:** People often infer the value of something from signals associated with it, such as price,
presentation, reputation, or perceived exclusivity. These signals can influence judgments even when users have limited
information about the actual quality of an offering.

**Problem:** Users may struggle to evaluate an unfamiliar product or service when its value is not clearly communicated.

**Solution:** Provide credible signals that help users understand the offering's value, such as transparent pricing,
detailed specifications, demonstrations, reviews, and evidence of quality. Avoid relying on superficial signals that
misrepresent the actual product.

**Usage:** Use in product pages, service comparisons, marketplaces, pricing interfaces, and other experiences where
users must evaluate unfamiliar offerings.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Value Attribution</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .card {
            border: 1px solid #ccc;
            padding: 16px;
        }
    </style>
</head>
<body>
<div class="card">
    <h2>Professional Keyboard</h2>
    <p><strong>$89</strong></p>
    <p>Mechanical switches, replaceable keycaps, and a two-year warranty.</p>
    <p>Rated 4.7 out of 5 by verified customers.</p>
    <button id="details">View specifications</button>
    <div id="specifications" hidden>
        <p>Switch type: Mechanical</p>
        <p>Connection: USB-C</p>
        <p>Warranty: 2 years</p>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#details").on("click", function () {
        $("#specifications").slideToggle();
    });
</script>
</body>
</html>
```

### Peak-end rule

**Rationale or Context:** People often evaluate an experience disproportionately based on its most intense moment and
how it ends, rather than considering every moment equally. The final interaction can therefore have a significant
influence on the overall memory of an experience.

**Problem:** An otherwise useful experience may be remembered negatively if its most difficult moment is particularly
frustrating or its conclusion is confusing.

**Solution:** Pay attention to the most emotionally significant interactions and provide a clear, positive, and useful
ending. Confirm completed actions, communicate outcomes, and avoid ending workflows with uncertainty or unnecessary
friction.

**Usage:** Use in checkout flows, onboarding, customer support, booking processes, and other multi-step experiences with
a clear conclusion.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Peak-End Rule</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .panel {
            padding: 18px;
            background: #f2f4f7;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="panel" id="step">
    <h2>Order completed</h2>
    <p>Your order has been placed successfully.</p>
    <p>Confirmation number: #ORD-1042</p>
    <button id="finish">Finish</button>
</div>

<div class="panel" id="end" hidden>
    <h2>Thank you!</h2>
    <p>Your confirmation details are ready. You can review your order at any time.</p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#finish").on("click", function () {
        $("#step").hide();
        $("#end").fadeIn();
    });
</script>
</body>
</html>
```

### Cashless Effect

**Rationale or Context:** Paying without physical cash can reduce the immediate psychological awareness of spending.
When money is represented by a card, digital balance, or one-click transaction, the separation between making a purchase
and experiencing the cost may become less noticeable.

**Problem:** Users may spend more easily when payment interactions conceal the immediate financial impact of a
transaction.

**Solution:** Make transaction amounts, totals, and payment consequences visible before confirmation. Provide clear
spending summaries and accessible transaction histories so users can remain aware of their expenditure.

**Usage:** Use in digital wallets, online checkout, subscription management, and financial applications where users make
cashless payments.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cashless Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .summary {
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
<h2>Payment summary</h2>

<div class="summary">
    <p>Product: $35.00</p>
    <p>Shipping: $5.00</p>
    <hr>
    <h3>Total charge: $40.00</h3>
    <button id="pay">Confirm $40.00 payment</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#pay").on("click", function () {
        $("#result").text("Payment confirmation would be processed securely.");
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Temptation Bundling

**Rationale or Context:** People may be more willing to complete an activity they consider difficult or unpleasant when
it is paired with an activity they enjoy. Combining an immediate source of enjoyment with a task can make the task more
appealing.

**Problem:** Users may repeatedly postpone activities that provide long-term benefits but offer little immediate
enjoyment.

**Solution:** Pair the desired activity with an enjoyable and relevant experience. Make the relationship between the two
activities clear and allow users to choose combinations that suit their preferences.

**Usage:** Use in learning platforms, productivity applications, fitness experiences, and other systems where users need
motivation to complete repetitive or demanding activities.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Temptation Bundling</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Study session</h2>
<p>Complete a study session and then unlock your selected reward.</p>

<label>
    Reward:
    <select id="reward">
        <option value="music">Listen to your favorite music</option>
        <option value="episode">Watch one episode</option>
        <option value="game">Play a game</option>
    </select>
</label>

<br><br>
<button id="complete">Complete study session</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#complete").on("click", function () {
        const rewards = {
            music: "Enjoy your favorite music.",
            episode: "Your selected episode is unlocked.",
            game: "Your gaming break is unlocked."
        };

        $("#result").text(rewards[$("#reward").val()]);
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Inaction Inertia Effect

**Rationale or Context:** People may continue with an existing course of action simply because they failed to act when
an earlier opportunity was available. Missing an opportunity can make a later opportunity seem less attractive, even
when it offers similar value.

**Problem:** Users may abandon an intended action after missing an initial opportunity, rather than reconsidering
whether the action is still worthwhile.

**Solution:** Provide clear opportunities to reconsider and make it easy to resume an intended action. Explain whether
an opportunity is still available and avoid implying that a missed deadline permanently removes all value when that is
not the case.

**Usage:** Use in registration flows, booking systems, subscription offers, event participation, and other experiences
where users may miss an initial opportunity.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Inaction Inertia Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Continue your registration</h2>
<p>You started registration earlier but did not finish it.</p>
<p>Your progress is still available.</p>
<button id="resume">Resume registration</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#resume").on("click", function () {
        $("#result").text("Your registration has been resumed.");
    });
</script>
</body>
</html>
```

### Choice Closure

**Rationale or Context:** Making a decision can create a desire to stop considering alternatives and move forward. Once
users have selected an option, they may prefer to treat the decision as settled rather than repeatedly reconsidering it.

**Problem:** Users may experience decision fatigue or uncertainty when interfaces repeatedly present choices that have
already been made.

**Solution:** Confirm completed decisions and provide a clear transition to the next step. Preserve the selected choice
and allow users to change it when necessary without repeatedly forcing them to make the same decision.

**Usage:** Use in checkout processes, configuration workflows, booking interfaces, and other experiences where users
make a sequence of decisions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Choice Closure</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div id="selection">
    <h2>Choose a delivery method</h2>
    <button data-method="Standard delivery">Standard delivery</button>
    <button data-method="Express delivery">Express delivery</button>
</div>

<div id="confirmation" hidden>
    <h2>Delivery method selected</h2>
    <p id="selected"></p>
    <button id="change">Change selection</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#selection button").on("click", function () {
        $("#selected").text($(this).data("method"));
        $("#selection").hide();
        $("#confirmation").show();
    });

    $("#change").on("click", function () {
        $("#confirmation").hide();
        $("#selection").show();
    });
</script>
</body>
</html>
```

## 3. Scarcity

### Limited Choice

**Rationale or Context:** A large number of alternatives can increase the effort required to compare options and make a
decision. Reducing the number of choices presented at one time can make a decision easier, particularly when users are
unfamiliar with the available alternatives.

**Problem:** Users may become overwhelmed when an interface presents too many choices without meaningful organization or
guidance.

**Solution:** Present a manageable selection of relevant options and group additional alternatives into meaningful
categories. Allow users to access the complete set when needed, rather than permanently hiding valid choices.

**Usage:** Use in product discovery, configuration interfaces, recommendation systems, navigation, and other experiences
where users must choose from many alternatives.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Limited Choice</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .option {
            padding: 12px;
            border: 1px solid #ccc;
            margin: 8px 0;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Choose a plan</h2>

<div id="options">
    <div class="option">Basic</div>
    <div class="option">Standard</div>
    <div class="option" hidden>Professional</div>
    <div class="option" hidden>Enterprise</div>
</div>

<button id="showMore">Show all plans</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#showMore").on("click", function () {
        $("#options .option").show();
        $(this).hide();
    });
</script>
</body>
</html>
```

### Scarcity

**Rationale or Context:** People may assign greater value to something when they believe its availability is limited. A
product, opportunity, or resource can appear more desirable when it is difficult to obtain or available in small
quantities.

**Problem:** Users may overlook an offering or postpone a decision when they do not understand that availability is
genuinely limited.

**Solution:** Communicate real availability constraints clearly, including remaining quantities or capacity when that
information is accurate. Do not fabricate scarcity indicators or use misleading availability claims to pressure users.

**Usage:** Use in inventory displays, event registration, limited-capacity bookings, and other situations where the
available quantity is genuinely constrained.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Scarcity</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .stock {
            padding: 14px;
            background: #f2f4f7;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Workshop registration</h2>

<div class="stock">
    <p>Available places: <strong id="remaining">3</strong></p>
    <button id="register">Register</button>
</div>

<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let remaining = 3;

    $("#register").on("click", function () {
        if (remaining <= 0) return;

        remaining--;
        $("#remaining").text(remaining);

        $("#result").text("Registration confirmed.");

        if (remaining === 0) {
            $("#register").prop("disabled", true);
            $("#result").text("Registration confirmed. No places remain.");
        }
    });
</script>
</body>
</html>
```

### Limited duration

**Rationale or Context:** An opportunity that is available only for a limited period can appear more valuable because
users know that access will end. A time constraint can encourage users to make a decision rather than postpone it
indefinitely.

**Problem:** Users may delay decisions when an offer or opportunity has no clearly communicated end time, even when the
opportunity is genuinely time-sensitive.

**Solution:** Display the actual availability period and, where appropriate, provide a countdown showing the remaining
time. Make the expiration behavior clear and ensure that the displayed deadline corresponds to the real offer.

**Usage:** Use in time-limited promotions, event registration, booking windows, temporary access, and other experiences
where an opportunity has a genuine expiration time.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Limited Duration</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .timer {
            font-size: 24px;
            font-weight: bold;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Limited-time registration</h2>
<p>This registration window closes in:</p>
<p class="timer" id="timer">00:30</p>
<button id="register">Register</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let remainingSeconds = 30;
    let expired = false;

    function updateTimer() {
        const minutes = Math.floor(remainingSeconds / 60);
        const seconds = remainingSeconds % 60;

        $("#timer").text(
                String(minutes).padStart(2, "0") + ":" +
                String(seconds).padStart(2, "0")
        );
    }

    const interval = setInterval(function () {
        if (remainingSeconds <= 0) {
            clearInterval(interval);
            expired = true;
            $("#timer").text("Expired");
            $("#register").prop("disabled", true);
            $("#result").text("The registration window has closed.");
            return;
        }

        remainingSeconds--;
        updateTimer();
    }, 1000);

    $("#register").on("click", function () {
        if (expired) return;

        $("#result").text("Registration submitted.");
        $(this).prop("disabled", true);
    });

    updateTimer();
</script>
</body>
</html>
```
