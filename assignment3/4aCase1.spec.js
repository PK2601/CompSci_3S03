const { test, expect } = require('@playwright/test');

test.describe('4a) Case 1: JavaScript Alerts', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto('https://the-internet.herokuapp.com/javascript_alerts');
  });

  test('JS Alert: 1. Accept', async ({ page }) => {
    page.once('dialog', async (dialog) => {
      await expect(dialog.type()).toBe('alert');
      await expect(dialog.message()).toBe('I am a JS Alert');
      await dialog.accept();
    });

    await page.getByRole('button', { name: 'Click for JS Alert' }).click();
    await expect(page.locator('#result')).toHaveText('You successfully clicked an alert');
  });

  test('JS Confirm: 1. Accept', async ({ page }) => {
    page.once('dialog', async (dialog) => {
      await expect(dialog.type()).toBe('confirm');
      await expect(dialog.message()).toBe('I am a JS Confirm');
      await dialog.accept();
    });

    await page.getByRole('button', { name: 'Click for JS Confirm' }).click();
    await expect(page.locator('#result')).toHaveText('You clicked: Ok');
  });

  test('JS Confirm: 2. Dismiss', async ({ page }) => {
    page.once('dialog', async (dialog) => {
      await expect(dialog.type()).toBe('confirm');
      await expect(dialog.message()).toBe('I am a JS Confirm');
      await dialog.dismiss();
    });

    await page.getByRole('button', { name: 'Click for JS Confirm' }).click();
    await expect(page.locator('#result')).toHaveText('You clicked: Cancel');
  });

  test('JS Prompt: 1. Accept with input', async ({ page }) => {
    page.once('dialog', async (dialog) => {
      await expect(dialog.type()).toBe('prompt');
      await expect(dialog.message()).toBe('I am a JS prompt');
      await dialog.accept('Abhishek');
    });

    await page.getByRole('button', { name: 'Click for JS Prompt' }).click();
    await expect(page.locator('#result')).toHaveText('You entered: Abhishek');
  });

  test('JS Prompt: 2. Dismiss', async ({ page }) => {
    page.once('dialog', async (dialog) => {
      await expect(dialog.type()).toBe('prompt');
      await expect(dialog.message()).toBe('I am a JS prompt');
      await dialog.dismiss();
    });

    await page.getByRole('button', { name: 'Click for JS Prompt' }).click();
    await expect(page.locator('#result')).toHaveText('You entered: null');
  });
});