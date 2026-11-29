package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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




/*
Задача: рассчитать стоимость заказа
Напишите программу в одном методе public static void main(String[] args). Она должна рассчитать, сколько покупатель заплатит за заказ с учётом стоимости товаров, доставки и пошлины.

В начале программы задайте четыре переменные:
double pricePerUnit = 25.50; // цена одной единицы товара
double weightPerUnit = 0.8;  // вес одной единицы в килограммах
int quantity = 4;            // количество единиц
boolean hasDiscount = true;   // есть ли льгота на пошлинуДалее выполните расчёты:


Посчитайте стоимость товаров.
Посчитайте общий вес заказа.

Рассчитайте доставку:
если общий вес не больше 2 кг — доставка стоит 5;
если вес больше 2 кг — доставка стоит 12.

Рассчитайте пошлину:
если стоимость товаров больше 100 и льготы нет — пошлина составляет 10% от стоимости товаров;
иначе пошлина равна 0.

Если покупатель имеет льготу и стоимость товаров больше 50, предоставьте скидку 10% на товары.
Выведите стоимость товаров, доставку, пошлину, скидку и итоговую сумму к оплате.Все расчёты и условия разместите внутри main. Для вывода используйте System.out.println.


Попробуйте изменить значения четырёх переменных и запустить программу снова. Например, проверьте заказ с льготой и без неё, лёгкий и тяжёлый заказ, а также заказ дешевле и дороже 100.
Подсказка: сначала рассчитайте скидку, затем пошлину с учётом скидки. Итоговая сумма = стоимость товаров − скидка + доставка + пошлина.

Все оформить как пул реквест из новой ветки в мастер ветку. В том же проекте, который создавали на первом уроке все подсчеты делаем в отдельных методах, а не в main
 */