package ipca.com.recipeappca.feature_recipe.presentation.add_edit_recipe.viewmodels

import androidx.compose.ui.focus.FocusState

sealed class AddEditRecipeEvent {
    data class EnteredTitle(val value: String): AddEditRecipeEvent()
    data class ChangeTitleFocus(val focusState: FocusState): AddEditRecipeEvent()
    data class EnteredIngredients(val value: String): AddEditRecipeEvent()
    data class ChangeIngredientsFocus(val focusState: FocusState): AddEditRecipeEvent()
    data class EnteredInstructions(val value: String): AddEditRecipeEvent()
    data class ChangeInstructionsFocus(val focusState: FocusState): AddEditRecipeEvent()
    data class ChangeColor(val color: Int): AddEditRecipeEvent()
    object SaveRecipe: AddEditRecipeEvent()
}


