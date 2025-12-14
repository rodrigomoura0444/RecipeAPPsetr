package ipca.com.recipeappca.feature_recipe.presentation.recipes.viewmodels

import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.util.RecipeOrder

sealed class RecipesEvent(){
    data class Order(val recipeOrder: RecipeOrder): RecipesEvent()
    data class DeleteRecipe(val recipe: Recipe): RecipesEvent()
    object RestoreRecipe: RecipesEvent()
    object ToggleOrderSection: RecipesEvent()
}
