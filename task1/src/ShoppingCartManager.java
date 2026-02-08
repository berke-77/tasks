public class ShoppingCartManager {
    private Item[] items;
    private int count;

    public ShoppingCartManager(int capacity) {
        this.items = new Item[capacity];
        this.count = 0;
    }


    public void add(Item item) {
        if (count < items.length) {
            items[count] = item;
            count++;
            System.out.println("Sistem : " + item.getName() + " sepete eklendi.");
        }
        else {
            System.out.println("Hata : Sepet dolu!");
        }
    }


    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            if (item != null) {
                total += item.getSalePrice();
            }
        }
        return total;
    }

}