package ipca.com.recipeappca.feature_recipe.presentation.add_edit_recipe.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ipca.com.recipeappca.feature_recipe.domain.model.InvalidRecipeException
import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.use_case.RecipeUseCases
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.runtime.State

@HiltViewModel
class AddEditRecipeViewModel @Inject constructor(
    private val recipeUseCases: RecipeUseCases,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _recipeTitle = mutableStateOf(RecipeTextFieldState(
        hint = "Nome da receita..."
    ))
    val recipeTitle: State<RecipeTextFieldState> = _recipeTitle

    private val _recipeIngredients = mutableStateOf(RecipeTextFieldState(
        hint = "Ingredientes..."
    ))
    val recipeIngredients: State<RecipeTextFieldState> = _recipeIngredients

    private val _recipeInstructions = mutableStateOf(RecipeTextFieldState(
        hint = "Modo de preparo..."
    ))
    val recipeInstructions: State<RecipeTextFieldState> = _recipeInstructions

    private val _recipeColor = mutableStateOf(Recipe.recipeColors.random().toArgb())
    val recipeColor: State<Int> = _recipeColor

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentRecipeId: Int? = null

    init {
        savedStateHandle.get<Int>("recipeId")?.let { recipeId ->
            if (recipeId != -1) {
                viewModelScope.launch {
                    recipeUseCases.getRecipeUseCase(recipeId)?.also { recipe ->
                        currentRecipeId = recipe.id
                        _recipeTitle.value = recipeTitle.value.copy(
                            text = recipe.title,
                            isHintVisible = false
                        )
                        _recipeIngredients.value = recipeIngredients.value.copy(
                            text = recipe.ingredients,
                            isHintVisible = false
                        )
                        _recipeInstructions.value = recipeInstructions.value.copy(
                            text = recipe.instructions,
                            isHintVisible = false
                        )
                        _recipeColor.value = recipe.color
                    }
                }
            }
        }
    }

    fun onEvent(event: AddEditRecipeEvent) {
        when (event) {
            is AddEditRecipeEvent.EnteredTitle -> {
                _recipeTitle.value = recipeTitle.value.copy(
                    text = event.value
                )
            }
            is AddEditRecipeEvent.ChangeTitleFocus -> {
                _recipeTitle.value = recipeTitle.value.copy(
                    isHintVisible = !event.focusState.isFocused &&
                            recipeTitle.value.text.isBlank()
                )
            }
            is AddEditRecipeEvent.EnteredIngredients -> {
                _recipeIngredients.value = recipeIngredients.value.copy(
                    text = event.value
                )
            }
            is AddEditRecipeEvent.ChangeIngredientsFocus -> {
                _recipeIngredients.value = recipeIngredients.value.copy(
                    isHintVisible = !event.focusState.isFocused &&
                            recipeIngredients.value.text.isBlank()
                )
            }
            is AddEditRecipeEvent.EnteredInstructions -> {
                _recipeInstructions.value = recipeInstructions.value.copy(
                    text = event.value
                )
            }
            is AddEditRecipeEvent.ChangeInstructionsFocus -> {
                _recipeInstructions.value = recipeInstructions.value.copy(
                    isHintVisible = !event.focusState.isFocused &&
                            recipeInstructions.value.text.isBlank()
                )
            }

            is AddEditRecipeEvent.ChangeColor -> {
                _recipeColor.value = event.color
            }
            is AddEditRecipeEvent.SaveRecipe -> {
                viewModelScope.launch {
                    try {
                        recipeUseCases.addRecipeUseCase(
                            Recipe(
                                title = recipeTitle.value.text,
                                ingredients = recipeIngredients.value.text,
                                instructions = recipeInstructions.value.text,
                                timestamp = System.currentTimeMillis(),
                                color = recipeColor.value,
                                id = currentRecipeId
                            )
                        )
                        _eventFlow.emit(UiEvent.SaveRecipe)
                    } catch (e: InvalidRecipeException){
                        _eventFlow.emit(
                            UiEvent.ShowSnackbar(
                                message = e.message ?: "Não foi possível guardar a receita"
                            )
                        )
                    }
                }
            }
        }
    }
    sealed class UiEvent {
        data class ShowSnackbar(val message: String): UiEvent()
        object SaveRecipe: UiEvent()
    }


}
