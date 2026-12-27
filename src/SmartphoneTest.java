public class SmartphoneTest {
    public static void main(String[] args) {
        Smartphone phone1 = new Smartphone("iPhone 15", 1000.0, 256);
        check("Constructor", phone1.getModel().equals("iPhone 15") && phone1.getStorageGb() == 256);

        Smartphone phone2 = new Smartphone("Samsung", 800.0);
        check("Default storage", phone2.getStorageGb() == 128);

        phone1.applyDiscount(50);
        check("Discount", phone1.getPrice() == 500.0);

        check("Sell", phone1.sell() && !phone1.sell());

        PhoneShop shop = new PhoneShop(2);
        shop.add(phone1);
        shop.add(phone2);
        check("Find and remove", shop.findById(phone1.getId()) == phone1 && shop.removeById(phone1.getId()));

        PhoneShop emptyShop = new PhoneShop(3);
        check("Empty shop average", emptyShop.getAveragePrice() == 0.0);

        PhoneShop smallShop = new PhoneShop(1);
        smallShop.add(phone2);
        check("Full shop", !smallShop.add(phone1));

        try {
            new Smartphone("Phone", 0);
            check("Invalid price", false);
        } catch (IllegalArgumentException e) {
            check("Invalid price", true);
        }

        try {
            new Smartphone("", 500.0);
            check("Invalid model", false);
        } catch (IllegalArgumentException e) {
            check("Invalid model", true);
        }
    }

    static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}