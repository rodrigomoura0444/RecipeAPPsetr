package ipca.com.recipeappca.feature_recipe.presentation.recipes.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ipca.com.recipeappca.feature_recipe.domain.model.Recipe
import ipca.com.recipeappca.feature_recipe.domain.use_case.RecipeUseCases
import ipca.com.recipeappca.feature_recipe.domain.util.RecipeOrder
import ipca.com.recipeappca.feature_recipe.domain.util.OrderType
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class RecipesViewModel @Inject constructor(
    private val recipeUseCases: RecipeUseCases
) : ViewModel() {

    private val _state = mutableStateOf(RecipesState())
    val state: State<RecipesState> = _state
    private var recentlyDeletedRecipe: Recipe? = null

    private var getRecipesJob: Job? = null

    init {
        getRecipes(RecipeOrder.Date(OrderType.Descending))
    }



    fun onEvent(event: RecipesEvent){
        when(event) {
            is RecipesEvent.Order -> {
                if (state.value.recipeOrder::class == event.recipeOrder::class &&
                    state.value.recipeOrder.order == event.recipeOrder.order
                ) {
                    return
                }
                getRecipes(event.recipeOrder)
            }
            is RecipesEvent.DeleteRecipe -> {
                viewModelScope.launch {
                    recipeUseCases.deleteRecipeUseCase(event.recipe)
                    recentlyDeletedRecipe = event.recipe
                }
            }
            is RecipesEvent.RestoreRecipe -> {
                viewModelScope.launch {
                    recipeUseCases.addRecipeUseCase(recentlyDeletedRecipe ?: return@launch)
                    recentlyDeletedRecipe = null
                }
            }
            is RecipesEvent.ToggleOrderSection -> {
                _state.value = state.value.copy(
                    isOrderSectionVisible = !state.value.isOrderSectionVisible
                )
            }
        }

    }

    private fun getRecipes(recipeOrder: RecipeOrder) {
        getRecipesJob?.cancel()
        getRecipesJob = recipeUseCases.getRecipesUseCase(recipeOrder)
            .onEach { recipes ->
                _state.value = state.value.copy(
                    recipes = recipes,
                    recipeOrder = recipeOrder
                ) }
            .launchIn(viewModelScope)
    }
}


