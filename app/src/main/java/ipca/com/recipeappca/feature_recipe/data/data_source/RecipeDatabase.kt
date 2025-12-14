package ipca.com.recipeappca.feature_recipe.data.data_source

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [Recipe::class],
    version = 1

)


abstract class RecipeDatabase : RoomDatabase() {

    abstract val recipeDao: RecipeDao

    companion object{
        const val DATABASE_NAME = "recipes_db"
    }
}
