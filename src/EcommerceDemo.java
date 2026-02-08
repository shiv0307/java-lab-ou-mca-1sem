abstract class ECommerce {

    abstract void displayProductDetails();

    void paymentMode() {
        System.out.println("Payment can be done using Credit Card / UPI / Net Banking");
    }
}

class Electronics extends ECommerce {

    void displayProductDetails() {
        System.out.println("Product Category : Electronics");
        System.out.println("Product Name     : Laptop");
        System.out.println("Price            : Rs. 55000");
    }
}

class Clothing extends ECommerce {

    void displayProductDetails() {
        System.out.println("Product Category : Clothing");
        System.out.println("Product Name     : Shirt");
        System.out.println("Price            : Rs. 1500");
    }
}

class EcommerceDemo {
    public static void main(String[] args) {

        ECommerce product;

        product = new Electronics();   // Dynamic Polymorphism
        product.displayProductDetails();
        product.paymentMode();

        System.out.println("--------------------------------");

        product = new Clothing();      // Dynamic Polymorphism
        product.displayProductDetails();
        product.paymentMode();
    }
}
