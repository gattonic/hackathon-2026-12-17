import { afterEach, describe, expect, it, vi } from 'vitest'
import { flushPromises, mount } from '@vue/test-utils'
import App from '../App.vue'

describe('Startseite', () => {
  afterEach(() => {
    vi.unstubAllGlobals()
  })

  it('zeigt Überschrift und den Spruch aus dem Backend an', async () => {
    vi.stubGlobal(
      'fetch',
      vi.fn<typeof fetch>().mockResolvedValue({
        ok: true,
        json: () => Promise.resolve({ id: 5, spruch: 'In der Ruhe liegt die Kraft.' }),
      } as Response),
    )

    const wrapper = mount(App)
    await flushPromises()

    expect(wrapper.get('h1').text()).toBe('Spruch des Tages')
    expect(wrapper.get('blockquote').text()).toBe('„In der Ruhe liegt die Kraft.“')
  })
})
