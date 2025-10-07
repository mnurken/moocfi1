public class PaymentTerminal {
    private double money;
    private int affordableMeals;
    private int heartyMeals;

    public PaymentTerminal(){
        this.money = 1000;
    }

    public double eatAffordably(double payment){
        double mealCost = 2.50;
        if (payment >= mealCost) {
            this.money = this.money + mealCost;
            this.affordableMeals++;
            payment -= mealCost;
            return payment;
        }else {
            return payment;
        }
    }

    public double eatHeartily(double payment){
        double mealCost = 4.30;
        if (payment >= mealCost) {
            this.money = this.money + mealCost;
            this.heartyMeals++;
            payment -= mealCost;
            return payment;
        }else {
            return payment;
        }
    }

    public boolean eatAffordably(PaymentCard card){
        double mealCost = 2.50;
        if (card.getBalance() >= mealCost){
            this.affordableMeals++;
            return card.takeMoney(mealCost);
        } else {
            return false;
        }
    }

    public boolean eatHeartily(PaymentCard card) {
        double mealCost = 4.30;
        if(card.getBalance() >= mealCost){
            heartyMeals++;
            return card.takeMoney(mealCost);
        } else {
            return false;
        }
    }

    public void addMoneyToCard(PaymentCard card, double sum){
        card.addMoney(sum);
    }

    public String toString() {
        return "money: " + this.money + ", number of sold afforable meals: " + this.affordableMeals + ", number of sold hearty meals: " + this.heartyMeals;
    }
}
