package lab34.classes;

import java.util.ArrayList;
import java.util.Objects;

public class Cafeteria {
    private String name;
    private ArrayList<Meal> availableMeals;

    public Cafeteria(String name) {
        this.name = name;
        this.availableMeals = new ArrayList<>();
    }

    public void addMeal(Meal meal) {
        availableMeals.add(meal);
    }

    public Meal serveMeal(String mealType) {
        for (Meal meal : availableMeals) {
            if (meal.getType().equalsIgnoreCase(mealType)) {
                System.out.println("Из столовой принесли ужин: " + meal.getType() + ".");
                return meal;
            }
        }
        return null;
    }

    public ArrayList<Meal> getAvailableMeals() {
        return availableMeals;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cafeteria cafeteria = (Cafeteria) o;
        return Objects.equals(name, cafeteria.name) &&
               Objects.equals(availableMeals, cafeteria.availableMeals);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, availableMeals);
    }
}
