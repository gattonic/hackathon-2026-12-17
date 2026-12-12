import { afterEach, describe, expect, it, vi } from 'vitest'
import { flushPromises, mount } from '@vue/test-utils'
import SpruchAnzeige from '../SpruchAnzeige.vue'

function mockFetch(response: Partial<Response>) {
  const fetchMock = vi.fn<typeof fetch>().mockResolvedValue(response as Response)
  vi.stubGlobal('fetch', fetchMock)
  return fetchMock
}

describe('SpruchAnzeige', () => {
  afterEach(() => {
    vi.unstubAllGlobals()
  })

  it('zeigt den Spruch aus dem Backend an', async () => {
    const fetchMock = mockFetch({
      ok: true,
      json: () => Promise.resolve({ id: 1, spruch: 'Morgen ist auch noch ein Tag.' }),
    })

    const wrapper = mount(SpruchAnzeige)
    await flushPromises()

    expect(fetchMock).toHaveBeenCalledWith('/sprueche')
    expect(wrapper.get('[data-testid="spruch"]').text()).toContain('Morgen ist auch noch ein Tag.')
  })

  it('zeigt eine Fehlermeldung, wenn das Backend nicht antwortet', async () => {
    mockFetch({ ok: false, status: 500 })

    const wrapper = mount(SpruchAnzeige)
    await flushPromises()

    expect(wrapper.get('[role="alert"]').text()).toContain('HTTP 500')
  })
})
