# Onboarding

Onboarding helps users acquire the knowledge, skills, and context needed to become effective with an application or
service. It covers the experience from initial access and account setup through learning the interface, reaching the
first useful outcome, and returning to the application. Effective onboarding introduces information progressively,
reduces unnecessary friction, and helps users understand how to accomplish their goals.

## Getting in

### 1. Account Registration

**Rationale or Context:** Account registration allows new users to create an identity within an application. It
establishes the information and credentials required to access personalized features and retain user-specific data.

**Problem:** Users cannot access account-dependent functionality without first establishing an account. A complicated
registration process can create unnecessary friction and discourage users from completing it.

**Solution:** Provide a registration form that requests only the information necessary to create an account. Explain the
requirements, validate the input, and communicate the result of the registration attempt.

**Usage:** Use account registration when an application requires persistent user identity, personalized data, or
controlled access. Minimize required fields and avoid requesting information that is not necessary at this stage.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Account Registration</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<form id="registration">
    <input id="name" placeholder="Full name" required>
    <input id="email" type="email" placeholder="Email" required>
    <input id="password" type="password" placeholder="Password" required>
    <button type="submit">Create account</button>
</form>

<p id="status"></p>

<script>
    $("#registration").on("submit", function (event) {
        event.preventDefault();

        $("#status").text("Registration details submitted.");
    });
</script>
</body>
</html>
```

*Implementation note: Account creation requires server-side validation, secure password handling, and persistent user
storage.*

### 2. Social Login

**Rationale or Context:** Social Login allows users to authenticate through an existing account provided by an external
identity provider. It reduces the need to create and manage another set of credentials.

**Problem:** Users may abandon registration when they are required to create another password or complete a lengthy
account setup process.

**Solution:** Offer authentication through supported identity providers using established authorization protocols. After
successful authentication, associate the verified identity with the application's user account.

**Usage:** Use social login when external identity providers can simplify account access. Clearly identify the providers
and explain what information the application requests.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Social Login</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button class="provider" data-provider="Google">Continue with Google</button>
<button class="provider" data-provider="GitHub">Continue with GitHub</button>

<p id="status"></p>

<script>
    $(".provider").on("click", function () {
        const provider = $(this).data("provider");

        $("#status").text(
                "Starting authentication with " + provider + "..."
        );

        // Redirect to the application's server-side OAuth flow.
    });
</script>
</body>
</html>
```

*Implementation note: Production social login requires an OAuth 2.0 or OpenID Connect flow, provider configuration,
callback handling, and server-side token validation. A button alone does not authenticate a user.*

### 3. Magic Login Link

**Rationale or Context:** A Magic Login Link allows users to authenticate through a temporary link sent to their
registered email address. It removes the need to enter a password during the login process.

**Problem:** Users may forget passwords or find traditional authentication inconvenient, particularly when they access
an application infrequently.

**Solution:** Request the user's email address and send a unique, time-limited authentication link. When the user opens
the link, verify its token and establish an authenticated session.

**Usage:** Use magic links for applications where passwordless access improves convenience without compromising the
required security level. Tokens should be single-use, expire appropriately, and be protected against unauthorized reuse.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Magic Login Link</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<form id="login">
    <input id="email" type="email" placeholder="Email address" required>
    <button type="submit">Send login link</button>
</form>

<p id="status"></p>

<script>
    $("#login").on("submit", function (event) {
        event.preventDefault();

        const email = $("#email").val();

        $("#status").text(
                "If an account exists for " + email +
                ", a login link will be sent."
        );

        // Send the request to the authentication server.
    });
</script>
</body>
</html>
```

*Implementation note: The server must generate and validate secure, single-use, expiring tokens and establish the
authenticated session.*

### 4. Deferred Verification

**Rationale or Context:** Deferred Verification allows users to begin using an application before completing certain
verification requirements. Verification is postponed until it becomes necessary for a particular operation or level of
access.

**Problem:** Requiring users to verify their identity or contact information immediately can interrupt onboarding and
prevent them from experiencing the application's value.

**Solution:** Allow limited access before verification and clearly indicate which actions require the outstanding
verification. Request verification when the user attempts to access a restricted feature or when a defined deadline is
reached.

**Usage:** Use deferred verification when immediate verification is not essential for initial access. Do not defer
verification when legal, security, or operational requirements demand it before access is granted.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Deferred Verification</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>You can explore the application before verifying your email.</p>

<button id="explore">Explore application</button>
<button id="restricted">Access restricted feature</button>

<p id="status"></p>

<script>
    let verified = false;

    $("#explore").on("click", function () {
        $("#status").text("Welcome! You can explore the application.");
    });

    $("#restricted").on("click", function () {
        if (!verified) {
            $("#status").text(
                    "Please verify your email before continuing."
            );
        }
    });
</script>
</body>
</html>
```

### 5. Lazy Registration

**Rationale or Context:** Lazy Registration postpones account creation until users have experienced some of the
application's functionality or reach an action that requires persistent identity.

**Problem:** Asking users to register before they understand the application's value can introduce friction and
discourage them from continuing.

**Solution:** Allow users to explore or perform permitted actions without registering. Request account creation only
when an operation requires persistent data, personalization, or an identifiable user.

**Usage:** Use lazy registration in applications where users can receive meaningful value before creating an account,
such as content platforms, tools, and services with optional persistence.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Lazy Registration</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="try">Try the feature</button>
<button id="save">Save my work</button>

<div id="registration" style="display:none">
    <h3>Create an account to save your work</h3>
    <input id="email" type="email" placeholder="Email">
    <button id="create">Continue</button>
</div>

<p id="status"></p>

<script>
    $("#try").on("click", function () {
        $("#status").text("You can use the feature without registering.");
    });

    $("#save").on("click", function () {
        $("#registration").show();
    });

    $("#create").on("click", function () {
        if ($("#email").val().trim()) {
            $("#status").text("Continue with account registration.");
        }
    });
</script>
</body>
</html>
```

### 6. Guest Access

**Rationale or Context:** Guest Access allows users to access selected application features without creating an account
or authenticating. It reduces the commitment required to begin using a service.

**Problem:** Mandatory authentication can prevent users from exploring an application or completing tasks that do not
actually require a persistent identity.

**Solution:** Provide a guest mode with a defined set of permissions and capabilities. Clearly communicate which
features are available to guests and which require an account.

**Usage:** Use guest access for product exploration, public content, demonstrations, and temporary sessions. Restrict
sensitive operations and protect guest data according to the application's security requirements.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Guest Access</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="guest">Continue as guest</button>
<button id="account">Sign in</button>

<div id="application" style="display:none">
    <h3>Welcome to the application</h3>
    <p>You are using a guest session.</p>
    <button id="restricted">Open account settings</button>
</div>

<p id="status"></p>

<script>
    $("#guest").on("click", function () {
        $("#application").show();
        $("#status").text("Guest session started.");
    });

    $("#account").on("click", function () {
        $("#status").text("Redirecting to sign-in.");
    });

    $("#restricted").on("click", function () {
        $("#status").text("Sign in to access account settings.");
    });
</script>
</body>
</html>
```

### 7. Onboarding Carousel

**Rationale or Context:** An onboarding carousel introduces users to an application's main features through a sequence
of informational slides. It presents a small amount of information at a time and allows users to navigate through the
introduction.

**Problem:** New users may not understand the application's purpose or available capabilities when they first access it.

**Solution:** Display a sequence of slides containing concise explanations, illustrations, or feature highlights.
Provide navigation controls and an option to skip the introduction.

**Usage:** Use onboarding carousels when a short visual introduction helps users understand the application. Avoid
presenting lengthy documentation as a sequence of slides or forcing users to complete the carousel before accessing the
application.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Onboarding Carousel</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div class="slide">
    <h2>Welcome</h2>
    <p>Discover what the application can do.</p>
</div>

<div class="slide" style="display:none">
    <h2>Organize</h2>
    <p>Keep your information organized.</p>
</div>

<div class="slide" style="display:none">
    <h2>Get started</h2>
    <p>Start using the application.</p>
</div>

<button id="previous" disabled>Previous</button>
<button id="next">Next</button>
<button id="skip">Skip</button>

<script>
    const slides = $(".slide");
    let current = 0;

    function showSlide() {
        slides.hide().eq(current).show();

        $("#previous").prop("disabled", current === 0);
        $("#next").text(
                current === slides.length - 1 ? "Finish" : "Next"
        );
    }

    $("#next").on("click", function () {
        if (current < slides.length - 1) {
            current++;
            showSlide();
        } else {
            slides.hide();
            $("button").hide();
            $("<p>").text("Introduction completed.").appendTo("body");
        }
    });

    $("#previous").on("click", function () {
        if (current > 0) {
            current--;
            showSlide();
        }
    });

    $("#skip").on("click", function () {
        slides.hide();
        $("button").hide();
    });

    showSlide();
</script>
</body>
</html>
```

### 8. Welcome Screen

**Rationale or Context:** A Welcome Screen is the initial screen presented to users when they enter an application or
begin a new session. It introduces the application and provides a clear starting point.

**Problem:** Users may not know where to begin or what the application expects them to do after their first access.

**Solution:** Present a welcoming introduction that communicates the application's purpose and highlights the primary
action users should take next.

**Usage:** Use welcome screens at the beginning of onboarding, after registration, or when introducing a new application
experience. Keep the message concise and make the next action clear.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Welcome Screen</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<section id="welcome">
    <h1>Welcome to the application!</h1>
    <p>Let's get you started.</p>
    <button id="start">Get started</button>
</section>

<section id="home" style="display:none">
    <h2>Your workspace</h2>
    <p>You are ready to begin.</p>
</section>

<script>
    $("#start").on("click", function () {
        $("#welcome").hide();
        $("#home").show();
    });
</script>
</body>
</html>
```

## Setting up

### 9. Personalization Form

**Rationale or Context:** A Personalization Form collects information about users' preferences, interests, or goals to
adapt the application experience to their needs.

**Problem:** A generic application experience may not be relevant to every user. Without preference information, the
application may present unsuitable content, settings, or recommendations.

**Solution:** Ask users to provide a limited set of preferences and use those values to configure relevant parts of the
application.

**Usage:** Use personalization forms during onboarding or when users first access features that benefit from individual
preferences. Keep questions relevant and allow users to update their choices later.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Personalization Form</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<form id="preferences">
    <label for="interest">Primary interest:</label>
    <select id="interest">
        <option value="development">Development</option>
        <option value="design">Design</option>
        <option value="business">Business</option>
    </select>

    <label>
        <input id="newsletter" type="checkbox">
        Receive product updates
    </label>

    <button type="submit">Save preferences</button>
</form>

<p id="status"></p>

<script>
    $("#preferences").on("submit", function (event) {
        event.preventDefault();

        const preferences = {
            interest: $("#interest").val(),
            newsletter: $("#newsletter").is(":checked")
        };

        localStorage.setItem(
                "preferences",
                JSON.stringify(preferences)
        );

        $("#status").text("Preferences saved.");
    });
</script>
</body>
</html>
```

### 10. Smart Prefill

**Rationale or Context:** Smart Prefill automatically populates input fields using information already available to the
application. It reduces repetitive data entry and helps users complete forms more quickly.

**Problem:** Users may need to enter information that the application already knows or can reliably retrieve from an
existing source.

**Solution:** Populate relevant fields using available profile data, previous submissions, contextual information, or
other trusted sources. Allow users to review and correct automatically populated values.

**Usage:** Use smart prefill in registration, checkout, profile management, and other forms where existing information
can reduce input effort. Make the source of prefilled data clear when necessary and avoid inserting unverified values as
if they were confirmed.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Smart Prefill</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="name" placeholder="Full name">
<input id="email" type="email" placeholder="Email">

<button id="prefill">Load saved information</button>

<script>
    const profile = {
        name: "Alex Morgan",
        email: "alex@example.com"
    };

    $("#prefill").on("click", function () {
        $("#name").val(profile.name);
        $("#email").val(profile.email);
    });
</script>
</body>
</html>
```

### 11. Connected Accounts

**Rationale or Context:** Connected Accounts allows users to link external services or accounts to an application. This
enables information exchange and access to capabilities provided by those services.

**Problem:** Users may need to work with information stored in external platforms, but switching between applications or
manually transferring data can be inconvenient.

**Solution:** Provide a mechanism for connecting external accounts through their supported authorization processes.
Display the connection status and allow users to manage or revoke connections.

**Usage:** Use connected accounts when integrations provide meaningful functionality, such as importing contacts,
synchronizing calendars, or accessing external storage. Request only the permissions required for the integration.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Connected Accounts</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="status">Google account: Not connected</p>

<button id="connect">Connect account</button>
<button id="disconnect" disabled>Disconnect</button>

<script>
    $("#connect").on("click", function () {
        $("#status").text("Starting account authorization...");

        // Start the provider's authorization flow.
    });

    $("#disconnect").on("click", function () {
        $("#status").text("Account disconnected.");
        $("#connect").prop("disabled", false);
        $("#disconnect").prop("disabled", true);
    });
</script>
</body>
</html>
```

*Implementation note: Real account connections require an authorization flow, secure token storage, server-side
integration, and token revocation handling.*

### 12. Data Import

**Rationale or Context:** Data Import allows users to transfer existing information from files or external sources into
an application. It reduces the effort required to populate a new system manually.

**Problem:** Users may already have relevant data stored in spreadsheets, documents, or other applications. Re-entering
that information manually is time-consuming and can introduce errors.

**Solution:** Provide an import mechanism that accepts supported data sources, validates their contents, and allows
users to review the information before completing the import.

**Usage:** Use data import during onboarding, migration, and integration workflows. Clearly communicate supported
formats, validation errors, and the consequences of importing data.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Data Import</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="file" type="file" accept=".csv">

<button id="import">Import file</button>
<p id="status"></p>

<script>
    $("#import").on("click", function () {
        const file = $("#file")[0].files[0];

        if (!file) {
            $("#status").text("Select a CSV file first.");
            return;
        }

        const reader = new FileReader();

        reader.onload = function (event) {
            const lines = event.target.result.split(/\r?\n/);

            $("#status").text(
                    "File loaded. Rows detected: " + lines.length
            );
        };

        reader.readAsText(file);
    });
</script>
</body>
</html>
```

### 13. Role-based Invite

**Rationale or Context:** Role-based Invite allows users to invite other people into an application while assigning them
an initial role. This simplifies collaboration and ensures that invited users receive an appropriate level of access.

**Problem:** Inviting users without defining their responsibilities or access level can create additional administrative
work and may result in excessive permissions.

**Solution:** Allow the inviter to specify the invitee's email address and select an appropriate role. Generate an
invitation that associates the selected role with the new user's account after acceptance.

**Usage:** Use role-based invitations in collaborative applications, team management systems, and organizational
platforms. Enforce role permissions on the server rather than relying on interface controls.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Role-based Invite</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="email" type="email" placeholder="Invitee email">

<select id="role">
    <option value="viewer">Viewer</option>
    <option value="editor">Editor</option>
    <option value="admin">Administrator</option>
</select>

<button id="invite">Send invitation</button>
<p id="status"></p>

<script>
    $("#invite").on("click", function () {
        const email = $("#email").val().trim();
        const role = $("#role").val();

        if (!email) {
            $("#status").text("Enter an email address.");
            return;
        }

        $("#status").text(
                "Invitation prepared for " + email + " as " + role + "."
        );
    });
</script>
</body>
</html>
```

### 14. Permission Priming

**Rationale or Context:** Permission Priming introduces users to permissions that an application may need before
requesting access to protected resources. It explains why a permission is required and prepares users for the
authorization prompt.

**Problem:** Unexpected permission requests can confuse users or reduce their willingness to grant access, especially
when the purpose of the request is unclear.

**Solution:** Explain the feature that requires a permission and describe how granting it enables the requested
functionality. Request the actual permission only when the user chooses to proceed.

**Usage:** Use permission priming before requesting access to device capabilities, such as location, camera, microphone,
or notifications. Request permissions contextually and only when they are needed.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Permission Priming</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Enable location access</h3>
<p>
    Location access allows the application to show nearby services.
</p>

<button id="allow">Continue</button>
<p id="status"></p>

<script>
    $("#allow").on("click", function () {
        if (!navigator.geolocation) {
            $("#status").text("Location is not supported.");
            return;
        }

        navigator.geolocation.getCurrentPosition(
                function (position) {
                    $("#status").text(
                            "Location permission granted."
                    );
                },
                function () {
                    $("#status").text(
                            "Location permission was not granted."
                    );
                }
        );
    });
</script>
</body>
</html>
```

## Finding your way

### 15. Playthrough

**Rationale or Context:** A Playthrough allows users to experience an application's functionality through an interactive
demonstration or simulated environment. It helps them understand how the application works by performing actions rather
than only reading instructions.

**Problem:** Descriptions and static documentation may not adequately explain how an application behaves or how users
should interact with its features.

**Solution:** Provide a guided, interactive environment in which users can perform representative actions and observe
the resulting behavior. Keep the experience focused on the most important interactions.

**Usage:** Use playthroughs for complex interfaces, interactive tools, and applications where learning by doing is more
effective than reading instructions. Clearly distinguish simulated actions from real operations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Playthrough</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Try the demo</h3>

<button id="create">Create item</button>
<button id="delete" disabled>Delete item</button>

<p id="status">Start by creating an item.</p>

<script>
    $("#create").on("click", function () {
        $("#status").text("Item created successfully.");
        $("#create").prop("disabled", true);
        $("#delete").prop("disabled", false);
    });

    $("#delete").on("click", function () {
        $("#status").text("Item deleted successfully.");
        $("#create").prop("disabled", false);
        $("#delete").prop("disabled", true);
    });
</script>
</body>
</html>
```

### 16. Guided Tour

**Rationale or Context:** A Guided Tour introduces users to important interface areas through a sequence of
explanations. It directs attention to relevant controls and describes their purpose.

**Problem:** New users may overlook important features or struggle to understand how different parts of an interface are
organized.

**Solution:** Highlight selected interface elements in sequence and display contextual explanations. Allow users to
navigate through the tour or exit it at any time.

**Usage:** Use guided tours when an interface contains important features that are not immediately discoverable. Keep
tours short and avoid forcing users to repeat them unnecessarily.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Guided Tour</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="dashboard">Dashboard</button>
<button id="reports">Reports</button>
<button id="settings">Settings</button>

<div id="tour">
    <p id="message"></p>
    <button id="next">Next</button>
    <button id="end">Exit tour</button>
</div>

<script>
    const steps = [
        "This is your dashboard.",
        "Open reports to view your data.",
        "Use settings to configure the application."
    ];

    let current = 0;

    function showStep() {
        $("#message").text(steps[current]);
        $("#next").text(
                current === steps.length - 1 ? "Finish" : "Next"
        );
    }

    $("#next").on("click", function () {
        if (current < steps.length - 1) {
            current++;
            showStep();
        } else {
            $("#tour").hide();
        }
    });

    $("#end").on("click", function () {
        $("#tour").hide();
    });

    showStep();
</script>
</body>
</html>
```

### 17. Walkthrough

**Rationale or Context:** A Walkthrough guides users through a specific task by presenting the actions required to
complete it. It focuses on accomplishing an objective rather than introducing the entire application.

**Problem:** Users may understand the general interface but still be uncertain about how to complete a particular
operation.

**Solution:** Present the task as a sequence of actionable steps, explaining what users need to do at each stage.
Provide relevant instructions and feedback as they progress.

**Usage:** Use walkthroughs for complex tasks, configuration procedures, and workflows that users may perform
infrequently. Keep each step focused on a specific action and provide a clear completion state.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Walkthrough</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Create a project</h3>

<div id="step">
    <p>Step 1: Enter a project name.</p>
    <input id="project" placeholder="Project name">
</div>

<button id="next">Continue</button>
<p id="status"></p>

<script>
    let current = 1;

    $("#next").on("click", function () {
        if (current === 1) {
            if (!$("#project").val().trim()) {
                $("#status").text("Enter a project name.");
                return;
            }

            $("#step").html(
                    "<p>Step 2: Review your project details.</p>" +
                    "<p>Project: " + $("<span>").text(
                            $("#project").val()
                    ).html() + "</p>"
            );

            current = 2;
            $(this).text("Finish");
            $("#status").text("");
        } else {
            $("#step").text("Project setup completed.");
            $(this).hide();
        }
    });
</script>
</body>
</html>
```

### 18. Coachmarks

**Rationale or Context:** Coachmarks are small contextual messages that highlight interface elements and explain how
users can interact with them. They provide guidance directly within the interface.

**Problem:** Users may overlook important controls or fail to understand their purpose when those controls are presented
without explanation.

**Solution:** Display a short explanatory message associated with a specific interface element. Show the message at a
relevant moment and allow users to dismiss it.

**Usage:** Use coachmarks to introduce unfamiliar controls, highlight useful functionality, or explain changes to an
existing interface. Avoid displaying too many coachmarks simultaneously.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Coachmarks</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="create">Create project</button>

<div id="coachmark">
    <p>Use this button to create a new project.</p>
    <button id="dismiss">Got it</button>
</div>

<script>
    $("#dismiss").on("click", function () {
        $("#coachmark").hide();
    });
</script>
</body>
</html>
```

### 19. Hotspot

**Rationale or Context:** A Hotspot is an interactive marker placed over an interface or visual element to indicate that
additional information or functionality is available at that location.

**Problem:** Important details may not fit directly into a screen or visual representation. Displaying all explanations
permanently can create clutter.

**Solution:** Place interactive markers at relevant locations. When users activate a marker, reveal associated
information or an available action.

**Usage:** Use hotspots in product demonstrations, interactive images, maps, diagrams, and interfaces where contextual
information is associated with specific locations.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Hotspot</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div style="position:relative; width:300px; height:150px; background:#eee;">
    <button id="hotspot" style="position:absolute; top:50px; left:120px;">
        +
    </button>
</div>

<div id="details" style="display:none">
    <p>This area contains additional information.</p>
</div>

<script>
    $("#hotspot").on("click", function () {
        $("#details").toggle();
    });
</script>
</body>
</html>
```

### 20. Inline Hints

**Rationale or Context:** Inline Hints provide short instructions or suggestions directly within the interface, close to
the element or action they describe.

**Problem:** Users may need small pieces of guidance while interacting with an application, but opening separate
documentation for every question interrupts their workflow.

**Solution:** Display concise hints near relevant controls or content. Make the information available when users need it
without overwhelming the interface.

**Usage:** Use inline hints for unfamiliar controls, optional actions, input requirements, and small usability
improvements. Keep hints brief and distinguish them from error messages or mandatory instructions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inline Hints</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<label for="title">Project title:</label>
<input id="title" placeholder="Enter a title">

<p id="hint" style="display:none">
    Use a short, descriptive project title.
</p>

<script>
    $("#title").on("focus", function () {
        $("#hint").show();
    });

    $("#title").on("blur", function () {
        $("#hint").hide();
    });
</script>
</body>
</html>
```

### 21. Onboarding Checklist

**Rationale or Context:** An Onboarding Checklist presents the important actions users should complete when starting to
use an application. It makes onboarding tasks visible and communicates progress toward becoming fully set up.

**Problem:** New users may not know which actions are necessary to configure an application or reach its most useful
features.

**Solution:** Display a list of onboarding tasks with completion indicators. Update the checklist as users complete each
task and provide direct access to the relevant actions.

**Usage:** Use onboarding checklists for account setup, workspace configuration, profile completion, and other processes
with several independent tasks. Allow users to complete tasks in a flexible order when dependencies do not require a
strict sequence.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Onboarding Checklist</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Getting started</h3>

<label><input type="checkbox" class="task"> Complete your profile</label><br>
<label><input type="checkbox" class="task"> Configure preferences</label><br>
<label><input type="checkbox" class="task"> Create your first project</label>

<p id="progress"></p>

<script>
    function updateProgress() {
        const total = $(".task").length;
        const completed = $(".task:checked").length;

        $("#progress").text(
                completed + " of " + total + " tasks completed."
        );
    }

    $(".task").on("change", updateProgress);

    updateProgress();
</script>
</body>
</html>
```

### 22. Feature Spotlight

**Rationale or Context:** Feature Spotlight draws attention to a specific application feature, often by highlighting it
and presenting a short explanation. It helps users discover functionality that may otherwise remain unnoticed.

**Problem:** Users may be unaware of useful features, especially when those features are introduced after they have
already become familiar with the application.

**Solution:** Highlight a selected feature and explain its purpose or benefit. Present the spotlight at an appropriate
moment and allow users to dismiss it.

**Usage:** Use feature spotlights to introduce new capabilities, announce interface changes, or draw attention to
important functionality. Avoid repeatedly interrupting users with promotions for features they already understand.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Feature Spotlight</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        .highlight {
            outline: 3px solid orange;
        }
    </style>
</head>
<body>
<button id="newFeature">Advanced Search</button>

<div id="spotlight">
    <h3>New feature</h3>
    <p>Use Advanced Search to refine your results.</p>
    <button id="close">Got it</button>
</div>

<script>
    $("#newFeature").addClass("highlight");

    $("#close").on("click", function () {
        $("#spotlight").hide();
        $("#newFeature").removeClass("highlight");
    });
</script>
</body>
</html>
```

## Reaching first value

### 23. Blank Slate

**Rationale or Context:** A Blank Slate is an initial interface state displayed when there is no content or data to
show. Instead of presenting an empty area, it explains the current state and helps users understand what they can do
next.

**Problem:** An empty interface may appear broken or confusing, leaving users uncertain about whether they need to
create content, configure the application, or wait for information to appear.

**Solution:** Explain why the area is empty and provide a relevant action that helps users create or discover content.

**Usage:** Use blank slates for new accounts, empty dashboards, empty lists, and other states where users have not yet
created or imported data. Make the suggested action relevant to the user's immediate goal.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Blank Slate</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div id="empty">
    <h2>No projects yet</h2>
    <p>Create your first project to get started.</p>
    <button id="create">Create project</button>
</div>

<div id="content" style="display:none">
    <h2>My first project</h2>
</div>

<script>
    $("#create").on("click", function () {
        $("#empty").hide();
        $("#content").show();
    });
</script>
</body>
</html>
```

### 24. Template Gallery

**Rationale or Context:** A Template Gallery presents predefined structures or starting points that users can select
instead of creating content from scratch. Templates demonstrate available possibilities and accelerate common tasks.

**Problem:** Starting with an empty workspace can require unnecessary effort, particularly when users are unfamiliar
with the application or when common task structures already exist.

**Solution:** Display a collection of templates with descriptions or previews. Allow users to select a template and use
it as the basis for a new item or project.

**Usage:** Use template galleries in document editors, project management applications, design tools, and other systems
where users repeatedly create similar content. Provide enough information for users to understand what each template
contains.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Template Gallery</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div class="template" data-template="Project Plan">
    <h3>Project Plan</h3>
    <p>A structured project outline.</p>
    <button class="select">Use template</button>
</div>

<div class="template" data-template="Meeting Notes">
    <h3>Meeting Notes</h3>
    <p>A template for recording meetings.</p>
    <button class="select">Use template</button>
</div>

<p id="status"></p>

<script>
    $(".select").on("click", function () {
        const name = $(this).closest(".template").data("template");

        $("#status").text("Selected template: " + name);
    });
</script>
</body>
</html>
```

### 25. Suggested Action

**Rationale or Context:** Suggested Action recommends a relevant next step based on the user's current state, activity,
or goals. It helps users progress without requiring them to determine every possible action independently.

**Problem:** Users may understand the application but still be uncertain about what to do next or which action would
provide the most immediate value.

**Solution:** Present a relevant action at an appropriate point in the user's workflow. Explain why the action is useful
and make it easy to initiate.

**Usage:** Use suggested actions in dashboards, onboarding flows, productivity applications, and other interfaces where
contextual recommendations can help users make progress. Recommendations should be relevant and should not obscure user
control.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Suggested Action</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h3>Recommended next step</h3>
<p>Complete your profile to improve your experience.</p>

<button id="action">Complete profile</button>
<p id="status"></p>

<script>
    $("#action").on("click", function () {
        $("#status").text("Opening profile settings...");
    });
</script>
</body>
</html>
```

### 26. Success State

**Rationale or Context:** A Success State communicates that an action or process has been completed successfully. It
provides confirmation and helps users understand the result of their interaction.

**Problem:** Without clear confirmation, users may be uncertain whether an operation succeeded, whether their input was
accepted, or whether they need to take additional action.

**Solution:** Display a clear success message or visual state after the application confirms that the operation has
completed. Include relevant next steps when appropriate.

**Usage:** Use success states after form submissions, account creation, purchases, configuration changes, and other
meaningful operations. Do not display success feedback before the operation has actually succeeded.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Success State</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="submit">Complete operation</button>

<div id="success" style="display:none">
    <h2>Success!</h2>
    <p>Your operation has been completed.</p>
</div>

<script>
    $("#submit").on("click", function () {
        // In production, show this only after server confirmation.
        $("#success").show();
        $(this).prop("disabled", true);
    });
</script>
</body>
</html>
```

## Coming back

### 27. Streak Counter

**Rationale or Context:** A Streak Counter displays the number of consecutive days or sessions in which a user has
completed a defined activity. It makes repeated engagement visible and can encourage users to maintain a routine.

**Problem:** Users may have difficulty recognizing their consistency or maintaining motivation when progress is not
explicitly tracked.

**Solution:** Track consecutive occurrences of a defined activity and display the current streak. Communicate how the
streak is calculated and when it resets.

**Usage:** Use streak counters in learning platforms, fitness applications, productivity tools, and other services where
regular activity is meaningful. Avoid misleading users about progress or using excessive pressure to encourage
engagement.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Streak Counter</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="streak">Current streak: 0 days</p>
<button id="complete">Complete today's activity</button>

<script>
    let streak = Number(localStorage.getItem("streak") || 0);

    function update() {
        $("#streak").text("Current streak: " + streak + " days");
    }

    $("#complete").on("click", function () {
        streak++;

        localStorage.setItem("streak", streak);
        update();

        $(this).prop("disabled", true);
    });

    update();
</script>
</body>
</html>
```

*Implementation note: This demonstration increments a local counter. A real streak system must track activity dates,
consecutive-day rules, time zones, and persistence on the server.*

### 28. Reminder Scheduler

**Rationale or Context:** A Reminder Scheduler allows users to configure reminders for future activities or events. It
helps users remember tasks that require attention at a later time.

**Problem:** Users may forget to return to an application or complete an activity at the intended time, particularly
when the task is not part of their immediate workflow.

**Solution:** Provide controls for selecting a reminder date and time, and allow users to configure or manage scheduled
reminders.

**Usage:** Use reminder schedulers for appointments, tasks, learning activities, recurring routines, and other
time-dependent actions. Respect notification preferences and provide clear controls for modifying or cancelling
reminders.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Reminder Scheduler</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<input id="reminder" type="datetime-local">
<button id="schedule">Schedule reminder</button>

<p id="status"></p>

<script>
    $("#schedule").on("click", function () {
        const value = $("#reminder").val();

        if (!value) {
            $("#status").text("Select a date and time.");
            return;
        }

        const date = new Date(value);

        if (date <= new Date()) {
            $("#status").text("Choose a future time.");
            return;
        }

        $("#status").text(
                "Reminder scheduled for " + date.toLocaleString()
        );
    });
</script>
</body>
</html>
```

*Implementation note: This example validates a reminder selection only. Reliable reminders require scheduled server-side
jobs or an appropriate notification service.*

## AI features

### 29. Suggested Prompts

**Rationale or Context:** Suggested Prompts provide users with example instructions or questions that they can submit to
an artificial intelligence feature. They demonstrate possible interactions and help users understand what the system can
do.

**Problem:** Users may not know how to formulate effective prompts or what kinds of tasks the AI feature supports.

**Solution:** Present relevant example prompts that users can select and optionally modify before submitting. Organize
suggestions around common tasks or the current application context.

**Usage:** Use suggested prompts in AI assistants, content-generation tools, and other interfaces where users interact
through natural-language instructions. Keep suggestions relevant and make it clear that users can enter their own
prompts.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Suggested Prompts</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button class="prompt">Summarize this document</button>
<button class="prompt">Explain this concept</button>
<button class="prompt">Generate a project outline</button>

<textarea id="input" placeholder="Enter your prompt"></textarea>

<button id="submit">Submit</button>
<p id="status"></p>

<script>
    $(".prompt").on("click", function () {
        $("#input").val($(this).text());
    });

    $("#submit").on("click", function () {
        const prompt = $("#input").val().trim();

        if (prompt) {
            $("#status").text("Prompt submitted: " + prompt);
        }
    });
</script>
</body>
</html>
```

### 30. Refinement Controls

**Rationale or Context:** Refinement Controls allow users to modify or improve AI-generated output through additional
instructions or predefined adjustments. They provide a structured way to iterate on a result without starting the
interaction from scratch.

**Problem:** An initial AI-generated result may not fully match the user's expectations. Rewriting the entire prompt or
starting a new request can make refinement unnecessarily difficult.

**Solution:** Provide controls for adjusting relevant output characteristics, such as tone, length, format, or level of
detail. Apply the selected refinements to the existing result.

**Usage:** Use refinement controls in AI writing, image generation, summarization, and other generative interfaces. Make
the effect of each control clear and preserve the ability to review or revert changes.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Refinement Controls</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="output">This is an example generated response.</p>

<label for="tone">Tone:</label>
<select id="tone">
    <option value="formal">Formal</option>
    <option value="casual">Casual</option>
    <option value="technical">Technical</option>
</select>

<label for="length">Length:</label>
<select id="length">
    <option value="short">Short</option>
    <option value="detailed">Detailed</option>
</select>

<button id="refine">Refine output</button>
<p id="status"></p>

<script>
    $("#refine").on("click", function () {
        const tone = $("#tone").val();
        const length = $("#length").val();

        $("#status").text(
                "Refinement requested: " + tone + ", " + length + "."
        );

        // Send the original output and refinement options to the AI service.
    });
</script>
</body>
</html>
```

*Implementation note: Actual refinement requires sending the existing output and selected instructions to an AI service
and displaying its response.*

### 31. Source Citations

**Rationale or Context:** Source Citations identify the sources of information used by an AI-generated response. They
help users inspect supporting material and understand where factual claims originated.

**Problem:** AI-generated responses may contain inaccurate or unsupported information. Without access to relevant
sources, users may struggle to verify claims or assess the reliability of the result.

**Solution:** Display references associated with generated claims or sections of a response. Provide accessible links or
source details that allow users to inspect the underlying material.

**Usage:** Use source citations in research assistants, document analysis, knowledge retrieval, and other AI
applications where traceability and verification are important. Citations should refer to actual sources used by the
system rather than being generated as decorative references.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Source Citations</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p>
    Example response:
    The application uses a relational database.
    <sup><a href="#source1">[1]</a></sup>
</p>

<h3>Sources</h3>

<ol>
    <li id="source1">
        <a href="https://www.postgresql.org/docs/"
           target="_blank" rel="noopener">
            PostgreSQL Documentation
        </a>
    </li>
</ol>

<button id="showSources">Show sources</button>

<script>
    $("ol").hide();

    $("#showSources").on("click", function () {
        $("ol").toggle();
    });
</script>
</body>
</html>
```

## Upgrades and exits

### 32. Feature Gate

**Rationale or Context:** A Feature Gate restricts access to a particular capability based on the user's subscription,
permissions, account status, or other eligibility criteria. It can communicate that a feature exists but is not
currently available to the user.

**Problem:** Applications may offer different capabilities to different user groups or subscription levels. Users need
to understand why a feature is unavailable and what conditions are required to access it.

**Solution:** Check the user's eligibility before allowing access and provide an explanation when the feature is
restricted. When appropriate, present a relevant action for obtaining access.

**Usage:** Use feature gates for subscription-based capabilities, staged releases, role-specific functionality, and
controlled feature availability. Enforce restrictions on the server as well as in the interface.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Feature Gate</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<button id="feature">Open advanced reports</button>
<p id="status"></p>

<script>
    const hasAccess = false;

    $("#feature").on("click", function () {
        if (hasAccess) {
            $("#status").text("Opening advanced reports.");
        } else {
            $("#status").text(
                    "This feature requires an eligible subscription."
            );
        }
    });
</script>
</body>
</html>
```

### 33. Paywall

**Rationale or Context:** A Paywall restricts access to content or functionality until the user completes a payment or
obtains an eligible subscription. It communicates the commercial conditions associated with accessing the protected
resource.

**Problem:** Applications may need to monetize premium content or functionality while allowing users to understand what
is included in a paid offering.

**Solution:** Display the restricted content boundary and explain the available payment or subscription options. Provide
a clear path to purchase or upgrade without misleading users about the terms.

**Usage:** Use paywalls for premium articles, subscription services, digital products, and other paid offerings. Clearly
disclose pricing, billing frequency, renewal terms, and cancellation conditions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Paywall</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h2>Premium content</h2>

<p id="content" style="display:none">
    This is the full premium article.
</p>

<div id="paywall">
    <p>Subscribe to access this content.</p>
    <p>Subscription: $10 per month</p>
    <button id="subscribe">Subscribe</button>
</div>

<script>
    $("#subscribe").on("click", function () {
        $("#paywall").hide();
        $("#content").show();

        // Production access must be granted only after payment confirmation.
    });
</script>
</body>
</html>
```

*Implementation note: This is a visual demonstration only. A production paywall requires server-side entitlement checks
and verified payment or subscription status. The client must never grant premium access merely because a button was
clicked.*

### 34. Usage Meter

**Rationale or Context:** A Usage Meter displays how much of a limited resource or allowance a user has consumed. It
helps users understand their current consumption and how much remains available.

**Problem:** Users may not know how close they are to a usage limit, which can lead to unexpected restrictions or
interruptions.

**Solution:** Display current consumption relative to the available allowance. Communicate remaining capacity and
provide relevant information when the user approaches or reaches a limit.

**Usage:** Use usage meters for API quotas, storage, AI credits, subscription allowances, and other limited resources.
Ensure that the displayed values reflect authoritative usage data.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Usage Meter</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="usage"></p>
<progress id="meter" max="100" value="0"></progress>

<script>
    const limit = 100;
    const used = 72;

    const percentage = Math.min(
            100,
            Math.round(used / limit * 100)
    );

    $("#meter").val(percentage);

    $("#usage").text(
            used + " of " + limit + " units used (" +
            percentage + "%)."
    );
</script>
</body>
</html>
```

### 35. Trial Countdown

**Rationale or Context:** A Trial Countdown displays the time remaining in a temporary trial period. It helps users
understand when the trial expires and when subscription or access conditions may change.

**Problem:** Users may be unaware of the duration of their trial or when access to trial features will end.

**Solution:** Display the remaining time based on the trial's expiration date. Communicate the consequences of
expiration and provide appropriate subscription or account-management options.

**Usage:** Use trial countdowns in applications offering time-limited access to premium functionality. Make expiration
terms clear when the trial begins and avoid misleading countdowns or artificial urgency.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Trial Countdown</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<p id="countdown"></p>

<script>
    const expiration = new Date();
    expiration.setDate(expiration.getDate() + 5);

    function updateCountdown() {
        const remaining = expiration - new Date();

        if (remaining <= 0) {
            $("#countdown").text("Your trial has expired.");
            clearInterval(timer);
            return;
        }

        const days = Math.floor(remaining / 86400000);
        const hours = Math.floor(
                (remaining % 86400000) / 3600000
        );

        $("#countdown").text(
                days + " days and " + hours + " hours remaining."
        );
    }

    const timer = setInterval(updateCountdown, 1000);

    updateCountdown();
</script>
</body>
</html>
```

*Implementation note: A real trial expiration date must come from authoritative server-side subscription data. The
browser countdown is informational and must not control access.*

### 36. Cancellation Flow

**Rationale or Context:** A Cancellation Flow guides users through the process of ending a subscription, service, or
account relationship. It communicates the consequences of cancellation and provides a clear way to complete the request.

**Problem:** Users may struggle to find cancellation controls or understand what happens after they cancel. Unclear
processes can create frustration and undermine trust.

**Solution:** Provide a straightforward cancellation process that explains relevant consequences, such as access
expiration, data retention, or billing changes. Allow users to confirm or reconsider their decision without obstructing
cancellation.

**Usage:** Use cancellation flows for subscriptions, memberships, and other ongoing services. Make cancellation
accessible and transparent, and comply with applicable consumer-protection requirements.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Cancellation Flow</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<div id="subscription">
    <p>Your subscription is active.</p>
    <button id="cancel">Cancel subscription</button>
</div>

<div id="confirmation" style="display:none">
    <p>
        Your subscription will remain active until the end
        of the current billing period.
    </p>

    <button id="confirm">Confirm cancellation</button>
    <button id="keep">Keep subscription</button>
</div>

<p id="status"></p>

<script>
    $("#cancel").on("click", function () {
        $("#confirmation").show();
    });

    $("#confirm").on("click", function () {
        $("#status").text(
                "Cancellation request submitted."
        );

        $("#subscription").hide();
        $("#confirmation").hide();

        // Submit cancellation to the subscription service.
    });

    $("#keep").on("click", function () {
        $("#confirmation").hide();
    });
</script>
</body>
</html>
```
