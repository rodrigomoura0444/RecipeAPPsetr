package ipca.com.recipeappca.feature_recipe.domain.use_case

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository
import ipca.com.recipeappca.feature_recipe.domain.util.RecipeOrder
import ipca.com.recipeappca.feature_recipe.domain.util.OrderType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetRecipesUseCase(
    private val repository: RecipeRepository

) {
    operator fun invoke(
        recipeOrder: RecipeOrder = RecipeOrder.Date(OrderType.Descending)
    ): Flow<List<Recipe>> {
        return repository.getRecipes().map { recipes ->
            when (recipeOrder.order) {
                is OrderType.Ascending -> {
                    when (recipeOrder) {
                        is RecipeOrder.Title -> recipes.sortedBy { it.title.lowercase() }
                        is RecipeOrder.Date -> recipes.sortedBy { it.timestamp }
                        is RecipeOrder.Color -> recipes.sortedBy { it.color }
                    }

                }
                is OrderType.Descending -> {
                    when (recipeOrder) {
                        is RecipeOrder.Title -> recipes.sortedByDescending { it.title.lowercase() }
                        is RecipeOrder.Date -> recipes.sortedByDescending { it.timestamp }
                        is RecipeOrder.Color -> recipes.sortedByDescending { it.color }
                    }
                }
            }

        }
    }
}