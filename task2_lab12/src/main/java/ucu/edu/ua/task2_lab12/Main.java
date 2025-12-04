package ucu.edu.ua.task2_lab12;

public class Main {
    public static void main(String[] args) {
        Group<Integer> nestedGroup = new Group<>();
        nestedGroup.addTask(new Signature<>(System.out::println)).addTask(new Signature<>(x -> System.out.println("x^2: " + x * x)));
        
        Group<Integer> group = new Group<>();
        group.addTask(nestedGroup).addTask(new Signature<>(x -> System.out.println("x^3: " + x * x * x)));
        
        System.out.println("--- Starting group application ---");
        group.apply(10);
        System.out.println("--- Group application finished ---");
        System.out.println("Outer Group ID: " + group.getHeader("group-id"));
    }
}