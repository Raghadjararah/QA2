package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RecipeBook Tests")
public class TestRecipeBook {

    private RecipeBook recipeBook;
    private Recipe recipe1;
    private Recipe recipe2;

    @BeforeEach
    void setUp() throws RecipeException {
        recipeBook = new RecipeBook();
        recipe1 = new Recipe();
        recipe1.setName("Coffee");
        recipe1.setPrice("50");
        recipe1.setAmtCoffee("3");
        recipe1.setAmtMilk("1");
        recipe1.setAmtSugar("1");
        recipe1.setAmtChocolate("0");

        recipe2 = new Recipe();
        recipe2.setName("Mocha");
        recipe2.setPrice("60");
        recipe2.setAmtCoffee("3");
        recipe2.setAmtMilk("1");
        recipe2.setAmtSugar("1");
        recipe2.setAmtChocolate("1");
    }

    @Test
    @DisplayName("Test addRecipe valid")
    void testAddRecipeValid() {
        assertTrue(recipeBook.addRecipe(recipe1));
        Recipe[] recipes = recipeBook.getRecipes();
        assertEquals(recipe1, recipes[0]);
    }

    @Test
    @DisplayName("Test addRecipe invalid (duplicate)")
    void testAddRecipeDuplicate() {
        recipeBook.addRecipe(recipe1);
        assertFalse(recipeBook.addRecipe(recipe1), "Should not add duplicate recipe");
        assertEquals(recipe1, recipeBook.getRecipes()[0]);
    }
    
    @Test
    @DisplayName("Test addRecipe invalid (full capacity)")
    void testAddRecipeFullCapacity() {
        recipeBook.addRecipe(recipe1);
        recipeBook.addRecipe(recipe2);
        Recipe recipe3 = new Recipe(); recipe3.setName("R3");
        Recipe recipe4 = new Recipe(); recipe4.setName("R4");
        Recipe recipe5 = new Recipe(); recipe5.setName("R5");
        assertTrue(recipeBook.addRecipe(recipe3));
        assertTrue(recipeBook.addRecipe(recipe4));
        
        assertFalse(recipeBook.addRecipe(recipe5), "Should not add more than 4 recipes");
    }

    @Test
    @DisplayName("Test deleteRecipe valid")
    void testDeleteRecipeValid() {
        recipeBook.addRecipe(recipe1);
        String name = recipeBook.deleteRecipe(0);
        assertEquals("Coffee", name);
        assertEquals("", recipeBook.getRecipes()[0].getName(), "Recipe name should be empty string after deletion");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("Test deleteRecipe invalid (empty slot)")
    void testDeleteRecipeInvalid(int index) {
        String name = recipeBook.deleteRecipe(index);
        assertNull(name);
        assertNull(recipeBook.getRecipes()[index]);
    }

    @Test
    @DisplayName("Test editRecipe valid")
    void testEditRecipeValid() {
        recipeBook.addRecipe(recipe1);
        String name = recipeBook.editRecipe(0, recipe2);
        assertEquals("Coffee", name);
        assertEquals(recipe2, recipeBook.getRecipes()[0]);
    }

    @Test
    @DisplayName("Test editRecipe invalid")
    void testEditRecipeInvalid() {
        String name = recipeBook.editRecipe(0, recipe2);
        assertNull(name);
    }
    
    @Test
    @DisplayName("Test timeout")
    void testTimeout() {
        assertTimeoutPreemptively(Duration.ofMillis(100), () -> {
            recipeBook.getRecipes();
        });
    }
}
