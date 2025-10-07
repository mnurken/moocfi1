public class Container {
    private int state;

    public Container() {
        this.state = 0;
    }

    public int getState(){
        return this.state;
    }

    public void add (int amount){
        if (amount >= 0){
            if (this.state < 100){
                if ((this.state + amount) > 100 || (this.state + amount) == 100){
                    this.state = 100;
                } else if (this.state + amount < 100){
                    this.state += amount;
                }
            }else if (this.state == 100){
                this.state += 0;
            }
        }
    }

    public void addd(int amount){
        if (amount < 0) {
            return; // ignore negative input
        }

        this.state += amount;
        if (this.state > 100) {
            this.state = 100;
        }
    }

    public void move(int amount, Container secondContainer){
        if (amount < 0) {
            return;
        }

        if (amount > this.state) {
            amount = this.state;
        }
            this.state -= amount;
            secondContainer.addd(amount);
    }


    public void remove(int amount){
        if (this.state == 0){
            return;
        }
        if (this.state < amount){
            this.state = 0;
        }else {
        this.state -= amount;
        }
    }
}
