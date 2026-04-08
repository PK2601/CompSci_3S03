const { test, expect } = require('@playwright/test');

test.describe('4a) Case 2: Checkboxes', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto('https://the-internet.herokuapp.com/checkboxes');
    await expect(page.getByRole('heading', { name: 'Checkboxes' })).toBeVisible();
  });

  test('1. Contains exactly 2 checkboxes', async ({ page }) => {
    const checkboxes = page.locator('input[type="checkbox"]');
    await expect(checkboxes).toHaveCount(2);
  });

  test('2. Checkbox 1 can be checked and unchecked', async ({ page }) => {
    const checkbox1 = page.locator('input[type="checkbox"]').nth(0);

    await checkbox1.uncheck();
    await expect(checkbox1).not.toBeChecked();

    await checkbox1.check();
    await expect(checkbox1).toBeChecked();

    await checkbox1.uncheck();
    await expect(checkbox1).not.toBeChecked();
  });

  test('3. Checkbox 2 can be unchecked and checked', async ({ page }) => {
    const checkbox2 = page.locator('input[type="checkbox"]').nth(1);

    await checkbox2.check();
    await expect(checkbox2).toBeChecked();

    await checkbox2.uncheck();
    await expect(checkbox2).not.toBeChecked();

    await checkbox2.check();
    await expect(checkbox2).toBeChecked();
  });

  test('4. Checkboxes 1 and 2 work independently', async ({ page }) => {
    const checkbox1 = page.locator('input[type="checkbox"]').nth(0);
    const checkbox2 = page.locator('input[type="checkbox"]').nth(1);

    await checkbox1.check();
    await expect(checkbox1).toBeChecked();

    await checkbox2.uncheck();
    await expect(checkbox2).not.toBeChecked();

    await expect(checkbox1).toBeChecked();
  });
});