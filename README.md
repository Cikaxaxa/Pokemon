# Pokémon List App

This repository contains a **Pokémon List App** that allows users to explore Pokémon, view their abilities in detail, and save favourite Pokémon for quick access. The app fetches Pokémon data dynamically from the [PokeAPI](https://pokeapi.co/), but also supports **offline mode** with hardcoded data. Data is displayed in either a **vertical list** or **grid view**.

---

## Overview
The Pokémon List App is designed to help users browse Pokémon easily, explore their abilities in detail, and manage a list of favourite Pokémon. Users can sort Pokémon by name or other attributes.  

- **Online mode:** Fetches data from the PokeAPI and keeps it **in-memory** for fast access.  
- **Offline mode:** Uses hardcoded Pokémon data stored in the app, fully functional without an internet connection.


### Home Screen
- Displays Pokémon in **vertical list** or **grid view**.
- Sort by alphabet or other attributes.
- Each Pokémon displays:
  - Name
  - Image
  - Type(s)
- Tap a Pokémon to view detailed **abilities** and stats.

### Favourite Pokémon
- Mark Pokémon as **favourite** to access them later in a dedicated section.
- Unfavourited Pokémon are **removed from the UI** immediately.

### Offline Mode
- Uses **hardcoded Pokémon data** stored in the app.
- Fully functional without an internet connection.
- All operations (view, sort, favourite) are performed **in-memory**.

### Online Mode
- Fetches Pokémon data dynamically from [PokeAPI](https://pokeapi.co/).
- Requires internet connection.
- Data is cached **in-memory** after loading to ensure smooth browsing.
