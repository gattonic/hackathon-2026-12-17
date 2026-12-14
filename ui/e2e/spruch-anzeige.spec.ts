import { test, expect } from '@playwright/test'

test.describe('Spruch des Tages', () => {
  test('lädt per Klick auf „Neuer Spruch“ einen weiteren Spruch', async ({ page }) => {
    const sprueche = ['Der frühe Vogel fängt den Wurm.', 'Morgen ist auch noch ein Tag.']
    let aufruf = 0
    await page.route('**/sprueche', (route) =>
      route.fulfill({ json: { id: aufruf + 1, spruch: sprueche[aufruf++] } }),
    )

    await page.goto('/')
    await expect(page.getByTestId('spruch')).toContainText(sprueche[0]!)

    await page.getByRole('button', { name: 'Neuer Spruch' }).click()

    await expect(page.getByTestId('spruch')).toContainText(sprueche[1]!)
    expect(aufruf).toBe(2)
  })

  test('zeigt eine Fehlermeldung, wenn das Backend einen Fehler liefert', async ({ page }) => {
    await page.route('**/sprueche', (route) => route.fulfill({ status: 500 }))

    await page.goto('/')

    await expect(page.getByRole('alert')).toHaveText(
      'Spruch konnte nicht geladen werden (HTTP 500)',
    )
    await expect(page.getByTestId('spruch')).toHaveCount(0)
  })

  // Voraussetzung: Backend läuft auf Port 8080 (cd backend && ./gradlew bootRun)
  test('zeigt einen Spruch aus dem echten Backend an', async ({ page }) => {
    await page.goto('/')

    await expect(page.getByTestId('spruch')).toHaveText(/^„.+“$/)
    await expect(page.getByRole('alert')).toHaveCount(0)
  })
})
