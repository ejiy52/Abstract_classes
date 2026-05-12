package models;

public abstract class Recipes {
    protected String name;
    protected String dishType;

    public Recipes(String name, String dishType) {
        setName(name);
        setDishType(dishType);
    }

    public abstract void showIngredients();

    public abstract void showRecipe();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDishType() {
        return dishType;
    }

    public void setDishType(String dishType) {
        if (dishType.equalsIgnoreCase("вегетарианский") || dishType.equalsIgnoreCase("обычный")) {
            this.dishType = dishType;
        } else {
            try {
                throw new Exception("Not correct type. The dish can be regular or vegetarian.");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
