public class PolymorphismDemo {
    static void performAction(Entity entity) {
        entity.action();
    }
    public static void main(String[] args){
        Human human = new Human();
        Robot robot = new Robot();

        System.out.println("\n=== Method Overriding ===");
        human.action();
        robot.action();

        System.out.println("\n=== Method Overloading ===");
        human.displayDetails("This is human entity.");
        human.displayDetails("This is human entity.");
        human.displayDetails("This is a robot entity.");

        System.out.println("\n=== Runtime Polymorphism ===");
        performAction(human);
        performAction(robot);

    }
}
