# Miscellaneous

This category contains patterns that do not fit into the other main categories of the UI Patterns library. It includes
patterns for shopping and encouraging users to introduce other people to a product or service.

## 1. Shopping

### Coupon

**Rationale or Context:** Coupons provide users with discounts or other promotional benefits when purchasing products or
services. They can encourage purchases, reward existing customers, and support promotional campaigns.

**Problem:** Users may be eligible for a discount but have no convenient way to apply it during checkout. Alternatively,
promotional codes may be difficult to locate, enter, or validate, creating unnecessary friction in the purchasing
process.

**Solution:** Provide a dedicated field where users can enter a coupon or promotional code. Validate the code and
communicate whether it was accepted, rejected, expired, or otherwise invalid. When a coupon is valid, apply the
corresponding discount and update the order summary to reflect the adjusted price.

**Usage:** Use coupon fields in e-commerce applications, subscription services, booking platforms, and other purchasing
workflows. Explain applicable restrictions, prevent ambiguous validation messages, and clearly display the resulting
discount before the user confirms the purchase.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Coupon</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
            max-width: 450px;
        }

        .order {
            padding: 1.5rem;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .row {
            display: flex;
            justify-content: space-between;
            margin: 0.8rem 0;
        }

        .coupon {
            display: flex;
            gap: 0.5rem;
            margin-top: 1rem;
        }

        input {
            flex: 1;
            min-width: 0;
            padding: 0.6rem;
        }

        button {
            padding: 0.6rem 1rem;
            cursor: pointer;
        }

        #status {
            font-size: 0.9rem;
        }

        .success {
            color: green;
        }

        .error {
            color: #c0392b;
        }
    </style>
</head>
<body>
<h1>Order Summary</h1>

<div class="order">
    <div class="row">
        <span>Product</span>
        <span>$100.00</span>
    </div>

    <div class="row">
        <span>Discount</span>
        <strong id="discount">$0.00</strong>
    </div>

    <hr>

    <div class="row">
        <strong>Total</strong>
        <strong id="total">$100.00</strong>
    </div>

    <div class="coupon">
        <input type="text" id="coupon" placeholder="Enter coupon code">
        <button id="apply">Apply</button>
    </div>

    <p id="status" role="status" aria-live="polite"></p>
</div>

<script>
    $(function () {
        const originalPrice = 100;
        const coupons = {
            SAVE10: 10,
            SAVE20: 20
        };

        $("#apply").on("click", function () {
            const code = $("#coupon").val().trim().toUpperCase();
            const discountPercentage = coupons[code];

            if (!discountPercentage) {
                $("#status")
                        .removeClass("success")
                        .addClass("error")
                        .text("Invalid or expired coupon code.");

                return;
            }

            const discount = originalPrice * discountPercentage / 100;
            const total = originalPrice - discount;

            $("#discount").text(`-$${discount.toFixed(2)}`);
            $("#total").text(`$${total.toFixed(2)}`);

            $("#status")
                    .removeClass("error")
                    .addClass("success")
                    .text(`${discountPercentage}% discount applied.`);
        });
    });
</script>
</body>
</html>
```

### Pricing table

**Rationale or Context:** When users need to choose between different products, subscriptions, or service plans, they
must understand what each option includes and how much it costs. A pricing table presents these alternatives together so
users can compare them without navigating between separate pages.

**Problem:** Pricing information distributed across multiple sections makes comparison difficult. Users may struggle to
identify differences between plans, understand which features are included, or determine which option best satisfies
their requirements.

**Solution:** Present available plans in a consistent layout with their prices, billing periods, and included features.
Highlight meaningful differences between options and provide a clear action for selecting or purchasing each plan. When
appropriate, visually emphasize a recommended plan without hiding the alternatives.

**Usage:** Use pricing tables for subscription services, SaaS products, membership plans, hosting services, and other
offerings with multiple pricing options. Keep feature descriptions consistent across plans, clearly communicate billing
conditions, and distinguish included features from optional paid additions.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pricing Table</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .plans {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1rem;
            max-width: 900px;
            margin: auto;
        }

        .plan {
            padding: 1.5rem;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .recommended {
            border: 2px solid #4285cc;
        }

        .price {
            font-size: 2rem;
            font-weight: bold;
        }

        .plan ul {
            padding-left: 1.2rem;
            line-height: 1.8;
        }

        button {
            width: 100%;
            padding: 0.7rem;
            cursor: pointer;
        }

        #selection {
            text-align: center;
            margin-top: 1.5rem;
        }
    </style>
</head>
<body>
<h1>Choose Your Plan</h1>

<main class="plans">
    <section class="plan">
        <h2>Basic</h2>
        <p class="price">$9</p>
        <p>per month</p>
        <ul>
            <li>5 projects</li>
            <li>Basic support</li>
            <li>10 GB storage</li>
        </ul>
        <button data-plan="Basic">Choose Basic</button>
    </section>

    <section class="plan recommended">
        <h2>Professional</h2>
        <p class="price">$19</p>
        <p>per month</p>
        <ul>
            <li>Unlimited projects</li>
            <li>Priority support</li>
            <li>100 GB storage</li>
        </ul>
        <button data-plan="Professional">Choose Professional</button>
    </section>

    <section class="plan">
        <h2>Enterprise</h2>
        <p class="price">$49</p>
        <p>per month</p>
        <ul>
            <li>Unlimited projects</li>
            <li>Dedicated support</li>
            <li>Unlimited storage</li>
        </ul>
        <button data-plan="Enterprise">Choose Enterprise</button>
    </section>
</main>

<p id="selection" role="status" aria-live="polite"></p>

<script>
    $(function () {
        $(".plan button").on("click", function () {
            const plan = $(this).data("plan");

            $("#selection").text(`${plan} plan selected.`);
        });
    });
</script>
</body>
</html>
```

### Product page

**Rationale or Context:** Users need sufficient information about a product before deciding whether to purchase it. A
product page brings together the information, images, pricing, and purchasing options required to evaluate a specific
item.

**Problem:** When product information is incomplete or distributed across multiple pages, users cannot easily evaluate
the item or determine whether it meets their requirements. Missing details about price, availability, specifications, or
variations can prevent users from making an informed decision.

**Solution:** Present the product's essential information on a dedicated page. Include its name, description, images,
price, availability, relevant specifications, and available variations. Provide a prominent purchasing action and make
important information accessible without unnecessary navigation.

**Usage:** Use product pages in e-commerce applications, online catalogs, marketplaces, and other systems that present
individual products for evaluation or purchase. Organize information according to purchasing decisions, provide accurate
availability and pricing, and ensure that product variations are clearly selectable.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Product Page</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
        }

        .product {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 2rem;
            max-width: 850px;
            margin: auto;
        }

        .gallery img {
            width: 100%;
            border-radius: 8px;
        }

        .details {
            padding: 1rem 0;
        }

        .price {
            font-size: 1.8rem;
            font-weight: bold;
        }

        select, input, button {
            padding: 0.7rem;
            margin: 0.5rem 0;
        }

        button {
            cursor: pointer;
        }

        #status {
            color: green;
        }
    </style>
</head>
<body>
<main class="product">
    <div class="gallery">
        <img src="https://picsum.photos/id/180/600/500" alt="Laptop product image">
    </div>

    <section class="details">
        <h1>Professional Laptop</h1>
        <p class="price">$899.00</p>
        <p>A powerful laptop designed for productivity and everyday work.</p>

        <p><strong>Availability:</strong> In stock</p>

        <label for="color">Color</label><br>
        <select id="color">
            <option value="Silver">Silver</option>
            <option value="Black">Black</option>
            <option value="Blue">Blue</option>
        </select>

        <br>

        <label for="quantity">Quantity</label><br>
        <input type="number" id="quantity" value="1" min="1" max="10">

        <br>

        <button id="add">Add to cart</button>

        <p id="status" role="status" aria-live="polite"></p>
    </section>
</main>

<script>
    $(function () {
        $("#add").on("click", function () {
            const color = $("#color").val();
            const quantity = Number($("#quantity").val());

            if (!Number.isInteger(quantity) || quantity < 1 || quantity > 10) {
                $("#status").text("Select a quantity between 1 and 10.");
                return;
            }

            $("#status").text(
                    `${quantity} laptop(s), ${color}, added to the cart.`
            );
        });
    });
</script>
</body>
</html>
```

### Shopping Cart

**Rationale or Context:** Users purchasing multiple products need a place to review and manage their selections before
completing an order. A shopping cart provides a temporary collection of selected items and allows users to modify their
purchase.

**Problem:** Without a centralized overview, users may lose track of selected products, quantities, and total costs.
They need to review their selections and make changes before committing to a purchase.

**Solution:** Display selected products together with their quantities, individual prices, and calculated subtotals.
Allow users to increase or decrease quantities, remove items, and review the updated total. Provide a clear action for
proceeding to checkout.

**Usage:** Use shopping carts in e-commerce applications, online marketplaces, and booking systems that allow users to
collect multiple items before purchasing. Keep calculations consistent, communicate unavailable items, and preserve cart
contents appropriately when users navigate away or return later.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shopping Cart</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
            max-width: 650px;
        }

        .item {
            display: flex;
            align-items: center;
            gap: 1rem;
            padding: 1rem 0;
            border-bottom: 1px solid #ddd;
        }

        .name {
            flex: 1;
        }

        .quantity {
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        button {
            padding: 0.4rem 0.7rem;
            cursor: pointer;
        }

        .remove {
            color: #c0392b;
        }

        .summary {
            text-align: right;
            margin-top: 1.5rem;
        }
    </style>
</head>
<body>
<h1>Shopping Cart</h1>

<main id="cart">
    <article class="item" data-price="25">
        <div class="name">
            <strong>Mouse</strong>
            <p>$25.00 each</p>
        </div>

        <div class="quantity">
            <button class="decrease" aria-label="Decrease Mouse quantity">−</button>
            <span class="count">1</span>
            <button class="increase" aria-label="Increase Mouse quantity">+</button>
        </div>

        <strong class="subtotal">$25.00</strong>
        <button class="remove">Remove</button>
    </article>

    <article class="item" data-price="75">
        <div class="name">
            <strong>Keyboard</strong>
            <p>$75.00 each</p>
        </div>

        <div class="quantity">
            <button class="decrease" aria-label="Decrease Keyboard quantity">−</button>
            <span class="count">2</span>
            <button class="increase" aria-label="Increase Keyboard quantity">+</button>
        </div>

        <strong class="subtotal">$150.00</strong>
        <button class="remove">Remove</button>
    </article>
</main>

<section class="summary">
    <h2>Total: <span id="total">$175.00</span></h2>
    <button id="checkout">Proceed to checkout</button>
    <p id="status" role="status" aria-live="polite"></p>
</section>

<script>
    $(function () {
        function updateCart() {
            let total = 0;

            $(".item").each(function () {
                const price = Number($(this).data("price"));
                const quantity = Number($(this).find(".count").text());
                const subtotal = price * quantity;

                $(this).find(".subtotal").text(`$${subtotal.toFixed(2)}`);

                total += subtotal;
            });

            $("#total").text(`$${total.toFixed(2)}`);
        }

        $("#cart").on("click", ".increase", function () {
            const count = $(this).siblings(".count");
            count.text(Number(count.text()) + 1);

            updateCart();
        });

        $("#cart").on("click", ".decrease", function () {
            const count = $(this).siblings(".count");
            const quantity = Number(count.text());

            if (quantity > 1) {
                count.text(quantity - 1);
                updateCart();
            }
        });

        $("#cart").on("click", ".remove", function () {
            $(this).closest(".item").remove();

            updateCart();
        });

        $("#checkout").on("click", function () {
            if (!$(".item").length) {
                $("#status").text("Your cart is empty.");
                return;
            }

            $("#status").text("Proceeding to checkout...");
        });

        updateCart();
    });
</script>
</body>
</html>
```

## 2. Increasing frequency

### Tip A Friend

**Rationale or Context:** Users who find a product or service valuable may be willing to recommend it to other people. A
referral mechanism makes it easier to share that recommendation and can help an application reach new users through
existing users' social connections.

**Problem:** Users may want to recommend an application but lack a convenient way to do so. Requiring them to manually
explain the product, locate a sharing mechanism, or construct a message creates unnecessary effort and reduces the
likelihood that they will make a recommendation.

**Solution:** Provide a simple mechanism for recommending the application to another person. Allow users to enter a
recipient's email address or share a referral link, and provide a prepared message explaining the recommendation. If
referral rewards exist, clearly communicate their conditions and eligibility requirements.

**Usage:** Use this pattern in services that benefit from personal recommendations, such as subscription platforms,
online communities, productivity tools, and consumer applications. Make sharing optional, avoid sending invitations
without user consent, and distinguish ordinary recommendations from referral programs that provide incentives.

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tip A Friend</title>
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 2rem;
            max-width: 500px;
        }

        form {
            display: grid;
            gap: 0.8rem;
        }

        input, textarea, button {
            padding: 0.7rem;
        }

        textarea {
            min-height: 100px;
            resize: vertical;
        }

        button {
            cursor: pointer;
        }

        #status {
            color: green;
        }
    </style>
</head>
<body>
<h1>Recommend to a Friend</h1>

<p>Know someone who might find this service useful? Share it with them.</p>

<form id="recommend-form">
    <label for="recipient">Friend's email address</label>
    <input type="email" id="recipient" placeholder="friend@example.com" required>

    <label for="message">Your message</label>
    <textarea id="message"
              required>I have been using this service and thought you might find it useful. Take a look!</textarea>

    <button type="submit">Prepare recommendation</button>
</form>

<p id="status" role="status" aria-live="polite"></p>

<script>
    $(function () {
        $("#recommend-form").on("submit", function (event) {
            event.preventDefault();

            const recipient = $("#recipient").val().trim();
            const message = $("#message").val().trim();

            if (!recipient || !message) return;

            const subject = encodeURIComponent("A recommendation for you");
            const body = encodeURIComponent(message);

            const mailto =
                    `mailto:${encodeURIComponent(recipient)}` +
                    `?subject=${subject}&body=${body}`;

            $("#status").text("Opening your email application...");

            window.location.href = mailto;
        });
    });
</script>
</body>
</html>
```
