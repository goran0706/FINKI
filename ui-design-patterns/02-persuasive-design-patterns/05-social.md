# Social

Social patterns use social relationships, group behavior, identity, and interpersonal influence to shape how people
interact with digital products. They can encourage participation, cooperation, trust, and behavior change by drawing on
the way people perceive themselves and others.

## 1. Social biases

### Authority Bias

**Rationale or Context:** Authority Bias describes the tendency to attribute greater credibility and accuracy to people
perceived as authorities. People often rely on recognized expertise, professional titles, credentials, or other symbols
of authority when evaluating information, particularly in unfamiliar or complex situations. This can simplify
decision-making, but it can also lead people to accept inaccurate claims without sufficient scrutiny.

**Problem:** Users may have difficulty evaluating the credibility of information, products, or services, especially when
they lack expertise in the subject. Without recognizable indicators of trustworthiness, they may hesitate to make
decisions or overlook genuinely reliable information.

**Solution:** Present relevant and verifiable credentials, qualifications, certifications, expert endorsements, and
professional affiliations. Associate information with people whose expertise is directly relevant to the subject. Make
the source and scope of the authority clear, and provide supporting evidence so users can evaluate claims independently.

**Usage:** Use when expert knowledge or recognized professional credibility can help users understand complex subjects
or evaluate products and services. Display genuine credentials and endorsements that are relevant to the decision. Do
not fabricate authority, exaggerate qualifications, or use irrelevant titles and symbols to imply expertise.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Authority Bias</title>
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

        .credential {
            background: #eef6ff;
            padding: 14px;
            border-radius: 6px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Expert recommendation</h1>
<div class="card">
    <div class="credential">
        <h2>Dr. Alex Morgan</h2>
        <p>Certified cybersecurity professional</p>
        <p>Specialization: Application security and threat modeling</p>
        <p>Recommendation: Enable multi-factor authentication on accounts that support it.</p>
        <small>Demonstration profile — credentials are fictional.</small>
    </div>
    <button id="details" type="button">Why this recommendation?</button>
    <p id="explanation" hidden>
        The recommendation is associated with a professional whose stated
        specialization is directly relevant to the subject.
    </p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#details").on("click", function () {
        $("#explanation").prop("hidden", false);
    });
</script>
</body>
</html>
```

### Liking

**Rationale or Context:** The Liking principle describes the tendency to be more receptive to people and organizations
we like. Similarity, familiarity, positive interactions, compliments, cooperation, and attractive presentation can all
contribute to liking. People are often more willing to trust recommendations or accept requests from individuals with
whom they feel a positive connection.

**Problem:** Users may be reluctant to engage with unfamiliar people, brands, or products. Even when an offering is
valuable, a lack of familiarity or personal connection can make communication less persuasive and reduce willingness to
participate.

**Solution:** Establish genuine connections through shared interests, relatable experiences, positive communication, and
opportunities for cooperation. Use authentic testimonials and recommendations from people who are relevant and relatable
to the intended audience. Maintain a consistent and approachable presentation without manufacturing personal
relationships.

**Usage:** Use when familiarity, shared interests, or positive associations can improve communication and encourage
participation. Relevant applications include community platforms, recommendations, testimonials, and brand
communication. Avoid artificial familiarity, excessive flattery, misleading endorsements, or personalization that makes
users feel monitored.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liking</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            margin-top: 12px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        .tag {
            display: inline-block;
            background: #eef2ff;
            padding: 5px 9px;
            border-radius: 12px;
            margin: 3px;
        }
    </style>
</head>
<body>
<h1>People with similar interests</h1>
<p>Select an interest to discover community members who share it.</p>

<button data-interest="design">Design</button>
<button data-interest="programming">Programming</button>
<button data-interest="security">Security</button>

<div id="results" aria-live="polite"></div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const members = [
        {name: "Alex", interests: ["design", "programming"]},
        {name: "Sam", interests: ["security", "programming"]},
        {name: "Jordan", interests: ["design", "security"]}
    ];

    $("button[data-interest]").on("click", function () {
        const interest = $(this).data("interest");
        const matching = members.filter(member =>
                member.interests.includes(interest)
        );

        const $results = $("#results").empty();

        matching.forEach(member => {
            const $card = $("<div>").addClass("card");
            $("<h2>").text(member.name).appendTo($card);

            member.interests.forEach(item => {
                $("<span>").addClass("tag").text(item).appendTo($card);
            });

            $results.append($card);
        });
    });
</script>
</body>
</html>
```

### Retaliation

**Rationale or Context:** Retaliation, also described as revenge or negative reciprocity, reflects the tendency to
respond to another person's actions in kind. In social interactions, people may feel motivated to return a negative
action or restore a perceived balance. In digital environments, this mechanism can also be used in playful competition,
where one user's action creates an opportunity for another user to respond.

**Problem:** Users may lack a reason to return to an interaction after another person has challenged, defeated, or
affected them. In competitive environments, a one-sided outcome can end participation if there is no opportunity to
respond.

**Solution:** Create controlled opportunities for users to respond to actions that affect them. For example, a game can
allow users to challenge an opponent again, reclaim a position, or respond to a competitive action. Keep the interaction
bounded by clear rules and provide mechanisms to prevent harassment or escalating conflicts.

**Usage:** Use when reciprocal competitive actions can encourage playful engagement or help maintain participation. It
may also be relevant to community moderation when responses help enforce shared standards. Avoid designs that encourage
harassment, hostility, personal attacks, or destructive cycles of retaliation.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Retaliation</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Friendly challenge</h1>
<div class="card">
    <p>Your opponent challenged you and won the last round.</p>
    <p id="score">Your wins: 0 | Opponent wins: 1</p>
    <button id="challenge" type="button">Challenge opponent again</button>
    <p id="result" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let playerWins = 0;
    let opponentWins = 1;

    $("#challenge").on("click", function () {
        // A deterministic demonstration of a response round.
        playerWins++;

        $("#score").text(
                `Your wins: ${playerWins} | Opponent wins: ${opponentWins}`
        );

        $("#result").text(
                "You won the rematch. Your opponent can challenge you again."
        );

        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Role Playing

**Rationale or Context:** Role Playing uses the psychological effects of adopting a particular identity, responsibility,
or point of view. When people assume a role, they may begin to think and behave in ways that are consistent with its
expectations. A role can also provide a framework for understanding responsibilities, practicing unfamiliar behaviors,
and exploring different perspectives.

**Problem:** Users may not understand how to behave in a particular environment or may find it difficult to consider a
perspective different from their own. Without clear expectations, participation can become inconsistent, and users may
struggle to understand their responsibilities.

**Solution:** Give users meaningful roles with clearly defined responsibilities, objectives, and behavioral
expectations. Use role-based scenarios to let users practice decisions or explore different perspectives. In
communities, roles can establish participation guidelines and help users understand how they contribute to the group.

**Usage:** Use when users need to understand responsibilities, practice unfamiliar situations, or participate in a
structured community. Role-based simulations can support education, training, collaboration, and interactive
experiences. Ensure that assigned roles are understandable and do not encourage harmful behavior or impose misleading
expectations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Role Playing</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
            margin: 4px;
        }

        #scenario {
            margin-top: 16px;
            padding: 14px;
            background: #f2f5fa;
        }
    </style>
</head>
<body>
<h1>Team scenario</h1>
<p>Choose a role to explore its responsibilities.</p>

<button data-role="developer">Developer</button>
<button data-role="reviewer">Code reviewer</button>
<button data-role="manager">Project manager</button>

<div id="scenario" aria-live="polite">
    Select a role to begin.
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const roles = {
        developer: {
            title: "Developer",
            task: "Implement the assigned feature and provide automated tests."
        },
        reviewer: {
            title: "Code reviewer",
            task: "Review the implementation for correctness, maintainability, and security."
        },
        manager: {
            title: "Project manager",
            task: "Coordinate the work, clarify priorities, and communicate progress."
        }
    };

    $("button[data-role]").on("click", function () {
        const role = roles[$(this).data("role")];

        $("#scenario").empty()
                .append($("<h2>").text(role.title))
                .append($("<p>").text(role.task));
    });
</script>
</body>
</html>
```

### Self-Expression

**Rationale or Context:** Self-Expression describes the human motivation to communicate personality, opinions, feelings,
interests, and affiliations. People use digital products not only to complete tasks but also to present aspects of their
identity to others. Customization, user-generated content, comments, reactions, and personal profiles provide
opportunities for this expression.

**Problem:** Users may feel that a product offers no meaningful way to represent their identity, communicate their
opinions, or create something personal. When all users have identical profiles and interactions, opportunities for
personal expression and individual contribution are limited.

**Solution:** Provide features that let users customize their experience and communicate their identity. Examples
include profile settings, themes, avatars, personal content, comments, reactions, and sharing. Allow users to control
what they express and with whom they share it, while providing appropriate privacy and moderation controls.

**Usage:** Use when personal identity, creativity, opinions, or affiliations are relevant to the product experience.
Suitable applications include social platforms, communities, creative tools, and personalized profiles. Avoid forcing
users to disclose personal information or making unnecessary self-expression a requirement for using the product.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Self-Expression</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .profile {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        .avatar {
            font-size: 48px;
        }

        button, input, textarea {
            padding: 10px;
            margin: 5px 0;
        }

        textarea {
            width: 100%;
            box-sizing: border-box;
            min-height: 80px;
        }

        .preview {
            margin-top: 16px;
            padding: 14px;
            background: #f2f5fa;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<h1>Create your profile</h1>

<div class="profile">
    <label for="name">Display name</label><br>
    <input id="name" value="Alex"><br>

    <label for="avatar">Choose an avatar</label><br>
    <select id="avatar">
        <option>😀</option>
        <option>🎨</option>
        <option>🚀</option>
        <option>🌱</option>
    </select><br>

    <label for="bio">About me</label>
    <textarea id="bio" maxlength="160">I enjoy learning and creating.</textarea>

    <button id="update" type="button">Update profile</button>

    <div class="preview" aria-live="polite">
        <div id="previewAvatar" class="avatar">😀</div>
        <h2 id="previewName">Alex</h2>
        <p id="previewBio">I enjoy learning and creating.</p>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#update").on("click", function () {
        const name = $("#name").val().trim() || "Anonymous";

        $("#previewAvatar").text($("#avatar").val());
        $("#previewName").text(name);
        $("#previewBio").text($("#bio").val());
    });
</script>
</body>
</html>
```

### Reciprocation

**Rationale or Context:** Reciprocation describes the social expectation that people should return favors, gifts, or
helpful actions they have received. When someone provides value, the recipient may feel motivated or socially obligated
to respond in kind. In digital products, this can occur when a platform provides useful resources, assistance, or
benefits before asking users to contribute or participate.

**Problem:** Users may be reluctant to contribute, participate, or support a product when they have not yet experienced
its value. Asking for commitment too early can create resistance, particularly when users do not understand what they
receive in return.

**Solution:** Provide something genuinely useful before requesting a contribution or commitment. This can include free
resources, helpful recommendations, assistance, or benefits provided by other users. Make any subsequent request
transparent and optional where possible, allowing users to decide whether they want to reciprocate.

**Usage:** Use when an initial act of generosity can establish goodwill and encourage participation. Examples include
providing free educational content before inviting users to contribute, or offering useful community resources before
asking users to share their knowledge. Do not disguise commercial requests as gifts or make users feel coerced into
returning a favor.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reciprocation</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        #contribution {
            margin-top: 16px;
            padding: 14px;
            background: #eef6ff;
        }
    </style>
</head>
<body>
<h1>Free learning resource</h1>
<div class="card">
    <p>Download this free introductory guide to software testing.</p>
    <button id="download" type="button">Get the free guide</button>

    <div id="contribution" hidden>
        <p>The guide is yours. Would you like to contribute a useful resource to the community?</p>
        <button id="share" type="button">Share a resource</button>
        <button id="skip" type="button">Maybe later</button>
    </div>

    <p id="status" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#download").on("click", function () {
        $("#contribution").prop("hidden", false);
        $("#status").text("Your free guide is ready.");
    });

    $("#share").on("click", function () {
        $("#status").text("Thank you for contributing to the community.");
        $("#contribution").prop("hidden", true);
    });

    $("#skip").on("click", function () {
        $("#status").text("No contribution is required. Enjoy the guide.");
        $("#contribution").prop("hidden", true);
    });
</script>
</body>
</html>
```

### Social Proof

**Rationale or Context:** Social Proof describes the tendency to use other people's behavior as evidence of what is
appropriate or desirable, particularly in unfamiliar situations. When users are uncertain, they may look at the choices,
opinions, or actions of people similar to themselves to help determine what to do. Social Proof can reduce uncertainty
and make unfamiliar decisions easier.

**Problem:** Users may hesitate to make decisions when they lack sufficient information or are uncertain about the
quality of an offering. Without evidence that others have used or approved a product, service, or action, they may
perceive greater risk.

**Solution:** Present credible evidence of relevant user behavior, such as genuine reviews, ratings, testimonials,
participation counts, or commonly selected options. Highlight behavior that is meaningful to the decision being made
and, where possible, show evidence from users with similar needs or circumstances. Keep the information accurate,
current, and verifiable.

**Usage:** Use when evidence of other people's experiences or choices can help users evaluate an unfamiliar product,
service, or decision. Examples include customer reviews, community participation indicators, and popularity information.
Do not fabricate reviews, inflate usage statistics, or imply that popularity guarantees quality or suitability.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Social Proof</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        .rating {
            font-size: 24px;
        }
    </style>
</head>
<body>
<h1>Course reviews</h1>

<div class="card">
    <h2>Introduction to Web Development</h2>
    <p class="rating">★★★★★ <strong>4.8 / 5</strong></p>
    <p>Based on 128 verified learner reviews.</p>
    <p>Most reviewers rated the practical exercises as useful.</p>
    <button id="reviews" type="button">Read learner feedback</button>
    <div id="feedback" hidden aria-live="polite">
        <blockquote>"The exercises helped me understand the fundamentals."</blockquote>
        <blockquote>"Clear explanations and useful examples."</blockquote>
    </div>
    <small>Illustrative review data for this demonstration.</small>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#reviews").on("click", function () {
        $("#feedback").prop("hidden", false);
    });
</script>
</body>
</html>
```

### Cognitive Dissonance

**Rationale or Context:** Cognitive Dissonance is the psychological discomfort that occurs when a person's beliefs,
values, attitudes, or actions conflict with one another. People are often motivated to reduce this inconsistency by
changing their behavior, adjusting their beliefs, or finding explanations that reconcile the conflict. Making a
discrepancy visible can encourage reflection and behavioral change.

**Problem:** Users may have goals or values that are inconsistent with their current behavior but may not recognize the
discrepancy. Without a clear understanding of the difference between their intentions and actions, they may have little
motivation to reconsider their habits.

**Solution:** Help users recognize meaningful differences between their stated goals and their actual behavior. Present
relevant information in a clear and respectful way, then provide practical actions that can reduce the discrepancy.
Focus on supporting reflection and informed decisions rather than creating shame or unnecessary psychological pressure.

**Usage:** Use when helping users reflect on their behavior, evaluate decisions, or align their actions with stated
goals and values. Examples include sustainability applications that compare environmental targets with current
consumption, or productivity tools that compare planned and completed work. Avoid inducing guilt or stress, especially
in situations involving vulnerable users or sensitive personal circumstances.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cognitive Dissonance</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        label {
            display: block;
            margin-top: 16px;
        }

        input {
            width: 100%;
        }

        button {
            padding: 10px 14px;
            margin-top: 16px;
            cursor: pointer;
        }

        #reflection {
            margin-top: 16px;
            padding: 14px;
            background: #fff4d8;
        }
    </style>
</head>
<body>
<h1>Compare your goal with your habits</h1>

<div class="card">
    <label for="goal">Your weekly exercise goal (hours)</label>
    <input id="goal" type="number" min="0" max="40" value="5">

    <label for="actual">Your actual exercise time (hours)</label>
    <input id="actual" type="number" min="0" max="40" value="2">

    <button id="compare" type="button">Compare</button>

    <div id="reflection" hidden aria-live="polite"></div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#compare").on("click", function () {
        const goal = Number($("#goal").val());
        const actual = Number($("#actual").val());

        if (goal < 0 || actual < 0 || goal > 40 || actual > 40) {
            $("#reflection").text("Enter values between 0 and 40 hours.")
                    .prop("hidden", false);
            return;
        }

        const difference = goal - actual;
        let message;

        if (difference > 0) {
            message = `You planned ${goal} hours but completed ${actual}. ` +
                    `Consider one manageable step toward your goal next week.`;
        } else {
            message = "Your reported activity meets or exceeds your stated goal.";
        }

        $("#reflection").text(message).prop("hidden", false);
    });
</script>
</body>
</html>
```

### Positive Mimicry

**Rationale or Context:** Positive Mimicry, also known as mirroring or the Chameleon Effect, describes the tendency to
unconsciously imitate the behavior, expressions, or communication styles of others. Observing and adopting behaviors
from peers can help people learn unfamiliar actions, establish rapport, and develop a sense of similarity. In digital
products, visible examples of constructive behavior can make those behaviors easier to understand and adopt.

**Problem:** Users may be uncertain about how to behave in a new environment or how to perform an unfamiliar activity.
Without examples, they may struggle to identify appropriate behavior or feel disconnected from other participants.

**Solution:** Provide examples of positive and relevant user behavior that others can observe and learn from. This can
include demonstrations, shared workflows, community contributions, and examples of successful participation. Make
constructive behavior visible without forcing users to imitate others or presenting one approach as universally
appropriate.

**Usage:** Use when users can benefit from observing peers, learning by example, or adopting constructive interaction
patterns. Suitable applications include onboarding, collaborative platforms, educational products, and online
communities. Avoid excessive imitation or copying that feels artificial, intrusive, or inconsistent with individual
needs.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Positive Mimicry</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            margin-top: 12px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Learn from community examples</h1>

<div class="card">
    <h2>Example contribution</h2>
    <p>Alex shares a solution and explains the reasoning behind it.</p>
    <p><strong>Constructive behavior:</strong> Include an explanation and help others understand the solution.</p>
    <button id="adopt" type="button">Use this contribution format</button>
</div>

<div class="card">
    <h2>Your contribution</h2>
    <textarea id="contribution" rows="4" style="width:100%;box-sizing:border-box"
              placeholder="Write your contribution..."></textarea>
    <p id="hint" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#adopt").on("click", function () {
        $("#contribution").val(
                "Solution:\n\nReasoning:\n\nAdditional details:"
        );

        $("#hint").text("You are using the example's structured format.");
    });
</script>
</body>
</html>
```

### Commitment & Consistency

**Rationale or Context:** Commitment & Consistency describes the tendency to act in ways that align with previous
statements, decisions, and commitments. People generally prefer to appear consistent with their expressed beliefs and
actions. Once someone makes a voluntary commitment, they may become more motivated to follow through with related
behavior.

**Problem:** Users may express an intention to achieve a goal but fail to translate that intention into action. Large or
demanding commitments can also discourage participation when users are not yet confident that they can follow through.

**Solution:** Encourage users to make small, voluntary commitments that are easy to complete and consistent with their
intentions. Allow users to define goals, select preferences, or establish manageable routines. Provide feedback that
helps them track their progress and review or revise commitments when circumstances change.

**Usage:** Use when helping users establish habits, pursue goals, or maintain consistent participation. Start with
realistic commitments and allow users to decide what they are willing to undertake. Avoid misleading users into making
commitments or making it unnecessarily difficult to change or withdraw them.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Commitment and Consistency</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }

        #commitment {
            margin-top: 16px;
            background: #eef6ff;
            padding: 14px;
        }
    </style>
</head>
<body>
<h1>Set a learning commitment</h1>

<div class="card">
    <p>How much time would you like to spend learning each day?</p>

    <label><input type="radio" name="goal" value="10"> 10 minutes</label><br>
    <label><input type="radio" name="goal" value="20"> 20 minutes</label><br>
    <label><input type="radio" name="goal" value="30"> 30 minutes</label><br>

    <button id="commit" type="button">Commit to this goal</button>

    <div id="commitment" hidden aria-live="polite"></div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#commit").on("click", function () {
        const goal = $("input[name='goal']:checked").val();

        if (!goal) {
            $("#commitment").text("Choose a daily goal first.")
                    .prop("hidden", false);
            return;
        }

        $("#commitment")
                .text(`You committed to learning for ${goal} minutes each day.`)
                .prop("hidden", false);
    });
</script>
</body>
</html>
```

### Reputation

**Rationale or Context:** Reputation is the collective perception of a person's or organization's reliability,
expertise, behavior, and contributions. People often adjust their actions based on how they believe others perceive
them. In digital communities, reputation can be influenced by reviews, ratings, contribution history, endorsements, and
other visible indicators of trustworthiness.

**Problem:** Users may find it difficult to evaluate the reliability of other participants or the quality of their
contributions. Without meaningful indicators of reputation, it can be harder to establish trust, recognize valuable
contributions, or distinguish reliable information from low-quality content.

**Solution:** Make relevant and verifiable indicators of user or organization reputation visible. Examples include
contribution history, helpfulness ratings, verified reviews, completed transactions, and community recognition. Explain
how reputation is earned and ensure that indicators reflect meaningful behavior rather than superficial activity alone.

**Usage:** Use when trust and credibility influence interactions between users or decisions about products and services.
Suitable applications include marketplaces, review platforms, professional communities, and collaborative systems. Avoid
arbitrary scoring systems, misleading reputation claims, or mechanisms that unfairly prevent new users from
participating.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reputation</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        .badge {
            display: inline-block;
            padding: 6px 10px;
            background: #eef6ff;
            border-radius: 6px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Community contributor</h1>

<div class="card">
    <h2>Jordan Lee</h2>
    <p class="badge">Trusted contributor</p>
    <p>Helpful answers: <strong id="answers">24</strong></p>
    <p>Community endorsements: <strong id="endorsements">8</strong></p>
    <button id="endorse" type="button">Mark an answer as helpful</button>
    <p id="status" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let answers = 24;
    let endorsements = 8;

    $("#endorse").on("click", function () {
        answers++;
        endorsements++;

        $("#answers").text(answers);
        $("#endorsements").text(endorsements);
        $("#status").text("Your feedback has been recorded.");
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

### Halo Effect

**Rationale or Context:** The Halo Effect is a cognitive bias in which an overall impression of a person, product, or
organization influences judgments about its individual characteristics. A positive impression in one area can lead
people to assume that other qualities are also positive, even when those qualities have not been independently
evaluated. First impressions and visual presentation can therefore influence perceptions of usability, reliability, and
quality.

**Problem:** Users often form impressions before they have evaluated every aspect of a product or service. A poor first
impression can reduce confidence, while an attractive or polished presentation can lead users to assume that unrelated
qualities are also better than they actually are.

**Solution:** Create a coherent and positive first experience through clear visual design, consistent interactions,
reliable functionality, and professional presentation. Ensure that the quality of the actual product supports the
impression created by its presentation. Do not use attractive design to conceal defects or imply capabilities that do
not exist.

**Usage:** Use when the initial experience and overall presentation influence how users perceive a product or
organization. Pay particular attention to visual consistency, usability, reliability, and the quality of the first
interaction. Treat positive impressions as a complement to substantive quality, not as a substitute for it.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Halo Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .product {
            border: 1px solid #ddd;
            border-radius: 12px;
            overflow: hidden;
        }

        .hero {
            background: #253858;
            color: white;
            padding: 28px;
        }

        .content {
            padding: 20px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Product presentation</h1>

<div class="product">
    <div class="hero">
        <h2>Focus Workspace</h2>
        <p>A simple environment for organizing your tasks.</p>
    </div>
    <div class="content">
        <p>Organize tasks, set priorities, and review progress in one place.</p>
        <button id="details" type="button">Explore features</button>
        <div id="features" hidden>
            <ul>
                <li>Task organization</li>
                <li>Priority management</li>
                <li>Progress overview</li>
            </ul>
        </div>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#details").on("click", function () {
        $("#features").prop("hidden", false);
    });
</script>
</body>
</html>
```

### Nostalgia Effect

**Rationale or Context:** The Nostalgia Effect describes the emotional response associated with remembering meaningful
experiences from the past. Nostalgic memories can strengthen feelings of identity, belonging, and social connection.
They can also influence present decisions by emphasizing positive memories and emotional associations with previous
experiences.

**Problem:** Users may feel disconnected from a product, community, or activity when it lacks continuity with their
previous experiences. Important shared memories and past achievements may also become difficult to revisit, reducing
opportunities for emotional engagement.

**Solution:** Provide ways to revisit meaningful past experiences, achievements, milestones, and shared memories. This
can include historical activity summaries, anniversary reminders, archived content, and retrospective views. Use
familiar visual elements or references when they are relevant to the audience, while respecting the context and meaning
of those memories.

**Usage:** Use when past experiences and emotional connections can strengthen engagement or community belonging.
Examples include personal memory collections, year-in-review features, anniversary experiences, and historical activity
feeds. Avoid exploiting sensitive memories or assuming that all users associate the past with positive experiences.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nostalgia Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .memory {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            margin-top: 12px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>From your archive</h1>

<p>Revisit a previous milestone from your activity history.</p>

<button id="showMemory" type="button">Show a memory</button>

<div id="memory" class="memory" hidden aria-live="polite">
    <h2>One year ago</h2>
    <p>You completed your first programming project.</p>
    <p>Achievement unlocked: First Project</p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#showMemory").on("click", function () {
        $("#memory").prop("hidden", false);
    });
</script>
</body>
</html>
```

### Competition

**Rationale or Context:** Competition uses the human motivation to compare performance and achieve outcomes that others
cannot simultaneously attain. When people share an environment with common objectives, competition can encourage effort,
engagement, and self-improvement. The competitive element itself can be motivating, even without additional rewards.

**Problem:** Users may lack motivation to improve their performance or participate consistently when there is no visible
benchmark or challenge. Individual progress can also feel less meaningful when users have no way to compare their
achievements with others.

**Solution:** Introduce clear competitive objectives and provide ways for users to compare performance. Leaderboards,
rankings, timed challenges, and shared competitions can make progress visible and encourage participation. Ensure that
competition is fair, that the rules are understandable, and that users can focus on personal improvement rather than
only outperforming others.

**Usage:** Use when competition is relevant to the activity and can motivate users to improve or participate. Suitable
applications include games, learning platforms, fitness challenges, and team activities. Avoid excessive competition,
unfair comparisons, or systems that discourage beginners and users with different abilities.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Competition</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        li {
            padding: 8px;
        }

        .current {
            background: #eef6ff;
            font-weight: bold;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Weekly challenge</h1>

<div class="card">
    <p>Earn points by completing learning exercises.</p>
    <ol id="leaderboard">
        <li data-score="120">Alex — 120 points</li>
        <li data-score="100" class="current">You — 100 points</li>
        <li data-score="80">Jordan — 80 points</li>
    </ol>
    <button id="complete" type="button">Complete an exercise (+25)</button>
    <p id="status" aria-live="polite"></p>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let scores = [
        {name: "Alex", points: 120},
        {name: "You", points: 100},
        {name: "Jordan", points: 80}
    ];

    function render() {
        scores.sort((a, b) => b.points - a.points);

        const $list = $("#leaderboard").empty();

        scores.forEach(player => {
            const $item = $("<li>").text(
                    `${player.name} — ${player.points} points`
            );

            if (player.name === "You") {
                $item.addClass("current");
            }

            $list.append($item);
        });
    }

    $("#complete").on("click", function () {
        scores.find(player => player.name === "You").points += 25;
        render();
        $("#status").text("Your score has increased.");
    });

    render();
</script>
</body>
</html>
```

### Autonomy

**Rationale or Context:** Autonomy describes the desire to feel in control of one's actions and decisions. People
generally respond more positively to experiences that allow them to choose how to proceed, customize their environment,
and influence outcomes. A sense of autonomy can improve satisfaction and reduce the feeling of being trapped in a
process.

**Problem:** Users may become frustrated when a product imposes rigid workflows, prevents them from changing decisions,
or offers no control over how they interact with the system. Long and inflexible processes can make users feel that they
have lost control.

**Solution:** Provide meaningful choices, customization options, and control over interactions. Allow users to change
preferences, navigate between steps, cancel unwanted actions, and recover from mistakes through undo or redo. Keep
interactions responsive and make the consequences of decisions understandable.

**Usage:** Use when users need flexibility and control over their experience. Relevant applications include settings,
multi-step processes, editing tools, and personalized interfaces. Avoid unnecessary restrictions, hidden exits, or
forced workflows that prevent users from making informed choices.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Autonomy</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        button, select {
            padding: 10px 14px;
            cursor: pointer;
        }

        #preview {
            padding: 20px;
            margin-top: 16px;
            border-radius: 8px;
        }
    </style>
</head>
<body>
<h1>Customize your workspace</h1>

<div class="card">
    <label for="theme">Choose a theme:</label>
    <select id="theme">
        <option value="light">Light</option>
        <option value="dark">Dark</option>
        <option value="blue">Blue</option>
    </select>

    <div id="preview">
        <h2>Workspace preview</h2>
        <p>Choose the appearance that works best for you.</p>
    </div>

    <button id="reset" type="button">Reset preferences</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    const themes = {
        light: {background: "#f4f4f4", color: "#222"},
        dark: {background: "#222", color: "#fff"},
        blue: {background: "#dceeff", color: "#12345a"}
    };

    function applyTheme(theme) {
        $("#preview").css(themes[theme]);
    }

    $("#theme").on("change", function () {
        applyTheme(this.value);
    });

    $("#reset").on("click", function () {
        $("#theme").val("light");
        applyTheme("light");
    });

    applyTheme("light");
</script>
</body>
</html>
```

### Status

**Rationale or Context:** Status describes a person's perceived position or standing within a group. People often care
about how their actions affect the way others see them, and they may be motivated to maintain or improve their position.
Visible recognition, achievements, roles, and contribution levels can communicate status and provide behavioral
reference points within a community.

**Problem:** Users may not recognize the value of their contributions or understand how their participation is perceived
by others. Without meaningful recognition or visible indicators of progress, they may have less motivation to contribute
or maintain participation.

**Solution:** Provide meaningful ways for users to understand and express their standing within a group. This can
include achievement levels, contribution badges, recognized roles, or visible milestones. Reward constructive behavior
and make the criteria for gaining status clear. Ensure that status reflects meaningful contributions rather than
encouraging undesirable behavior.

**Usage:** Use when recognition and group standing can motivate users to contribute, improve, or follow shared community
standards. Suitable applications include online communities, collaborative platforms, and educational systems. Avoid
status mechanisms that create unhealthy hierarchies, encourage manipulation, or penalize users unfairly.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Status</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        .badge {
            display: inline-block;
            padding: 8px 12px;
            background: #eef6ff;
            border-radius: 6px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Community status</h1>

<div class="card">
    <p>Contribution points: <strong id="points">40</strong></p>
    <p>Current level: <span id="level" class="badge">Contributor</span></p>
    <p id="nextLevel">60 points needed for the next level.</p>
    <button id="contribute" type="button">Make a helpful contribution (+10)</button>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    let points = 40;

    function updateStatus() {
        let level;
        let next;

        if (points >= 100) {
            level = "Community Expert";
            next = "You have reached the highest demonstration level.";
        } else if (points >= 60) {
            level = "Trusted Contributor";
            next = `${100 - points} points needed for the next level.`;
        } else {
            level = "Contributor";
            next = `${60 - points} points needed for the next level.`;
        }

        $("#points").text(points);
        $("#level").text(level);
        $("#nextLevel").text(next);
    }

    $("#contribute").on("click", function () {
        points += 10;
        updateStatus();
    });

    updateStatus();
</script>
</body>
</html>
```

### Noble Edge Effect

**Rationale or Context:** The Noble Edge Effect describes the tendency to perceive products and organizations more
positively when they are associated with genuine socially responsible behavior. A company's ethical, charitable, or
environmentally responsible activities can influence how people evaluate its products and services. This effect can be
particularly relevant when users have limited information about the quality of an offering.

**Problem:** Users may have difficulty distinguishing between competing products or organizations when their functional
offerings appear similar. In such situations, they may lack additional information that helps them evaluate which
organization aligns better with their values.

**Solution:** Communicate genuine social and environmental initiatives, such as charitable contributions, responsible
sourcing, sustainability efforts, or community programs. Explain what the organization actually does and provide
measurable evidence of its impact. Make the relationship between the initiative and the organization transparent, and
ensure that claims are accurate and verifiable.

**Usage:** Use when an organization's genuine social responsibility can provide meaningful information about its values
and practices. It can help users evaluate products in crowded or ambiguous markets, particularly when ethical or
environmental considerations matter to their decisions. Avoid superficial charitable claims, exaggerated impact
statements, and misleading sustainability messaging.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Noble Edge Effect</title>
    <style>
        body {
            font: 16px Arial, sans-serif;
            max-width: 620px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
        }

        .impact {
            background: #eef6ee;
            padding: 14px;
            border-radius: 6px;
        }

        button {
            padding: 10px 14px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Our community initiative</h1>

<div class="card">
    <h2>Supporting digital education</h2>
    <p>We support access to introductory programming education through a community learning initiative.</p>

    <div class="impact">
        <p>Demonstration impact figures:</p>
        <ul>
            <li>12 free workshops organized</li>
            <li>240 participants reached</li>
            <li>35 volunteer mentors involved</li>
        </ul>
    </div>

    <button id="methodology" type="button">How is impact measured?</button>
    <p id="details" hidden>
        Impact should be supported by verifiable records, clearly defined
        measurement methods, and transparent reporting.
    </p>
    <small>All figures are illustrative and do not represent a real initiative.</small>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
    $("#methodology").on("click", function () {
        $("#details").prop("hidden", false);
    });
</script>
</body>
</html>
```
