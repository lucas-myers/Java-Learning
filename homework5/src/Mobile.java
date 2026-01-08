public class Mobile {

    private String brand;
    private int storage;
    private int battery;

    public Mobile(String brand, int storage, int battery) {
        this.brand = brand;
        this.storage = storage;
        this.battery = battery;
    }

    public void charge() {
        battery += 30;
        if (battery > 100) {
            battery = 100;
        }
    }

    public void useStorage(int usedStorage) {
        if (usedStorage > storage) {
            System.out.println("Not enough storage");
        } else {
            storage -= usedStorage;
            System.out.println("After using " + usedStorage + "GB:");
            System.out.println("Remaining storage: " + storage + "GB, Battery: " + battery + "%");
        }
    }

    public void display() {
        System.out.println("Brand: " + brand + ", Storage: " + storage + "GB, Battery: " + battery + "%");
    }
}
