public class Money {
    private final int euros;
    private final int cents;

    public Money(int euros, int cents){
        this.euros = euros;
        this.cents = cents;
    }

    public int getEuros(){
        return this.euros;
    }

    public int getCents(){
        return this.cents;
    }

    public String toStrin(){
        String zero = "";
        if (cents <= 10){
            zero = "0";
        }
        return getEuros() + "." + zero + getCents() + "e";
    }

    public Money plus(Money addition){
        Money newMoney = new Money(this.euros + addition.euros, this.cents + addition.cents);
        return newMoney;
    }

    public boolean lessThan(Money compared){
        if(this.euros < compared.euros){
            return true;
        }

        if (this.euros == compared.euros){
            if(this.cents < compared.cents){
                return true;
            }
        }

        return false;
    }
}
