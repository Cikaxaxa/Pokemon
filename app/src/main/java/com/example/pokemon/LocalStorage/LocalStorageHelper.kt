import android.content.Context
import androidx.core.content.edit
import com.example.pokemon.PokemonSavedList
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class StorageUtil(context: Context) {
    private val sharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    // --- existing single value methods ---
    fun saveData(key: String, value: String) {
        sharedPreferences.edit { putString(key, value) }
    }

    fun getData(key: String): String? {
        return sharedPreferences.getString(key, null)
    }

    fun removeData(key: String) {
        sharedPreferences.edit { remove(key) }
    }

    // --- new methods for PokemonSavedList ---
    fun getSavedPokemonList(): MutableList<PokemonSavedList> {
        val json = sharedPreferences.getString("saved_pokemon", null)
        return if (json != null) {
            val type = object : TypeToken<MutableList<PokemonSavedList>>() {}.type
            gson.fromJson(json, type)
        } else {
            mutableListOf()
        }
    }

    fun savePokemon(pokemon: PokemonSavedList) {
        val list = getSavedPokemonList()
        if (list.none { it.name == pokemon.name }) { // avoid duplicates
            list.add(pokemon)
            saveList(list)
        }
    }

    fun removePokemon(name: String) {
        val list = getSavedPokemonList()
        list.removeAll { it.name == name }
        saveList(list)
    }

    fun isPokemonSaved(name: String): Boolean {
        return getSavedPokemonList().any { it.name == name }
    }

    private fun saveList(list: MutableList<PokemonSavedList>) {
        val json = gson.toJson(list)
        sharedPreferences.edit { putString("saved_pokemon", json) }
    }
}
