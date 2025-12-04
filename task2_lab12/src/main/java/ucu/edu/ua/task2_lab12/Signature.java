package ucu.edu.ua.task2_lab12;


import java.util.function.Consumer;

public class Signature<T> extends Task<T> {
    public Consumer<T> consumer;
    public Signature(Consumer<T> consumer) {
        this.consumer = consumer;
    }

    public void apply(T arg) {
        this.freeze();
        String groupId = this.getHeader("group-id");
        if (groupId != null) {
            System.out.println("Applying Signature (ID: " + this.getId() + ") with group-id: " + groupId + " | Value: " + arg);
        }
        
        consumer.accept(arg);
    }
}