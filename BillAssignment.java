class BillAssignment{

        static double price;

        public static double calculateBill(int unit){
        if(unit>=0 && unit<=100){
                price = unit*2;
                System.out.println("price: "+price);
        }

        else if(unit>=101 && unit <=300){
            price = 200 + (unit-100)*4;
            System.out.println(price);

        }

        else if(unit>300){
            price = 1000+(unit-300)*6;
            System.out.println(price);
            
        }

        else{
            System.out.println("Not Allow");
        }


    if(price>2000){
        return price + price*0.01;
    }
    return price;
    }


    public static void main(String[] args) {
        int unit = 2000;
        calculateBill(unit);
    }


}

