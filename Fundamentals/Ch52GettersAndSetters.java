public class Ch52GettersAndSetters {
    static class Car{
        private String model;
        private String color;
        private int price;

        Car(String model, String color, int price){
            this.model = model;
            this.color = color;
            this.price = price;
        }

        // void setModel(String model){
        //     this.model = model;
        // }

        void setColor(String color){
            this.color = color;
        }

        void setPrice(int price){
            if(price < 0){
                System.out.println("Price can't be negative");
            }
            else{
                this.price = price;
            }
        }

        String getColor(){
            return this.color;
        }

        String getModel(){
            return this.model;
        }

        String getPrice(){
            return "$" + this.price;
        }

        void drive(){
            System.out.println("You drive the "+ this.color + " "+ this.model);
        }
    }
    public static void main(String[] args) {
        Car car = new Car("Bentley", "purple", 10000);
        car.setPrice(12000);
        System.out.println(car.getColor() + " "+ car.getModel() + " "+ car.getPrice());

    }
}
