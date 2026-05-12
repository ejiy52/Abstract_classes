package models;

public class Porridge extends Recipes {
    private String ingredients;
    private String recipeDescription;

    public Porridge(String name, String dishType, String ingredients, String recipeDescription) {
        super(name, dishType);
        setIngredients(ingredients);
        setRecipeDescription(recipeDescription);
    }

    @Override
    public void showIngredients() {
        System.out.printf("БЛЮДО: Каша %s           ТИП: %s\n" +
                "--------------------------------------------------\n" +
                "СОСТАВ: %s\n" +
                "--------------------------------------------------\n", name, dishType, ingredients);
    }

    @Override
    public void showRecipe() {
        System.out.printf("РЕЦЕПТ: %s", recipeDescription);
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getRecipeDescription() {
        return recipeDescription;
    }

    public void setRecipeDescription(String recipeDescription) {
        this.recipeDescription = recipeDescription;
    }
}
