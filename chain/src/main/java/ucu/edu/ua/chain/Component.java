package ucu.edu.ua.chain;
import lombok.Getter;
import lombok.Setter;

public abstract class Component {
    @Getter @Setter
    private int denomination;
    private Component next;

    public Component(int denomination){
        this.denomination = denomination;
    }

    public void setNext(Component next){
        this.next = next;
    }

    public void process(int amount){
        int count = amount / denomination;
        int newAmount = amount % denomination;

        if (count > 0){
            System.out.println("You received " + denomination + " x " + count);
        }

        if (next != null){
            if (newAmount > 0){
                next.process(newAmount);
            }
        } else if (newAmount > 0) {
            throw new IllegalArgumentException("No possibility to process: remaining amount is " + newAmount);
        }
    }
}