import { test, expect } from '@playwright/test'

test('zeigt auf der Startseite einen Spruch an', async ({ page }) => {
  await page.route('**/sprueche', (route) =>
    route.fulfill({ json: { id: 1, spruch: 'In der Ruhe liegt die Kraft.' } }),
  )

  await page.goto('/')
  await expect(page.getByTestId('spruch')).toContainText('In der Ruhe liegt die Kraft.')
})
