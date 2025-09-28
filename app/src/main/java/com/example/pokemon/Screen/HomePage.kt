package com.example.pokemon

import StorageUtil
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pokemon.Api.ApiHandler
import com.example.pokemon.data.OfflinePokemonData

class HomePage : AppCompatActivity() {

    private lateinit var pokemonAdapter: PokemonAdapter
    private var pokemonList: List<PokemonList> = emptyList()

    private lateinit var loadingOverlay: LinearLayout
    private lateinit var progressBar: ProgressBar
    private lateinit var recyclerView: RecyclerView
    private lateinit var sortSpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = FrameLayout(this)

        val contentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val searchLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.START
            setBackgroundColor(Color.WHITE)
        }

        val searchView = SearchView(this).apply {
            queryHint = "Search Pokémon"
            setIconifiedByDefault(false)
            setBackgroundColor(Color.WHITE)
            setPadding(16, 16, 16, 16)
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT).apply {
                weight = 1f
            }
        }

        sortSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@HomePage,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("A–Z", "Z–A")
            )
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                marginStart = 16
                gravity = Gravity.CENTER_VERTICAL
            }
        }

        searchLayout.addView(searchView)
        searchLayout.addView(sortSpinner)

        recyclerView = RecyclerView(this).apply {
            layoutManager = LinearLayoutManager(this@HomePage)
            setPadding(16, 16, 16, 16)
        }

        contentLayout.addView(searchLayout)
        contentLayout.addView(recyclerView)
        rootLayout.addView(contentLayout)

        val buttonHeight = (resources.displayMetrics.heightPixels * 0.07).toInt()
        val buttonWidth = (resources.displayMetrics.widthPixels * 0.5).toInt()
        val borderWidth = 0
        val borderColor = Color.BLACK

        val iconButton = Button(this).apply {
            text = "Favourite Pokémon ★"
            setTextColor(Color.BLACK)
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(buttonWidth, buttonHeight)

            background = GradientDrawable().apply {
                setColor(Color.GREEN)
                setStroke(borderWidth, borderColor)
                cornerRadius = 30f * resources.displayMetrics.density
            }
        }

        val buttonParams = FrameLayout.LayoutParams(buttonWidth, buttonHeight).apply {
            gravity = Gravity.BOTTOM or Gravity.START
            marginStart = 40
            bottomMargin = 40
        }

        rootLayout.addView(iconButton, buttonParams)

        loadingOverlay = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0x80000000.toInt())
            gravity = Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT)
        }

        progressBar = ProgressBar(this).apply {
            isIndeterminate = true
        }
        loadingOverlay.addView(progressBar)
        rootLayout.addView(loadingOverlay)

        setContentView(rootLayout)

        iconButton.setOnClickListener {
            val intent = Intent(this, SavedPokemon::class.java)
            startActivityForResult(intent, 100)
        }

        loadingOverlay.visibility = LinearLayout.VISIBLE

        fetchPokemonData()

        sortSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                if (pokemonList.isNotEmpty()) {
                    val sortedList = when (position) {
                        0 -> pokemonList.sortedBy { it.name }
                        1 -> pokemonList.sortedByDescending { it.name }
                        else -> pokemonList
                    }
                    pokemonAdapter.updateData(sortedList)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun fetchPokemonData() {
        ApiHandler.fetchPokemonList(baseUrl = "https://pokeapi.co/api/v2/") { fetchedPokemonList ->
            loadingOverlay.visibility = LinearLayout.GONE

            if (!fetchedPokemonList.isNullOrEmpty()) {
                pokemonList = fetchedPokemonList.sortedBy { it.name }

                val onItemTap: (PokemonList) -> Unit = { pokemon ->
                    Toast.makeText(this, "Tapped on: ${pokemon.name}", Toast.LENGTH_SHORT).show()
                }

                pokemonAdapter = PokemonAdapter(pokemonList, onItemTap)
                recyclerView.adapter = pokemonAdapter

            } else {
                val offlineList = fetchOfflinePokemonData()
                pokemonList = offlineList

                pokemonAdapter = PokemonAdapter(offlineList) { pokemon ->
                    Toast.makeText(this, "Tapped on: ${pokemon.name}", Toast.LENGTH_SHORT).show()
                }
                recyclerView.adapter = pokemonAdapter
                Log.e("PokemonList", "No Pokémon available")
            }
        }
    }

    private fun fetchOfflinePokemonData(): List<PokemonList> {
        val storage = StorageUtil(this)
        val savedList: MutableList<PokemonSavedList> = storage.getSavedPokemonList()
        Log.d("OfflinePokemon", "Saved list size: ${savedList.size}")
        return OfflinePokemonData.getPokemonList()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            fetchPokemonData()
        }
    }
}
