package ipca.com.recipeappca.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ipca.com.recipeappca.feature_recipe.data.data_source.RecipeDatabase
import ipca.com.recipeappca.feature_recipe.data.repository.RecipeRepositoryImpl
import ipca.com.recipeappca.feature_recipe.domain.repository.RecipeRepository
import ipca.com.recipeappca.feature_recipe.domain.use_case.AddRecipeUseCase
import ipca.com.recipeappca.feature_recipe.domain.use_case.DeleteRecipeUseCase
import ipca.com.recipeappca.feature_recipe.domain.use_case.GetRecipeUseCase
import ipca.com.recipeappca.feature_recipe.domain.use_case.GetRecipesUseCase
import ipca.com.recipeappca.feature_recipe.domain.use_case.RecipeUseCases
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule{


    @Provides
    @Singleton
    fun provideRecipeDatabase(app: Application): RecipeDatabase {
        return Room.databaseBuilder(
            app,
            RecipeDatabase::class.java,
            RecipeDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideRecipeRepository(db: RecipeDatabase): RecipeRepository {
        return RecipeRepositoryImpl(db.recipeDao)
    }

    @Provides
    @Singleton
    fun provideRecipeUseCases(repository: RecipeRepository): RecipeUseCases {
        return RecipeUseCases(
            getRecipesUseCase = GetRecipesUseCase(repository),
            deleteRecipeUseCase = DeleteRecipeUseCase(repository),
            addRecipeUseCase = AddRecipeUseCase(repository),
            getRecipeUseCase = GetRecipeUseCase(repository)

        )
    }


}
