package ipca.com.recipeappca.feature_recipe.data.repository

import ipca.com.recipeappca.feature_recipe.data.data_source.RecipeDao
import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow

class RecipeRepositoryImpl(
    private val dao: RecipeDao

) : RecipeRepository
{
    override fun getRecipes(): Flow<List<Recipe>> {
        return dao.getRecipes()
    }

    override suspend fun getRecipeById(id: Int): Recipe? {
        return dao.getRecipeById(id)
    }

    override suspend fun insertRecipe(recipe: Recipe) {
        return dao.insertRecipe(recipe)
    }

    override suspend fun deleteRecipe(recipe: Recipe) {
        return dao.deleteRecipe(recipe)
    }


}
