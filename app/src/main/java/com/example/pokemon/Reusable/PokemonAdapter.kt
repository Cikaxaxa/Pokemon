package com.example.pokemon

import StorageUtil
import android.content.Intent
import android.graphics.Color
import android.util.Log
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso


class PokemonAdapter(
    private var pokemonList: List<PokemonList>,
    private val onItemClick: (PokemonList) -> Unit // Add this parameter to the constructor
) : RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {

        val cardLayout = LinearLayout(parent.context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24) // Add padding inside the card

            // Set background with border color and corner radius
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(Color.WHITE) // Card background color
                setStroke(4, Color.LTGRAY) // Border width and color
                cornerRadius = 16f // Rounded corners
            }

            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                // optional: add margin between cards
                if (this is ViewGroup.MarginLayoutParams) {
                    setMargins(16, 16, 16, 16)
                }
            }
        }
        // Create a FrameLayout for each item, allowing for absolute positioning
        val itemLayout = FrameLayout(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        // Pokemon name at the top
        val pokemonName = TextView(parent.context).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, // Match parent width to center horizontally
                ViewGroup.LayoutParams.MATCH_PARENT // Match parent height to center vertically
            ).apply {
                gravity = Gravity.CENTER // This will center the text inside the TextView
            }
            textSize = 25f
        }

        // Get device screen size (width and height)
        val displayMetrics = parent.context.resources.displayMetrics
        val screenWidth = displayMetrics.widthPixels  // Get screen width in pixels
        val screenHeight = displayMetrics.heightPixels  // Get screen height in pixels

        // Calculate image size as a percentage of screen width/height
        val imageWidth = (screenWidth * 0.8).toInt() // 80% of screen width
        val imageHeight = (screenHeight * 0.25).toInt() // 25% of screen height

        // Pokemon image with dynamic size based on device screen
        val pokemonImage = ImageView(parent.context).apply {
            layoutParams = LinearLayout.LayoutParams(imageWidth, imageHeight).apply {
                setPadding(0, 100, 0, 16)  // Add top margin for space between text and image
                gravity = Gravity.CENTER
            }
        }

        // Add name and image to the FrameLayout
        itemLayout.addView(pokemonName)
        itemLayout.addView(pokemonImage)

        val isStarSelected = false

        // Add a button (icon) at the bottom right
        val iconButton = ImageView(parent.context).apply {
            // Set an icon (you can change it to a Button if needed)
            setImageResource(R.drawable.floating_fav_button) // Set your icon here

            // Set a color filter based on your condition (for example, a boolean flag)
            val color = if (isStarSelected) {
                Color.YELLOW // Color when selected
            } else {
                Color.GRAY // Color when not selected
            }
            setColorFilter(color)  // Apply the color filter to the icon

            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = Gravity.BOTTOM or Gravity.END // Position it at the bottom right
                setMargins(16, 0, 16, 16) // Add margins to give some space from edges
            }
        }

        // Add the icon button to the FrameLayout
        itemLayout.addView(iconButton)

        cardLayout.addView(itemLayout)

        return PokemonViewHolder(cardLayout, pokemonName, pokemonImage, iconButton)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        val pokemon = pokemonList[position]
        val context = holder.itemView.context
        val storage = StorageUtil(context)

        holder.pokemonName.text = pokemon.name
        Picasso.get()
            .load(pokemon.imageUrl)   // optional, shows while loading
            .error(R.drawable.no_image_available)
            .into(holder.pokemonImage)


        // check star color on load
        val isSaved = storage.isPokemonSaved(pokemon.name)
        holder.iconButton.setColorFilter(if (isSaved) Color.YELLOW else Color.GRAY)


        // toggle star with popup
        holder.iconButton.setOnClickListener {
            if (storage.isPokemonSaved(pokemon.name)) {
                storage.removePokemon(pokemon.name)
                val popup = CustomPopupDialog(
                    context,
                    title = "Remove Favorite",
                    content = "${pokemon.name} removed your favorites",
                    buttonText = "Okay"
                ) {
                    holder.iconButton.setColorFilter(Color.GRAY)
                }
                popup.show()
            } else {
                storage.savePokemon(PokemonSavedList(pokemon.name, pokemon.imageUrl, pokemon.url))
                val popup = CustomPopupDialog(
                    context,
                    title = "Add Favorite",
                    content = "${pokemon.name} added your favorites",
                    buttonText = "Okay"
                ) {

                    holder.iconButton.setColorFilter(Color.YELLOW)
                }
                popup.show()
            }
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, PokemonDetails::class.java)
            Log.d("ApiDebug", "Fetched Pokémon: $pokemon.url")
            intent.putExtra("POKEMON_ID", pokemon.url)
            intent.putExtra("POKEMON_NAME", pokemon.name)     // fallback
            intent.putExtra("POKEMON_IMAGE", pokemon.imageUrl)
            holder.itemView.context.startActivity(intent)
        }
    }

    fun updateData(newList: List<PokemonList>) {
        this.pokemonList = newList
        notifyDataSetChanged()
    }



    override fun getItemCount(): Int = pokemonList.size

    // Update the list when the data changes
    fun updateList(newList: List<PokemonList>) {
        pokemonList = newList
        notifyDataSetChanged()
    }

    // ViewHolder class to hold the views for each item
    class PokemonViewHolder(
        itemView: ViewGroup,
        val pokemonName: TextView,
        val pokemonImage: ImageView,
        val iconButton: ImageView // Add iconButton to the ViewHolder
    ) : RecyclerView.ViewHolder(itemView)
}
