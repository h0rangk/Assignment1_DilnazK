public class PhoneShop {
    private Smartphone[] phones;
    private int count;

    public PhoneShop(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.phones = new Smartphone[capacity];
        this.count = 0;
    }

    public boolean add(Smartphone phone) {
        if (phone == null || count >= phones.length) {
            return false;
        }
        phones[count] = phone;
        count++;
        return true;
    }

    public Smartphone findById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) {
                return phones[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    phones[j] = phones[j + 1];
                }
                phones[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public double getAveragePrice() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += phones[i].getPrice();
        }
        return sum / count;
    }

    public void printInStock() {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (phones[i].isInStock()) {
                System.out.println(phones[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No smartphones in stock.");
        }
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Shop is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(phones[i]);
        }
    }

    public int getCount() {
        return count;
    }
}