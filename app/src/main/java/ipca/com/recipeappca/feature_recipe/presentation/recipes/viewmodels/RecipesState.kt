package ipca.com.recipeappca.feature_recipe.presentation.recipes.viewmodels

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.util.RecipeOrder
import ipca.com.recipeappca.feature_recipe.domain.util.OrderType

data class RecipesState(
    val recipes: List<Recipe> = emptyList(),
    val recipeOrder: RecipeOrder = RecipeOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false
)
