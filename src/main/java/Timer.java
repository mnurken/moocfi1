import java.security.cert.X509Certificate;

public class Timer {
    private ClockHand handSeconds;
    private ClockHand seconds;

    public Timer (){
        this.handSeconds = new ClockHand(100);
        this.seconds = new ClockHand(60);
    }

    public void advance(){
        this.handSeconds.advance();

        if (this.handSeconds.value() == 0){
            this.seconds.advance();
        }
    }

    public String toString(){
        return this.seconds + ":" + this.handSeconds;
    }
}
