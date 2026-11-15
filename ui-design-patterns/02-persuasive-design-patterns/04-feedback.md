# Feedback

Feedback patterns use information, prompts, and interactive experiences to influence what users do next. They help users
understand the consequences of their actions, recognize opportunities for change, and decide when and how to take
action.

## 1. Timing

### Kairos

**Rationale or Context:** Kairos is the concept of the right or opportune moment for an action. People are more
receptive to information, offers, and suggestions during particular situations of change or recurring behavioral
patterns. The same message can have a different effect depending on when it is delivered, so identifying relevant
moments is more effective than communicating indiscriminately.

**Problem:** Generic messages and interventions are often delivered without considering whether users are receptive to
them. A message that could be useful during a significant life change, a transition, or a recurring activity may be
ignored when presented at an unrelated moment.

**Solution:** Identify situations in which users are more likely to reconsider their behavior or make a decision, and
deliver relevant information at those moments. Look for significant transitions, recurring activities, and seasonal
patterns. Tailor the message to the situation rather than relying on constant or indiscriminate communication.

**Usage:** Use when users are more receptive to feedback, offers, or behavioral suggestions in particular situations
than at other times. It is especially relevant when a change in circumstances creates an opportunity to influence a
decision. Do not use when the timing of the message has no meaningful effect on its outcome.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kairos – Opportune Moment</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        #message {
            margin-top: 16px;
            padding: 14px;
            background: #eef6ff;
            border-radius: 6px;
        }

        [hidden] {
            display: none !important;
        }
    </style>
</head>
<body>
<h1>Moving to a new home?</h1>
<div class="card">
    <p>Tell us what is happening so we can show information relevant to your current situation.</p>
    <label for="situation">Your current situation:</label>
    <select id="situation">
        <option value="">Choose a situation</option>
        <option value="moving">I'm moving to a new home</option>
        <option value="routine">I'm managing my regular household</option>
        <option value="none">Nothing has changed</option>
    </select>
    <div id="message" hidden aria-live="polite"></div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#situation").on("change", function () {
        const messages = {
            moving: "A move is a good opportunity to review your utilities, update your address, and organize essential services.",
            routine: "Review your regular household expenses and check whether your current services still meet your needs.",
            none: "There is no immediate change to act on. You can review these options whenever your circumstances change."
        };

        const message = messages[this.value];

        $("#message")
                .text(message || "")
                .prop("hidden", !message);
    });
</script>
</body>
</html>
```

### Feedback Loops

**Rationale or Context:** A feedback loop occurs when information about the result of an action is returned to the user
and influences subsequent behavior. Users can adjust their actions when they understand how their behavior affects a
system or contributes to a larger goal. Feedback loops can be positive, amplifying changes, or negative, counteracting
changes and stabilizing a system.

**Problem:** Users may perform actions without understanding their consequences or knowing whether their behavior is
moving them toward a desired outcome. Without meaningful feedback, they cannot reliably evaluate their progress or
determine what to change.

**Solution:** Measure relevant behavior, present the resulting information in a meaningful context, explain its
implications, and provide an opportunity for the user to act on it. A complete feedback loop connects evidence,
relevance, consequence, and action. The resulting action should be measured again so that the process can continue.
Positive feedback can reinforce desirable behavior, while negative feedback can help prevent excessive or unstable
changes.

**Usage:** Use when users should be able to react to feedback from previous actions and adjust their future behavior.
Present measurable progress, explain what the measurements mean, and make the next action clear. Consider both
reinforcing and stabilizing effects to avoid uncontrolled feedback.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Feedback Loop – Daily Goal</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .track {
            height: 18px;
            background: #eee;
            border-radius: 9px;
            overflow: hidden;
        }

        .progress {
            height: 100%;
            width: 0;
            background: #27864b;
            transition: width .2s;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        #feedback {
            margin-top: 16px;
        }
    </style>
</head>
<body>
<h1>Daily reading goal</h1>
<div class="card">
    <p>Goal: Read 30 minutes today.</p>
    <div class="track" role="progressbar" aria-label="Reading progress"
         aria-valuemin="0" aria-valuemax="30" aria-valuenow="0">
        <div class="progress"></div>
    </div>
    <p id="progressText">0 of 30 minutes completed</p>
    <button id="addTime" type="button">Add 5 minutes</button>
    <button id="reset" type="button">Reset</button>
    <p id="feedback" aria-live="polite">Start reading to track your progress.</p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const goal = 30;
    let minutes = 0;

    function updateFeedback() {
        const percentage = Math.min((minutes / goal) * 100, 100);

        $(".progress").css("width", percentage + "%");
        $(".track").attr("aria-valuenow", minutes);
        $("#progressText").text(`${minutes} of ${goal} minutes completed`);

        if (minutes >= goal) {
            $("#feedback").text("Goal achieved! You completed your daily reading target.");
        } else if (minutes >= 15) {
            $("#feedback").text("You are halfway there. Keep going to reach your goal.");
        } else if (minutes > 0) {
            $("#feedback").text("Good start. Every additional session brings you closer to your goal.");
        } else {
            $("#feedback").text("Start reading to track your progress.");
        }
    }

    $("#addTime").on("click", function () {
        minutes = Math.min(minutes + 5, goal);
        updateFeedback();
    });

    $("#reset").on("click", function () {
        minutes = 0;
        updateFeedback();
    });

    updateFeedback();
</script>
</body>
</html>
```

### Tailoring

**Rationale or Context:** Tailoring adapts information and experiences to individual users. Information that reflects a
person's needs, interests, personality, goals, or usage context can be more relevant and persuasive than generic
information. Recognizing returning users and responding to their circumstances can also improve the perceived
credibility of a system.

**Problem:** A generic experience treats users as though they have identical needs, abilities, interests, and
intentions. This can make information irrelevant, increase the effort required to find useful content, and reduce the
effectiveness of messages intended to influence decisions.

**Solution:** Present information and options that match the individual user's circumstances. Use relevant preferences,
previous interactions, declared interests, and contextual information to adapt content. Tailoring can be applied in real
time and should focus on information that is genuinely useful to the individual. Personalization should be transparent
and should not rely on inaccurate or unjustified assumptions.

**Usage:** Use when users have different needs, interests, goals, or levels of experience and a common presentation
would be less effective. Adapt recommendations, content, or guidance to the individual and their current context. Avoid
personalization that does not improve relevance or that makes unsupported assumptions about users.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tailoring – Personalized Content</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
            margin: 5px 5px 5px 0;
        }

        #recommendation {
            margin-top: 16px;
            padding: 16px;
            background: #f2f5fa;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<h1>Choose your learning goal</h1>
<div class="card">
    <p>Select an area of interest to receive relevant recommendations.</p>

    <button type="button" data-interest="development">Development</button>
    <button type="button" data-interest="design">Design</button>
    <button type="button" data-interest="security">Security</button>

    <section id="recommendation" aria-live="polite">
        <h2>Recommendations</h2>
        <p>Select an interest to see relevant learning resources.</p>
    </section>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const recommendations = {
        development: {
            title: "Development",
            description: "Explore programming languages, software architecture, and application development."
        },
        design: {
            title: "Design",
            description: "Explore interface design, usability, accessibility, and user research."
        },
        security: {
            title: "Security",
            description: "Explore secure development, threat modeling, authentication, and application security."
        }
    };

    $("button[data-interest]").on("click", function () {
        const interest = recommendations[$(this).data("interest")];

        $("#recommendation").html(
                $("<div>").append(
                        $("<h2>").text(interest.title),
                        $("<p>").text(interest.description)
                )
        );
    });
</script>
</body>
</html>
```

### Trigger

**Rationale or Context:** A trigger is a prompt or cue that reminds and motivates a person to perform an action. A
behavior is more likely to occur when motivation, ability, and a prompt converge at the same moment. Triggers can be
external, such as notifications and reminders, or internal, when a familiar situation or activity prompts a particular
behavior.

**Problem:** Users may intend to perform an action and have the ability to do so, but fail to act because nothing
reminds them at the appropriate moment. Conversely, a prompt delivered when users lack the motivation or ability to
respond can be ineffective or disruptive.

**Solution:** Place relevant prompts in the context where the intended action can be performed. When motivation is low,
use a message that encourages action; when ability is low, simplify the task or reduce the required effort; when both
are sufficient, provide a clear signal or reminder. A successful trigger must be noticed, associated with the intended
behavior, and delivered when the user can reasonably act.

**Usage:** Use to remind or motivate users to perform a specific action. Triggers can take the form of notifications,
emails, calls to action, reminders, or contextual cues. Consider the user's motivation, ability, and current situation
before deciding when and how to present a prompt.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trigger – Contextual Reminder</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        #reminder {
            margin-top: 16px;
            padding: 14px;
            background: #fff4d8;
            border-radius: 6px;
        }

        [hidden] {
            display: none !important;
        }
    </style>
</head>
<body>
<h1>Task reminder</h1>
<div class="card">
    <p>You have a task that can be completed now.</p>
    <button id="showReminder" type="button">Remind me to review my tasks</button>

    <div id="reminder" hidden aria-live="polite">
        <strong>Reminder</strong>
        <p>Take a moment to review your outstanding tasks and decide what to work on next.</p>
        <button id="complete" type="button">Review completed</button>
        <button id="dismiss" type="button">Dismiss</button>
    </div>

    <p id="status" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#showReminder").on("click", function () {
        $("#reminder").prop("hidden", false);
        $("#status").text("");
    });

    $("#complete").on("click", function () {
        $("#reminder").prop("hidden", true);
        $("#status").text("Task review completed.");
    });

    $("#dismiss").on("click", function () {
        $("#reminder").prop("hidden", true);
        $("#status").text("Reminder dismissed.");
    });
</script>
</body>
</html>
```

### Simulation

**Rationale or Context:** Simulation allows users to explore how different inputs and actions affect an outcome. By
representing cause-and-effect relationships in an interactive environment, a system gives users an opportunity to
experiment and observe results without immediately experiencing real-world consequences. Simulations can also help users
rehearse behaviors and understand situations that would otherwise be difficult, costly, or intimidating to experience
directly.

**Problem:** Users may struggle to understand the consequences of their choices when outcomes are delayed, complex, or
difficult to imagine. Explanations alone may not communicate the relationship between an input and its resulting impact
clearly enough for users to make informed decisions.

**Solution:** Provide an interactive representation of the relevant system, allowing users to change inputs and observe
corresponding outputs. Make the relationship between cause and effect visible and immediate. Simulations can model a
specific calculation, represent an environment, or recreate a context in which users can practice a behavior. Clearly
communicate the assumptions and limitations behind simulated results, especially when they represent estimates rather
than guaranteed outcomes.

**Usage:** Use when users need to explore alternatives, understand cause-and-effect relationships, or practice actions
in a safe environment. Simulations are particularly useful for financial planning, configuration tools, training, and
decision support. Use a sufficiently accurate model for the intended purpose and distinguish simulated results from
real-world outcomes.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Simulation – Savings Calculator</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        label {
            display: block;
            margin: 18px 0 8px;
        }

        input {
            width: 100%;
        }

        .result {
            margin-top: 20px;
            padding: 16px;
            background: #eef6ff;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<h1>Savings simulation</h1>
<div class="card">
    <p>Adjust the monthly contribution and duration to see how they affect your estimated savings.</p>

    <label for="contribution">
        Monthly contribution: <strong id="contributionValue">100</strong>
    </label>
    <input id="contribution" type="range" min="10" max="1000" step="10" value="100">

    <label for="months">
        Duration: <strong id="monthsValue">12</strong> months
    </label>
    <input id="months" type="range" min="1" max="60" value="12">

    <div class="result" aria-live="polite">
        <p>Total contributed: <strong id="totalContributed">$1,200</strong></p>
        <p>Estimated balance: <strong id="balance">$1,200</strong></p>
    </div>
    <p><small>This simplified simulation assumes no interest, fees, or withdrawals.</small></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const currency = new Intl.NumberFormat("en-US", {
        style: "currency",
        currency: "USD",
        maximumFractionDigits: 2
    });

    function simulate() {
        const contribution = Number($("#contribution").val());
        const months = Number($("#months").val());

        // This model assumes a constant contribution and no interest.
        const total = contribution * months;

        $("#contributionValue").text(contribution);
        $("#monthsValue").text(months);
        $("#totalContributed").text(currency.format(total));
        $("#balance").text(currency.format(total));
    }

    $("#contribution, #months").on("input", simulate);

    simulate();
</script>
</body>
</html>
```

### Fresh Start Effect

**Rationale or Context:** The Fresh Start Effect describes the increased motivation people can experience at the
beginning of a new time period. Temporal landmarks, such as the start of a week, month, or year, can create a
psychological separation between past behavior and future goals. This separation encourages people to think about their
longer-term aspirations and treat a new period as an opportunity to make a change.

**Problem:** Users may struggle to pursue goals because previous setbacks reduce their motivation or make behavior
change feel difficult. Without a meaningful opportunity to reconsider their intentions, they may continue existing
habits instead of taking action toward a new goal.

**Solution:** Present temporal landmarks as opportunities to establish or renew goals. Use the beginning of a new period
to encourage users to reflect on previous efforts and define achievable next steps. When relevant, use previous attempts
as a reference point for improvement. Keep the required action simple and consider that the motivational effect of a
fresh start may diminish over time.

**Usage:** Use when users have the ability to pursue a goal but need additional motivation to begin or resume their
efforts. Suitable moments include the start of a new day, week, month, year, semester, or another meaningful milestone.
Combine the fresh-start opportunity with a clear and achievable action rather than relying on the time marker alone.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fresh Start Effect – New Goal</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        input {
            padding: 10px;
            width: min(100%, 360px);
            box-sizing: border-box;
        }

        button {
            display: block;
            margin-top: 12px;
            padding: 10px 14px;
            cursor: pointer;
        }

        #goalDisplay {
            margin-top: 18px;
            padding: 14px;
            background: #eef6ff;
            border-radius: 6px;
        }

        [hidden] {
            display: none !important;
        }
    </style>
</head>
<body>
<h1>A fresh start</h1>
<div class="card">
    <p>A new week is an opportunity to set a goal and begin again.</p>

    <form id="goalForm">
        <label for="goal">What would you like to achieve this week?</label>
        <p>
            <input id="goal" type="text" maxlength="120"
                   placeholder="e.g. Exercise three times" required>
        </p>
        <button type="submit">Set my weekly goal</button>
    </form>

    <div id="goalDisplay" hidden aria-live="polite">
        <strong>Your new weekly goal</strong>
        <p id="goalText"></p>
        <button id="newGoal" type="button">Start with a different goal</button>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#goalForm").on("submit", function (event) {
        event.preventDefault();

        const goal = $("#goal").val().trim();

        if (!goal) {
            $("#goal").trigger("focus");
            return;
        }

        $("#goalText").text(goal);
        $("#goalDisplay").prop("hidden", false);
        $("#goalForm").prop("hidden", true);
    });

    $("#newGoal").on("click", function () {
        $("#goalForm").prop("hidden", false);
        $("#goalDisplay").prop("hidden", true);
        $("#goal").val("").trigger("focus");
    });
</script>
</body>
</html>
```
