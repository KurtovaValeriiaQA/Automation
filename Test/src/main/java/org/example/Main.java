package org.example;

public class Main {
    void main() {
        {
            double pricePerUnit = 550; // цена одной единицы товара
            double weightPerUnit = 0.8;  // вес одной единицы в килограммах
            int quantity = 2;            // количество единиц
            boolean hasDiscount = true;   // есть ли льгота на пошлинуДалее выполните расчёты:

            double totalGoodPrice = goodPrice(pricePerUnit, quantity, hasDiscount);
            System.out.println("Goods price is " + totalGoodPrice);

            double totalGoodWeight = goodWeight(weightPerUnit, quantity);
            System.out.println("Good weight is " + totalGoodWeight + " kg");

            double totalDeliveryPrice = deliveryPrice(totalGoodWeight);
            System.out.println("Delivery price is " + totalDeliveryPrice);

            double totalTaxPrice = totalTax(totalGoodPrice, hasDiscount);
            System.out.println("Total tax is " + totalTaxPrice);

            double finalPrice = priceAfterAllCalculation(totalGoodPrice, totalDeliveryPrice, totalTaxPrice);
            System.out.println("Price yo pay is " + finalPrice);


        }
    }
     public static double goodPrice ( double price, int quantity, boolean isDiscount){
            double totalPrice = price * quantity;
            if (totalPrice > 50 && isDiscount) {
                totalPrice = (totalPrice - (totalPrice * 0.1));
            }
            return totalPrice;
        }


    public static double goodWeight(double weight, int quantity) {
        return weight * quantity;
    }

    public static double deliveryPrice(double totalGoodWeight) {
        int price;
        if (totalGoodWeight < 2) {
            price = 5;
        } else {
            price = 12;
        }
        return price;
    }

    public static double totalTax(double goodPrice, boolean isDiscount) {
        double tax;
        if (goodPrice > 100 && !isDiscount) {
            tax = goodPrice * 0.1;
        } else {
            tax = 0;
        }
        return tax;
    }
    public static double priceAfterAllCalculation (double totalPrice, double deliveryPrice, double totalTax){
        return totalPrice + deliveryPrice + totalTax;
    }

}




