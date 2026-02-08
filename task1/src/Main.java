//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("*****************************");
        System.out.println("Alışveriş Sepeti Simülasyonu");

        Item laptop = new Item("Laptop", "Acer", 25000, 20000);
        Item mobilePhone = new Item("Telefon", "Samsung", 15000, 10000);

        ShoppingCartManager cartManager = new ShoppingCartManager(5);
        cartManager.add(laptop);
        cartManager.add(mobilePhone);
        System.out.println("-----------------------------");

        System.out.println(laptop.getName() + " Satış Fiyatı : " + laptop.getSalePrice());
        System.out.println(mobilePhone.getName() + " Satış Fiyatı : " + mobilePhone.getSalePrice());
        System.out.println("Sepetteki Ürünlerin Toplam Fiyatı : " + cartManager.calculateTotal());
        System.out.println(laptop.getName() + " Ürün Karı: " + laptop.calculateProfit());
        System.out.println(mobilePhone.getName() + " Ürün Karı: " + laptop.calculateProfit());
        System.out.println("-----------------------------");

        laptop.increasePrice();
        mobilePhone.increasePrice();
        System.out.println(laptop.getName() + " %20 Zamlı Satış Fiyatı : " + laptop.getSalePrice());
        System.out.println(mobilePhone.getName() + " %20 Zamlı Satış Fiyatı : " + mobilePhone.getSalePrice());

        System.out.println("Sepetteki Ürünlerin Toplam Fiyatı : " + cartManager.calculateTotal());
        System.out.println("********************************");

        Rectangle rectangle = new Rectangle(7.5, 3.4);


        System.out.println("Dikdörtgen Hesaplaması");
        System.out.println("Genişlik: " + rectangle.getWidth());
        System.out.println("Yükseklik: " + rectangle.getHeight());
        System.out.println("-----------------------------");

        System.out.println("Dikdörtgenin Alanı: " + rectangle.calculateArea());
        System.out.println("Dikdörtgenin Çevresi: " + rectangle.calculatePerimeter());

        System.out.println("********************************");
        System.out.println("3'e 5'e Bölünebilen Sayılar");

        NumberCheck numberCheck = new NumberCheck();
        numberCheck.checkNumbers();
    }
}