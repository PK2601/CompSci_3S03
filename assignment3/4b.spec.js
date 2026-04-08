const { test, expect } = require('@playwright/test');

async function login(page, username, password) {
    await page.goto('https://www.saucedemo.com/');
    await page.locator('[data-test="username"]').fill(username);
    await page.locator('[data-test="password"]').fill(password);
    await page.locator('[data-test="login-button"]').click();
}

async function addBackpackAndOpenCart(page) {
    await login(page, 'standard_user', 'secret_sauce');
    await page.locator('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    await expect(page.locator('.shopping_cart_badge')).toHaveText('1');
    await page.locator('.shopping_cart_link').click();
    await expect(page).toHaveURL(/cart\.html/);
    await expect(page.locator('.inventory_item_name')).toContainText('Sauce Labs Backpack');
}

async function addItemAndStartCheckout(page) {
    await addBackpackAndOpenCart(page);
    await page.locator('[data-test="checkout"]').click();
    await expect(page).toHaveURL(/checkout-step-one\.html/);
}

async function fillCheckoutInfo(page, firstName, lastName, postalCode) {
    await page.locator('[data-test="firstName"]').fill(firstName);
    await page.locator('[data-test="lastName"]').fill(lastName);
    await page.locator('[data-test="postalCode"]').fill(postalCode);
}

test.describe('SauceDemo Tests', () => {
    test('1. Complete successful typical user journey.', async ({ page }) => {
        await addItemAndStartCheckout(page);

        await fillCheckoutInfo(page, 'Abhishek', 'Saju', 'L8E5P1');
        await page.locator('[data-test="continue"]').click();

        await expect(page).toHaveURL(/checkout-step-two\.html/);
        await expect(page.locator('.inventory_item_name')).toContainText('Sauce Labs Backpack');

        await page.locator('[data-test="finish"]').click();

        await expect(page).toHaveURL(/checkout-complete\.html/);
        await expect(page.locator('.complete-header')).toHaveText('Thank you for your order!');

        await page.locator('[data-test="back-to-products"]').click();
        await expect(page).toHaveURL(/inventory\.html/);

        await page.locator('#react-burger-menu-btn').click();
        await page.locator('[data-test="logout-sidebar-link"]').click();
        await expect(page).toHaveURL('https://www.saucedemo.com/');
    });
    test(`2. Show error for invalid username/password`, async ({ page }) => {
        await login(page, 'wrong username', 'secret_sauce');
        await expect(page).toHaveURL('https://www.saucedemo.com/');
        await expect(page.locator('[data-test="error"]'))
        .toContainText('Epic sadface: Username and password do not match any user in this service');
    });

    test('3. Sort products by price in ascending order', async ({ page }) => {
        await login(page, 'standard_user', 'secret_sauce');
        await page.locator('[data-test="product-sort-container"]').selectOption('lohi');
        const prices = await page.locator('.inventory_item_price').allTextContents();
        const numericPrices = prices.map(p => parseFloat(p.replace('$', '')));
        const sortedPrices = [...numericPrices].sort((a, b) => a - b);
        expect(numericPrices).toEqual(sortedPrices);
    });

    test('4. Remove item from cart updates badge, cart contents, and inventory button', async ({ page }) => {
        await addBackpackAndOpenCart(page);
        await page.locator('[data-test="remove-sauce-labs-backpack"]').click();
        await expect(page.locator('.shopping_cart_badge')).not.toBeVisible();
        await expect(page.locator('.inventory_item_name')).toHaveCount(0);
        await page.locator('[data-test="continue-shopping"]').click();
        await expect(page).toHaveURL(/inventory\.html/);
        await expect(page.locator('[data-test="add-to-cart-sauce-labs-backpack"]')).toBeVisible();
        await expect(page.locator('[data-test="remove-sauce-labs-backpack"]')).toHaveCount(0);
    });

    test('5. Continue shopping from cart returns to inventory', async ({ page }) => {
        await addBackpackAndOpenCart(page);
        await page.locator('[data-test="continue-shopping"]').click();
        await expect(page).toHaveURL(/inventory\.html/);
    });

    test(`6. Stays on checkout address stage for missing information`, async ({ page }) => {
        await addItemAndStartCheckout(page);
        await fillCheckoutInfo(page, 'Abhishek', '', 'L8E5P1');
        await page.locator('[data-test="continue"]').click();
        await expect(page).toHaveURL(/checkout-step-one\.html/);
        await expect(page.locator('[data-test="error"]')).toContainText('Error: Last Name is required');
    });

    test('7. Cancel from checkout address stage returns to cart', async ({ page }) => {
        await addItemAndStartCheckout(page);
        await page.locator('[data-test="cancel"]').click();
        await expect(page).toHaveURL(/cart\.html/);
    });

    test('8. Cancel from checkout overview returns to inventory', async ({ page }) => {
        await addItemAndStartCheckout(page);
        await fillCheckoutInfo(page, 'Abhishek', 'Saju', 'L8E5P1');
        await page.locator('[data-test="continue"]').click();
        await expect(page).toHaveURL(/checkout-step-two\.html/);
        await page.locator('[data-test="cancel"]').click();
        await expect(page).toHaveURL(/inventory\.html/);
    });
    test('9. Locked out user is shown appropriate error message', async ({ page }) => {
        await page.goto('https://www.saucedemo.com/');
        await page.locator('[data-test="username"]').fill('locked_out_user');
        await page.locator('[data-test="password"]').fill('secret_sauce');
        await page.locator('[data-test="login-button"]').click();
        await expect(page.locator('[data-test="error"]'))
        .toContainText('Epic sadface: Sorry, this user has been locked out.');
    });
});