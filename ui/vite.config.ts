import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'

// Anfragen an /sprueche werden an das Spring-Boot-Backend weitergeleitet.
const backendProxy = {
  '/sprueche': 'http://localhost:8080',
}

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue(), vueDevTools()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url)),
    },
  },
  server: { proxy: backendProxy },
  preview: { proxy: backendProxy },
})
