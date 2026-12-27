public class Main {
    public static void main(String[] args) {
        PhoneShop shop = new PhoneShop(3);

        Smartphone phone1 = new Smartphone("iPhone 15", 1000.0, 256);
        Smartphone phone2 = new Smartphone("Samsung S24", 850.0);
        Smartphone phone3 = new Smartphone("Pixel 9", 750.0, 128);

        shop.add(phone1);
        shop.add(phone2);
        shop.add(phone3);

        boolean addedExtra = shop.add(new Smartphone("Xiaomi 14", 600.0));
        System.out.println("Added 4th phone to full shop: " + addedExtra);

        System.out.println("\nAll smartphones:");
        shop.printAll();

        System.out.printf("\nAverage price: $%.2f%n", shop.getAveragePrice());

        phone1.applyDiscount(10);
        System.out.println("\nAfter 10% discount on iPhone 15:");
        System.out.println(phone1);

        System.out.println("\nSelling Samsung S24: " + phone2.sell());
        System.out.println("Selling Samsung S24 again: " + phone2.sell());

        System.out.println("\nSmartphones currently in stock:");
        shop.printInStock();

        phone2.restock();
        System.out.println("\nAfter restocking Samsung S24, in stock: " + phone2.isInStock());

        int targetId = phone3.getId();
        System.out.println("\nSearch by ID " + targetId + ": " + shop.findById(targetId));

        System.out.println("Remove ID " + targetId + ": " + shop.removeById(targetId));
        System.out.println("All smartphones after removal:");
        shop.printAll();

        System.out.println("\nTesting validation:");
        try {
            new Smartphone("Broken Phone", -500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid price: " + e.getMessage());
        }

        try {
            phone1.setModel("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected blank model: " + e.getMessage());
        }
    }
}