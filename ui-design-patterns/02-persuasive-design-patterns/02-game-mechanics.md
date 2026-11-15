# Game mechanics

Game mechanics apply principles commonly found in games to non-game experiences. They use challenges, goals,
progression, rewards, and feedback to encourage participation, sustain motivation, and make activities more engaging.
Effective implementations connect these mechanics to meaningful user goals rather than relying exclusively on points or
artificial incentives.

## 1. Gameplay design

### Appropriate Challenge

**Rationale or Context:** People are more likely to remain engaged when an activity presents a challenge that matches
their current abilities. Tasks that are too easy can become boring, while tasks that are too difficult can cause
frustration and disengagement.

**Problem:** A fixed difficulty level may not accommodate users with different experience levels or changing abilities,
resulting in an experience that is either insufficiently challenging or unnecessarily difficult.

**Solution:** Adjust difficulty according to user performance, experience, or demonstrated progress. Introduce more
demanding tasks gradually and provide appropriate support when users struggle.

**Usage:** Use in educational platforms, training applications, fitness systems, games, and interactive experiences
where difficulty can be adapted to individual progress.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Appropriate Challenge</title>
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
<h2>Math challenge</h2>
<p id="level">Level: 1</p>
<p id="question"></p>
<input id="answer" type="number">
<button id="submit">Submit</button>
<p id="feedback" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let level = 1;
    let expected;

    function generateQuestion() {
        const max = level * 5;
        const a = Math.floor(Math.random() * max) + 1;
        const b = Math.floor(Math.random() * max) + 1;

        expected = a + b;
        $("#question").text(`What is ${a} + ${b}?`);
        $("#level").text(`Level: ${level}`);
        $("#answer").val("").trigger("focus");
    }

    $("#submit").on("click", function () {
        if (Number($("#answer").val()) === expected) {
            level++;
            $("#feedback").text("Correct. The next challenge will be harder.");
            generateQuestion();
        } else {
            $("#feedback").text("Incorrect. Try again.");
        }
    });

    generateQuestion();
</script>
</body>
</html>
```

### Storytelling

**Rationale or Context:** Stories provide context, meaning, and continuity to activities. People can become more engaged
when tasks are connected through a narrative that gives them a reason to participate and a sense of progression.

**Problem:** A sequence of disconnected tasks may feel repetitive or meaningless, making it difficult for users to
understand why they should continue.

**Solution:** Organize activities around a coherent narrative with a purpose, progression, and meaningful milestones.
Connect individual tasks to the larger story and reveal new information as users advance.

**Usage:** Use in educational applications, onboarding experiences, interactive tutorials, games, and other systems
where a narrative can make progression more meaningful.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Storytelling</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .chapter {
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
<h2>Your journey</h2>
<div class="chapter">
    <p id="chapter">Chapter 1: You have arrived at the abandoned research station.</p>
    <button id="continue">Continue story</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const chapters = [
        "Chapter 1: You have arrived at the abandoned research station.",
        "Chapter 2: You discover a damaged access terminal.",
        "Chapter 3: You restore power and unlock the laboratory.",
        "Chapter 4: You uncover the station's research records.",
        "The journey is complete."
    ];

    let current = 0;

    $("#continue").on("click", function () {
        if (current < chapters.length - 1) current++;

        $("#chapter").text(chapters[current]);

        if (current === chapters.length - 1) {
            $(this).prop("disabled", true);
        }
    });
</script>
</body>
</html>
```

### Intentional Gaps

**Rationale or Context:** Leaving some information or functionality undisclosed can create anticipation and encourage
exploration. An intentional gap gives users a reason to continue interacting because they expect to discover something
that is not yet available or fully explained.

**Problem:** When every outcome and piece of information is immediately revealed, users may have little incentive to
explore further or return to an experience.

**Solution:** Reveal information progressively and provide meaningful indications that additional content or
functionality exists. Make the requirements for discovering or accessing it understandable, without withholding
information users need to make informed decisions.

**Usage:** Use in educational content, interactive narratives, product exploration, tutorials, and experiences where
discovering additional information is part of the intended interaction.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Intentional Gaps</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .locked {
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
<h2>Explore the knowledge archive</h2>
<div class="locked">
    <h3>Chapter 1: Introduction</h3>
    <p>Available now.</p>
</div>

<div class="locked" id="chapter2">
    <h3>Chapter 2: Advanced concepts</h3>
    <p>Complete the first chapter to reveal this content.</p>
</div>

<button id="complete">Complete chapter 1</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#complete").on("click", function () {
        $("#chapter2").html(
                "<h3>Chapter 2: Advanced concepts</h3>" +
                "<p>This chapter is now available.</p>"
        );

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Investment Loops

**Rationale or Context:** When users invest time, effort, information, or resources in a system, they create value that
can make returning to that system more meaningful. Their investment can also improve the experience, create accumulated
progress, or unlock additional opportunities.

**Problem:** Users may have little reason to return when their previous activity does not contribute to anything
persistent or valuable.

**Solution:** Allow users to build on previous interactions through saved progress, personalized settings, accumulated
content, or other persistent contributions. Make the value of these investments clear and allow users to retain control
over their data and activity.

**Usage:** Use in learning platforms, productivity applications, creative tools, community platforms, and services where
accumulated user contributions improve the experience.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Investment Loops</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        input {
            padding: 8px;
            width: 70%;
        }

        button {
            padding: 8px 12px;
            cursor: pointer;
        }

        li {
            margin: 8px 0;
        }
    </style>
</head>
<body>
<h2>Your learning notes</h2>
<p>Each note you save becomes part of your personal collection.</p>

<input id="note" placeholder="Enter a learning note">
<button id="save">Save note</button>
<ul id="notes"></ul>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const storageKey = "investment-loop-notes";

    function renderNotes() {
        const notes = JSON.parse(localStorage.getItem(storageKey) || "[]");

        $("#notes").empty();

        notes.forEach(note => {
            $("<li>").text(note).appendTo("#notes");
        });
    }

    $("#save").on("click", function () {
        const value = $("#note").val().trim();
        if (!value) return;

        const notes = JSON.parse(localStorage.getItem(storageKey) || "[]");
        notes.push(value);

        localStorage.setItem(storageKey, JSON.stringify(notes));
        $("#note").val("");

        renderNotes();
    });

    renderNotes();
</script>
</body>
</html>
```

### Periodic Events

**Rationale or Context:** Events that occur at regular or predictable intervals can create recurring opportunities for
participation. Their scheduled nature gives users something to anticipate and can establish a habit of returning to an
application or service.

**Problem:** Users may not have a clear reason to revisit an experience when its activities and opportunities are
entirely static or lack a recurring structure.

**Solution:** Introduce meaningful events that become available according to a defined schedule. Communicate when events
begin and end, explain what users can participate in, and provide reminders when appropriate.

**Usage:** Use in educational platforms, online communities, games, fitness applications, and services that offer
recurring activities or scheduled content.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Periodic Events</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .event {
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
<h2>Weekly challenge</h2>
<div class="event">
    <p>Complete this week's learning challenge.</p>
    <p id="period"></p>
    <button id="participate">Participate</button>
</div>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    function getWeekNumber(date) {
        const firstDay = new Date(date.getFullYear(), 0, 1);
        return Math.ceil(
                ((date - firstDay) / 86400000 + firstDay.getDay() + 1) / 7
        );
    }

    const now = new Date();
    const eventId = `${now.getFullYear()}-${getWeekNumber(now)}`;

    $("#period").text(`Current event: Week ${getWeekNumber(now)}`);

    $("#participate").on("click", function () {
        const joined = localStorage.getItem("joined-event");

        if (joined === eventId) {
            $("#result").text("You have already joined this week's challenge.");
            return;
        }

        localStorage.setItem("joined-event", eventId);
        $("#result").text("You have joined this week's challenge.");
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Hedonic Adaptation

**Rationale or Context:** People tend to become accustomed to repeated experiences, rewards, and positive changes. Over
time, something that initially felt exciting or rewarding may become ordinary, reducing its ability to maintain
motivation.

**Problem:** Repeatedly presenting the same rewards or interactions can cause an experience to lose its novelty and
become less engaging.

**Solution:** Introduce meaningful variation in activities, content, challenges, and rewards. Refresh the experience
periodically while maintaining consistency in its core functionality and avoiding unnecessary changes that disrupt
usability.

**Usage:** Use in learning platforms, fitness applications, games, content services, and other experiences where users
repeatedly perform similar activities.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Hedonic Adaptation</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .card {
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
<h2>Daily learning activity</h2>
<div class="card">
    <h3 id="activity">Vocabulary challenge</h3>
    <p id="description">Learn five new words today.</p>
    <button id="refresh">Show another activity</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const activities = [
        ["Vocabulary challenge", "Learn five new words today."],
        ["Quick quiz", "Test your knowledge with five questions."],
        ["Reading challenge", "Read one short article and summarize it."],
        ["Memory exercise", "Recall ten concepts from previous lessons."]
    ];

    let current = 0;

    $("#refresh").on("click", function () {
        current = (current + 1) % activities.length;

        $("#activity").text(activities[current][0]);
        $("#description").text(activities[current][1]);
    });
</script>
</body>
</html>
```

### Levels

**Rationale or Context:** Levels divide progression into distinct stages that communicate achievement and provide users
with intermediate goals. Moving to a higher level can make progress visible and create a sense of advancement.

**Problem:** Users may struggle to understand how far they have progressed or what they should accomplish next when an
experience has no clear stages.

**Solution:** Organize progression into meaningful levels with defined requirements and visible advancement. Communicate
the current level, the next milestone, and what becomes available after reaching it.

**Usage:** Use in educational systems, fitness applications, games, training platforms, and other experiences where
progress can be divided into stages.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Levels</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        progress {
            width: 100%;
            height: 20px;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Your progress</h2>
<h3 id="level">Level 1</h3>
<p id="points">Points: 0 / 100</p>
<progress id="progress" value="0" max="100"></progress>
<br><br>
<button id="earn">Earn 25 points</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let points = 0;
    let level = 1;

    $("#earn").on("click", function () {
        points += 25;

        if (points >= 100) {
            points -= 100;
            level++;
        }

        $("#level").text(`Level ${level}`);
        $("#points").text(`Points: ${points} / 100`);
        $("#progress").val(points);
    });
</script>
</body>
</html>
```

### Self-Monitoring

**Rationale or Context:** People can become more aware of their behavior and progress when they regularly observe and
record their own activities. Monitoring makes otherwise difficult-to-notice patterns visible and can support more
deliberate decisions.

**Problem:** Users may struggle to maintain consistency or evaluate their progress when they cannot easily see their
previous activity and current performance.

**Solution:** Provide tools that allow users to record relevant activities and review their progress over time. Present
meaningful summaries and trends while keeping the information understandable and under the user's control.

**Usage:** Use in fitness applications, productivity tools, learning platforms, financial applications, and other
systems where users benefit from tracking their own behavior.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Self-Monitoring</title>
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
<h2>Daily activity tracker</h2>
<p>Completed study sessions: <strong id="count">0</strong></p>
<button id="add">Record study session</button>
<button id="reset">Reset</button>
<ul id="history"></ul>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const key = "study-session-history";
    let history = JSON.parse(localStorage.getItem(key) || "[]");

    function render() {
        $("#count").text(history.length);
        $("#history").empty();

        history.forEach(timestamp => {
            $("<li>")
                    .text(new Date(timestamp).toLocaleString())
                    .appendTo("#history");
        });
    }

    $("#add").on("click", function () {
        history.push(new Date().toISOString());
        localStorage.setItem(key, JSON.stringify(history));
        render();
    });

    $("#reset").on("click", function () {
        history = [];
        localStorage.removeItem(key);
        render();
    });

    render();
</script>
</body>
</html>
```

## 2. Fundamentals of rewards

### Variable Rewards

**Rationale or Context:** Unpredictable rewards can maintain interest because users do not know exactly what they will
receive from each interaction. The uncertainty surrounding the outcome can make repeated participation more stimulating
than receiving an identical reward every time.

**Problem:** Predictable rewards may lose their novelty, while an experience that offers no variation may provide little
incentive for continued participation.

**Solution:** Introduce a range of possible rewards with varying outcomes while keeping the reward mechanism
understandable and fair. Make probabilities and relevant conditions transparent when users are making decisions
involving chance.

**Usage:** Use in games, collectible systems, randomized content discovery, and other experiences where variation in
rewards is appropriate. Avoid using unpredictable rewards to encourage harmful or compulsive behavior.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Variable Rewards</title>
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

        .reward {
            padding: 16px;
            background: #f2f4f7;
            margin-top: 15px;
        }
    </style>
</head>
<body>
<h2>Daily learning reward</h2>
<p>Complete a learning activity to receive one of the available rewards.</p>
<button id="claim">Claim reward</button>
<div class="reward" id="result" aria-live="polite"></div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const rewards = [
        "5 bonus points",
        "10 bonus points",
        "A learning badge",
        "A bonus practice exercise"
    ];

    $("#claim").on("click", function () {
        const index = Math.floor(Math.random() * rewards.length);

        $("#result").text(`You received: ${rewards[index]}`);
    });
</script>
</body>
</html>
```

### Fixed rewards

**Rationale or Context:** A fixed reward provides a predictable benefit when a user completes a defined action or
reaches a specified goal. Knowing what the reward will be can help users understand the value of participating and what
they need to accomplish.

**Problem:** Users may lack motivation when completing an activity does not produce a recognizable or consistent
outcome.

**Solution:** Define clear actions and associate them with predictable rewards. Communicate the requirements before
participation and provide the reward consistently when those requirements are satisfied.

**Usage:** Use in loyalty programs, educational milestones, task completion systems, achievement programs, and other
experiences where predictable incentives support participation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fixed Rewards</title>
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
<h2>Complete a lesson</h2>
<p>Reward: 20 points for completing the lesson.</p>
<button id="complete">Complete lesson</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let completed = false;

    $("#complete").on("click", function () {
        if (completed) return;

        completed = true;
        $("#result").text("Lesson completed. You earned 20 points.");
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Shaping

**Rationale or Context:** Shaping is a learning principle in which a desired behavior is developed through reinforcement
of progressively closer approximations to the final behavior. Instead of expecting users to perform a complex task
immediately, the system encourages gradual improvement.

**Problem:** Users may struggle to complete a complex activity when they are expected to achieve the full outcome
without intermediate guidance or achievable milestones.

**Solution:** Divide the desired behavior into smaller stages and provide reinforcement as users demonstrate progress
toward the final goal. Gradually increase the requirements as the user becomes more capable.

**Usage:** Use in onboarding, skill development, educational systems, interactive tutorials, and experiences where users
need to learn complex actions incrementally.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Shaping</title>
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
<h2>Build your typing skill</h2>
<p id="stage"></p>
<p id="instruction"></p>
<input id="answer" placeholder="Type the required text">
<button id="submit">Submit</button>
<p id="feedback" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const stages = [
        {text: "hi", description: "Stage 1: Type a short greeting."},
        {text: "hello", description: "Stage 2: Type a longer greeting."},
        {text: "hello world", description: "Stage 3: Type the complete phrase."}
    ];

    let current = 0;

    function renderStage() {
        $("#stage").text(`Stage ${current + 1} of ${stages.length}`);
        $("#instruction").text(stages[current].description);
        $("#answer").val("").trigger("focus");
    }

    $("#submit").on("click", function () {
        if ($("#answer").val().trim() !== stages[current].text) {
            $("#feedback").text("Try again.");
            return;
        }

        current++;

        if (current === stages.length) {
            $("#instruction").text("You completed all typing stages.");
            $("#stage").text("Skill completed");
            $("#answer, #submit").prop("disabled", true);
            $("#feedback").text("All stages completed successfully.");
            return;
        }

        $("#feedback").text("Correct. You are ready for the next stage.");
        renderStage();
    });

    renderStage();
</script>
</body>
</html>
```

## 3. Gameplay rewards

### Goal-Gradient Effect

**Rationale or Context:** People tend to increase their effort as they perceive themselves getting closer to a goal.
Visible progress can therefore strengthen motivation, particularly when users can see that only a small amount of work
remains.

**Problem:** Users may lose motivation when a goal feels distant or when their progress toward completing it is not
visible.

**Solution:** Display progress toward a clearly defined goal and make the remaining effort understandable. Use progress
indicators, milestones, or completion percentages to communicate how close users are to achieving the desired outcome.

**Usage:** Use in loyalty programs, learning platforms, onboarding checklists, fitness applications, and other
experiences where users work toward a defined goal.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Goal-Gradient Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        progress {
            width: 100%;
            height: 22px;
        }

        button {
            padding: 9px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Reward progress</h2>
<p id="status">You have collected 7 of 10 points.</p>
<progress id="progress" value="7" max="10"></progress>
<br><br>
<button id="earn">Earn one point</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let points = 7;

    $("#earn").on("click", function () {
        if (points >= 10) return;

        points++;
        $("#progress").val(points);
        $("#status").text(`You have collected ${points} of 10 points.`);

        if (points === 10) {
            $("#result").text("Goal achieved. Your reward is unlocked.");
            $(this).prop("disabled", true);
        }
    });
</script>
</body>
</html>
```

### Privileges

**Rationale or Context:** People may value access to special rights, services, or opportunities that are not available
to everyone. Privileges can communicate recognition or progression by granting users additional capabilities or
benefits.

**Problem:** Users may have little sense of advancement when participation does not provide access to meaningful
benefits beyond basic functionality.

**Solution:** Provide additional privileges when users meet clearly defined requirements or reach relevant milestones.
Explain the eligibility conditions and the benefits associated with each privilege.

**Usage:** Use in membership programs, subscription services, community platforms, loyalty systems, and applications
where different participation levels provide legitimate additional benefits.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Privileges</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .card {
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
<h2>Membership privileges</h2>
<div class="card">
    <h3>Standard member</h3>
    <ul>
        <li>Access to standard content</li>
        <li>Basic support</li>
    </ul>
    <p id="privilege">Premium privileges are not yet available.</p>
    <button id="upgrade">Reach premium membership</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#upgrade").on("click", function () {
        $("#privilege").text(
                "Premium privileges unlocked: priority support and exclusive content."
        );

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Unlock Features

**Rationale or Context:** Making additional functionality available after users complete specific activities can create
a sense of progression and provide new reasons to explore a system. Unlocking features can also introduce complexity
gradually rather than exposing every capability immediately.

**Problem:** Presenting all functionality at once may overwhelm new users, while providing no new capabilities as they
progress may reduce their incentive to continue exploring.

**Solution:** Make additional features available after users complete relevant tasks, reach milestones, or satisfy
defined conditions. Communicate what is locked, explain the unlocking requirements, and make newly available
functionality discoverable.

**Usage:** Use in educational platforms, productivity applications, games, onboarding experiences, and systems with
progressive feature availability.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Unlock Features</title>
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

        .feature {
            padding: 14px;
            background: #f2f4f7;
            margin: 10px 0;
        }
    </style>
</head>
<body>
<h2>Application features</h2>
<div class="feature">
    <h3>Basic editor</h3>
    <p>Available immediately.</p>
</div>
<div class="feature" id="advanced">
    <h3>Advanced editor</h3>
    <p>Complete the introduction to unlock this feature.</p>
</div>
<button id="complete">Complete introduction</button>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#complete").on("click", function () {
        $("#advanced").html(
                "<h3>Advanced editor</h3>" +
                "<p>The advanced editor is now available.</p>"
        );

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Delighters

**Rationale or Context:** Delighters are unexpected positive elements that create a pleasant surprise and improve the
perceived quality of an experience. They go beyond basic functional expectations and can make an interaction more
memorable.

**Problem:** An experience that only satisfies basic requirements may be functional but unremarkable, providing few
moments that users remember positively.

**Solution:** Introduce small, relevant, and unexpected positive details at appropriate moments. Ensure that these
enhancements support the user's goals rather than interrupting the primary task or creating unnecessary complexity.

**Usage:** Use in confirmation screens, onboarding, product interactions, achievement moments, and other points where a
small positive surprise can improve the experience.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Delighters</title>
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

        #surprise {
            display: none;
            padding: 16px;
            background: #eaf8ee;
        }
    </style>
</head>
<body>
<h2>Task completed</h2>
<p>Your task has been successfully completed.</p>
<button id="finish">Finish</button>

<div id="surprise" aria-live="polite">
    <h3>Well done!</h3>
    <p>You also reached your daily productivity milestone.</p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#finish").on("click", function () {
        $("#surprise").slideDown();
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Achievements

**Rationale or Context:** Achievements provide explicit recognition when users accomplish defined goals or demonstrate
particular skills. They make accomplishments visible and can encourage users to explore additional objectives.

**Problem:** Users may complete meaningful activities without recognizing their progress or receiving any indication
that an accomplishment has been reached.

**Solution:** Define achievements around meaningful actions and milestones. Award them when the relevant conditions are
satisfied and provide a visible record that users can review.

**Usage:** Use in games, educational platforms, fitness applications, productivity tools, and community systems where
users can reach recognizable milestones.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Achievements</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 500px;
            margin: 40px auto;
        }

        .badge {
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
<h2>Achievements</h2>
<p>Completed tasks: <strong id="count">0</strong></p>
<button id="complete">Complete a task</button>
<div id="achievements"></div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let completed = 0;
    const earned = new Set();

    const achievements = [
        {count: 1, name: "First Step"},
        {count: 5, name: "Getting Things Done"},
        {count: 10, name: "Productivity Expert"}
    ];

    $("#complete").on("click", function () {
        completed++;
        $("#count").text(completed);

        achievements.forEach(achievement => {
            if (completed >= achievement.count && !earned.has(achievement.name)) {
                earned.add(achievement.name);

                $("<div>")
                        .addClass("badge")
                        .text(`Achievement unlocked: ${achievement.name}`)
                        .appendTo("#achievements");
            }
        });
    });
</script>
</body>
</html>
```

### Praise

**Rationale or Context:** Positive recognition can reinforce desirable behavior and make users feel that their effort or
accomplishment has been acknowledged. Praise can provide immediate emotional feedback following a successful action.

**Problem:** Users may receive little indication that their effort was successful, particularly in activities involving
repeated practice or gradual improvement.

**Solution:** Provide timely, specific, and proportionate positive feedback when users accomplish something meaningful.
Focus on the action or progress rather than relying exclusively on generic praise.

**Usage:** Use in educational applications, onboarding, productivity tools, fitness systems, and other experiences where
positive reinforcement can support learning or continued participation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Praise</title>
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

        #feedback {
            padding: 14px;
            background: #eaf8ee;
            display: none;
        }
    </style>
</head>
<body>
<h2>Practice exercise</h2>
<p>Complete the exercise to receive feedback.</p>
<button id="complete">Complete exercise</button>
<div id="feedback" aria-live="polite"></div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#complete").on("click", function () {
        $("#feedback")
                .text("Excellent work. You completed the exercise successfully.")
                .slideDown();

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Appointment Dynamic

**Rationale or Context:** The Appointment Dynamic encourages users to return at a specific time to participate in an
event, receive an outcome, or access an opportunity. Establishing an expected future interaction can create anticipation
and support recurring engagement.

**Problem:** Users may forget about ongoing activities or have no clear reason to return at a particular time.

**Solution:** Establish a meaningful future event and communicate when it will occur. Provide clear scheduling
information and optional reminders so users can plan their participation.

**Usage:** Use in scheduled learning sessions, live events, recurring challenges, content releases, and services where
participation depends on a specific time.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Appointment Dynamic</title>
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
<h2>Upcoming learning session</h2>
<p>Next session: Tomorrow at 10:00.</p>
<button id="remind">Set a reminder</button>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#remind").on("click", function () {
        const tomorrow = new Date();
        tomorrow.setDate(tomorrow.getDate() + 1);
        tomorrow.setHours(10, 0, 0, 0);

        const event = {
            title: "Learning session",
            start: tomorrow.toISOString()
        };

        localStorage.setItem("learning-reminder", JSON.stringify(event));

        $("#result").text(
                "Reminder saved in this browser for " +
                tomorrow.toLocaleString()
        );

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Prolonged Play

**Rationale or Context:** Some game mechanics encourage users to continue participating beyond their initial intention.
Continuous progression, successive challenges, and additional opportunities can make an experience feel difficult to
leave.

**Problem:** Users may lose track of time or continue interacting longer than intended when an experience continuously
presents new activities without clear stopping points.

**Solution:** Provide clear session boundaries, progress indicators, and natural stopping points. Allow users to control
their participation and make it easy to pause or leave without losing meaningful progress.

**Usage:** Use when designing games, interactive learning experiences, entertainment platforms, and other systems
involving extended sessions. Avoid mechanics that intentionally undermine users' ability to stop.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Prolonged Play</title>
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

        .panel {
            padding: 16px;
            background: #f2f4f7;
        }
    </style>
</head>
<body>
<h2>Learning session</h2>
<div class="panel">
    <p id="session">Session 1 of 3</p>
    <p id="activity">Complete a short practice exercise.</p>
    <button id="next">Complete session</button>
    <button id="stop">End session</button>
</div>
<p id="result" aria-live="polite"></p>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let session = 1;
    const total = 3;

    $("#next").on("click", function () {
        if (session >= total) {
            $("#result").text("All sessions completed.");
            $("#next").prop("disabled", true);
            return;
        }

        session++;
        $("#session").text(`Session ${session} of ${total}`);
        $("#activity").text("Complete the next practice exercise.");
        $("#result").text("");
    });

    $("#stop").on("click", function () {
        $("#session").text(`Session ended after ${session} of ${total} sessions.`);
        $("#activity").text("Your progress has been preserved.");
        $("#next, #stop").prop("disabled", true);
    });
</script>
</body>
</html>
```
