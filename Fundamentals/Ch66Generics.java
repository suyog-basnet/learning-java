public class Ch66Generics {
    static class Box<T>{
        T item;
        public void setItem(T item){
            this.item = item;
        }

        public T getItem(){
            return this.item;
        }
    }

    static class Product<T, U>{
        T item;
        U price;

        Product(T item, U price){
            this.item = item;
            this.price = price;
        }

        public T getItem(){
            return this.item;
        }

        public U getPrice(){
        return this.price;
        }
    }
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.setItem("banana");
        System.out.println(box.getItem());

        Product<String, Double> product1 = new Product<>("apple", 0.50);
        Product<String, Integer> product2 = new Product<>("ticket", 15);

        System.out.println(product1.getItem());
        System.out.println(product1.getPrice());

        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());
    }
}
