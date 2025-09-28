package com.example.pokemon

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.pokemon.Api.ApiHandler
import com.example.pokemon.data.OfflinePokemonData
import com.squareup.picasso.Picasso

class PokemonDetails : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var pokemonImageView: ImageView
    private lateinit var pokemonHeightText: TextView
    private lateinit var pokemonWeightText: TextView
    private lateinit var pokemonStatsText: TextView
    private lateinit var typesLayout: LinearLayout
    private lateinit var abilitiesLayout: LinearLayout
    private lateinit var titleText: TextView

    private var pokemonDetail: PokemonDetailResponse? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scrollView = ScrollView(this)
        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val topBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            gravity = Gravity.CENTER_VERTICAL
        }

        val backButton = ImageButton(this).apply {
            setImageResource(R.drawable.ic_menu_revert)
            setBackgroundColor(Color.TRANSPARENT)
            scaleType = ImageView.ScaleType.CENTER_INSIDE
            setOnClickListener { finish() }
        }

        titleText = TextView(this).apply {
            textSize = 20f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        }

        topBar.addView(backButton)
        topBar.addView(titleText)
        rootLayout.addView(topBar, 0)

        val displayMetrics = resources.displayMetrics
        val screenHeight = (displayMetrics.heightPixels * 0.3).toInt()
        val screenWidth = (displayMetrics.widthPixels * 0.9).toInt()

        pokemonImageView = ImageView(this).apply {
            layoutParams = LinearLayout.LayoutParams(screenWidth, screenHeight).apply {
                gravity = Gravity.CENTER
                bottomMargin = 16
            }
        }
        rootLayout.addView(pokemonImageView)

        typesLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 24)
        }
        rootLayout.addView(typesLayout)

        val hwLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        pokemonHeightText = TextView(this).apply {
            textSize = 16f
            setPadding(0, 10, 0, 10)
        }

        pokemonWeightText = TextView(this).apply {
            textSize = 16f
            setPadding(0, 10, 0, 10)
        }

        hwLayout.addView(pokemonHeightText)
        hwLayout.addView(pokemonWeightText)
        rootLayout.addView(hwLayout)

        abilitiesLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 10, 0, 10)
        }
        rootLayout.addView(abilitiesLayout)

        pokemonStatsText = TextView(this).apply {
            textSize = 16f
            setPadding(0, 10, 0, 10)
        }
        rootLayout.addView(pokemonStatsText)

        progressBar = ProgressBar(this).apply {
            visibility = View.GONE
        }
        rootLayout.addView(progressBar)

        scrollView.addView(rootLayout)
        setContentView(scrollView)

        val pokemonUrl = intent.getStringExtra("POKEMON_ID")
        if (pokemonUrl != null) {
            fetchPokemonDetails(pokemonUrl)
        } else {
            Toast.makeText(this, "No Pokémon URL provided", Toast.LENGTH_SHORT).show()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun fetchPokemonDetails(pokemonUrl: String) {
        progressBar.visibility = View.VISIBLE

        ApiHandler.fetchPokemonDetails(baseUrl = pokemonUrl) { detail ->
            runOnUiThread {
                progressBar.visibility = View.GONE

                if (detail != null) {
                    showPokemonDetails(detail)
                } else {
                    val fallbackName = intent.getStringExtra("POKEMON_NAME")?.lowercase() ?: "unknown"
                    val offlineDetail = OfflinePokemonData.getPokemonDetail(fallbackName)
                    showPokemonDetails(offlineDetail)
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showPokemonDetails(detail: PokemonDetailResponse) {
        pokemonDetail = detail

        val imageUrl = detail.sprites?.front_default ?: detail.imageUrl
        Picasso.get()
            .load(imageUrl)
            .error(R.drawable.no_image_available)
            .into(pokemonImageView)

        titleText.text = detail.name?.replaceFirstChar { it.uppercase() } ?: "-"

        val heightInMeters = detail.height?.div(10.0)
        val weightInKg = detail.weight?.div(10.0)
        pokemonHeightText.text = "HEIGHT\n${heightInMeters ?: "-"} M"
        pokemonWeightText.text = "WEIGHT\n${weightInKg ?: "-"} KG"

        typesLayout.removeAllViews()
        detail.types?.forEach { typeSlot ->
            val typeName = typeSlot.type.name.replaceFirstChar { it.uppercase() }
            val typeBox = TextView(this).apply {
                text = typeName
                setTextColor(Color.WHITE)
                setPadding(32, 16, 32, 16)
                setBackgroundColor(Color.parseColor("#74b9ff"))
                setTypeface(null, Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(16, 0, 16, 0) }
            }
            typesLayout.addView(typeBox)
        }

        abilitiesLayout.removeAllViews()
        val abilitiesHeader = TextView(this).apply {
            text = "ABILITY"
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.BLACK)
            setPadding(0, 10, 0, 10)
            gravity = Gravity.START
        }
        abilitiesLayout.addView(abilitiesHeader)

        val abilityRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.START
        }
        abilitiesLayout.addView(abilityRow)

        detail.abilities?.forEach { abilitySlot ->
            val abilityName = abilitySlot.ability.name.replaceFirstChar { it.uppercase() }
            val abilityBox = TextView(this).apply {
                text = abilityName
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.RED)
                setPadding(32, 16, 32, 16)
                setTypeface(null, Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(16, 8, 16, 8) }
            }
            abilityRow.addView(abilityBox)
        }

        pokemonStatsText.text = "STATS\n${
            detail.stats?.joinToString(separator = "\n") { "• ${it.stat.name.uppercase()}: ${it.base_stat}" } ?: "-"
        }"
    }
}
