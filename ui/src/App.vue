<script setup lang="ts">
import SpruchAnzeige from './components/SpruchAnzeige.vue'
</script>

<template>
  <main>
    <h1>Spruch des Tages</h1>
    <SpruchAnzeige />
  </main>
</template>

<style scoped>
main {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2.5rem;
}

h1 {
  font-size: 1rem;
  letter-spacing: 0.1em;
  text-transform: uppercase;
  opacity: 0.7;
}
</style>
