package ipca.com.recipeappca.feature_recipe.domain.util

sealed class OrderType {
    object Ascending : OrderType()
    object Descending : OrderType()
}


