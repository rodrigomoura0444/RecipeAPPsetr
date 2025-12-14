package ipca.com.recipeappca.feature_recipe.domain.use_case

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository

class DeleteRecipeUseCase(
    private val repository: RecipeRepository

) {
    suspend operator fun invoke(note: Recipe) {
        repository.deleteRecipe(note)
    }
}