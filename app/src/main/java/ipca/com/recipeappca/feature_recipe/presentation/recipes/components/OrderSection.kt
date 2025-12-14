package ipca.com.recipeappca.feature_recipe.presentation.recipes.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ipca.com.recipeappca.feature_recipe.domain.util.RecipeOrder
import ipca.com.recipeappca.feature_recipe.domain.util.OrderType


@Composable
fun OrderSection(
    modifier: Modifier = Modifier,
    recipeOrder: RecipeOrder = RecipeOrder.Date(OrderType.Descending),
    onOrderChange: (RecipeOrder) -> Unit
){
    Column(modifier = modifier)  {
        Row(modifier = Modifier.fillMaxWidth())  {
            DefaultRadioButton(
                text = "Título",
                checked = recipeOrder is RecipeOrder.Title,
                onCheck = { onOrderChange(RecipeOrder.Title(recipeOrder.order)) }
            )
            Spacer(modifier = Modifier.width(8.dp))
            DefaultRadioButton(
                text = "Data",
                checked = recipeOrder is RecipeOrder.Date,
                onCheck = { onOrderChange(RecipeOrder.Date(recipeOrder.order)) }
            )
            Spacer(modifier = Modifier.width(8.dp))
            DefaultRadioButton(
                text = "Cor",
                checked = recipeOrder is RecipeOrder.Color,
                onCheck = { onOrderChange(RecipeOrder.Color(recipeOrder.order)) }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            DefaultRadioButton(
                text = "Ascendente",
                checked = recipeOrder.order is OrderType.Ascending,
                onCheck = { onOrderChange(recipeOrder.copy(OrderType.Ascending)) }
            )
            Spacer(modifier = Modifier.width(8.dp))
            DefaultRadioButton(
                text = "Descendente",
                checked = recipeOrder.order is OrderType.Descending,
                onCheck = { onOrderChange(recipeOrder.copy(OrderType.Descending)) }
            )
        }
    }
}