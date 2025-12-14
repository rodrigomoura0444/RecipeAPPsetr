package ipca.com.recipeappca.feature_recipe.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import ipca.com.recipeappca.ui.theme.OrangeRed
import ipca.com.recipeappca.ui.theme.LimeGreen
import ipca.com.recipeappca.ui.theme.SkyBlue
import ipca.com.recipeappca.ui.theme.CoralPink
import ipca.com.recipeappca.ui.theme.GoldenYellow

@Entity
data class Recipe(
    val title: String,
    val ingredients: String,
    val instructions: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey val id: Int? = null

){
    companion object {
        val recipeColors = listOf(OrangeRed, LimeGreen, SkyBlue, CoralPink, GoldenYellow)
    }
}

class InvalidRecipeException(message: String): Exception(message)

