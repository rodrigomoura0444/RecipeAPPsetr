package ipca.com.recipeappca.feature_recipe.domain.use_case

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository

class GetRecipeUseCase(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(id: Int): Recipe? {
        return repository.getRecipeById(id)
    }

}