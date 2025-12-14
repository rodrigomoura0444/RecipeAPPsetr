package ipca.com.recipeappca.feature_recipe.domain.use_case

import ipca.com.recipeappca.feature_recipe.domain.model.InvalidRecipeException
import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository

class AddRecipeUseCase(
    private val repository: RecipeRepository

) {
    @Throws(InvalidRecipeException::class)
    suspend operator fun invoke(recipe: Recipe) {
        if (recipe.title.isBlank()) {
            throw InvalidRecipeException("O título da receita não pode estar vazio.")
        }
        if (recipe.ingredients.isBlank()) {
            throw InvalidRecipeException("Os ingredientes da receita não podem estar vazios.")
        }
        if (recipe.instructions.isBlank()) {
            throw InvalidRecipeException("As instruções da receita não podem estar vazias.")
        }

        repository.insertRecipe(recipe)
    }
}