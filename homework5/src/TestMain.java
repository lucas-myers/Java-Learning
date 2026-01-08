public class TestMain {
    public static void main(String[] args) {

        Mobile obj1 = new Mobile("Apple", 128, 50);

        System.out.println("Initial Mobile Details:");
        obj1.display();

        obj1.charge();

        obj1.useStorage(20);

        System.out.println("\nFinal Details:");
        obj1.display();
    }
}