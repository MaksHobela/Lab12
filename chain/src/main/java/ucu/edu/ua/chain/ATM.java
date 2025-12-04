package ucu.edu.ua.chain;

public class ATM {
    public Component firstComponent;
    public ATM(){
        this.firstComponent = new Component50();
        Component component20 = new Component20();
        Component component10 = new Component10();
        Component component1 = new Component1();
        firstComponent.setNext(component20);
        component20.setNext(component10);
        component10.setNext(component1);
    }
    public void process(int amount){
        System.out.println("Started processing of" + amount);
        this.firstComponent.process(amount);
    }
}
