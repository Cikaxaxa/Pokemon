package com.example.pokemon

import StorageUtil
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SavedPokemon : AppCompatActivity() {

    private lateinit var pokemonSavedAdapter: PokemonSavedAdapter
    private var pokemonList: List<PokemonSavedList> = emptyList()

    private lateinit var loadingOverlay: LinearLayout
    private lateinit var progressBar: ProgressBar
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = FrameLayout(this)

        val contentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val toolbar = Toolbar(this).apply {
            setBackgroundColor(Color.WHITE)
            setTitleTextColor(Color.BLACK)
            title = "Favourite Pokémon"
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
            setNavigationOnClickListener {
                setResult(RESULT_OK)
                finish()
            }
        }

        recyclerView = RecyclerView(this).apply {
            layoutManager = LinearLayoutManager(this@SavedPokemon)
            setPadding(16, 16, 16, 16)
        }

        emptyMessage = TextView(this).apply {   // <-- initialize the empty message
            text = "No saved Pokémon"
            textSize = 18f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
            visibility = TextView.GONE // hide by default
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 32
            }
        }

        contentLayout.addView(toolbar)
        contentLayout.addView(recyclerView)
        contentLayout.addView(emptyMessage)
        rootLayout.addView(contentLayout)

        loadingOverlay = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0x80000000.toInt())
            gravity = Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        progressBar = ProgressBar(this).apply {
            isIndeterminate = true
        }
        loadingOverlay.addView(progressBar)
        rootLayout.addView(loadingOverlay)

        setContentView(rootLayout)

        loadingOverlay.visibility = LinearLayout.VISIBLE
        fetchPokemonData()
    }

    private fun fetchPokemonData() {
        val storage = StorageUtil(this)
        val savedList: MutableList<PokemonSavedList> = storage.getSavedPokemonList()

        val onItemTap: (PokemonSavedList) -> Unit = { pokemon -> }

        pokemonSavedAdapter = PokemonSavedAdapter(savedList, onItemTap) {
            // This runs when the adapter list becomes empty
            emptyMessage.visibility = TextView.VISIBLE
            recyclerView.visibility = RecyclerView.GONE
        }
        recyclerView.adapter = pokemonSavedAdapter

        // Show empty message if list is empty
        if (savedList.isEmpty()) {
            emptyMessage.visibility = TextView.VISIBLE
            recyclerView.visibility = RecyclerView.GONE
        } else {
            emptyMessage.visibility = TextView.GONE
            recyclerView.visibility = RecyclerView.VISIBLE
        }

        loadingOverlay.visibility = LinearLayout.GONE
    }
}
