public class Animal extends LivingBeing {

    String FoodHabits;
    int NoOfLegs;

    public Animal(String FoodHabits, int NoOfLegs, String name, String color) {
        super(name,color);
        this.FoodHabits = FoodHabits;
        this.NoOfLegs = NoOfLegs;
    }

    public int GetBreathCount() {
        return 30;
    }
    
}
