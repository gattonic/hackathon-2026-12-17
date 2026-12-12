export interface Spruch {
  id: number
  spruch: string
}

export async function ladeSpruch(): Promise<Spruch> {
  const response = await fetch('/sprueche')
  if (!response.ok) {
    throw new Error(`Spruch konnte nicht geladen werden (HTTP ${response.status})`)
  }
  return response.json()
}
