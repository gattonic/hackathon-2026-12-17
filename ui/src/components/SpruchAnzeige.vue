<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ladeSpruch, type Spruch } from '@/api/sprueche'

const spruch = ref<Spruch | null>(null)
const fehler = ref<string | null>(null)
const laedt = ref(false)

async function neuerSpruch() {
  laedt.value = true
  fehler.value = null
  try {
    spruch.value = await ladeSpruch()
  } catch (e) {
    fehler.value = e instanceof Error ? e.message : 'Unbekannter Fehler'
  } finally {
    laedt.value = false
  }
}

onMounted(neuerSpruch)
</script>

<template>
  <section class="spruch">
    <p v-if="fehler" class="fehler" role="alert">{{ fehler }}</p>
    <blockquote v-else-if="spruch" data-testid="spruch">„{{ spruch.spruch }}“</blockquote>
    <p v-else class="laedt">Lade Spruch …</p>

    <button type="button" :disabled="laedt" @click="neuerSpruch">Neuer Spruch</button>
  </section>
</template>

<style scoped>
.spruch {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
  text-align: center;
}

blockquote {
  font-size: 1.75rem;
  line-height: 1.4;
  max-width: 40ch;
}

.fehler {
  color: #c0392b;
}

.laedt {
  opacity: 0.6;
}

button {
  font: inherit;
  padding: 0.5rem 1.25rem;
  border: 1px solid currentColor;
  border-radius: 6px;
  background: transparent;
  color: inherit;
  cursor: pointer;
}

button:disabled {
  opacity: 0.5;
  cursor: default;
}
</style>
