package me.cocoblue;

import me.cocoblue.dto.Car;

public class Main {
    public static void main(String[] args) {
        final Car constCarOne = new Car("A", "NamedCarOne");
        final Car constCarTwo = new Car();
        Car freeCar = new Car();

        System.out.println(constCarOne);

        // 안 돼야하지 않을까?
        constCarTwo.setBrand("B");
        constCarTwo.setModelName("NamedCarTwo");
        System.out.println(constCarTwo);

        // 안 돼야하지 않을까?
        constCarTwo.brand = "B-1";
        constCarTwo.modelName = "NamedCarTwo-1";
        System.out.println(constCarTwo);

        freeCar.setBrand("C");
        freeCar.setModelName("NamedCarThree");
        System.out.println(freeCar);
    }
}