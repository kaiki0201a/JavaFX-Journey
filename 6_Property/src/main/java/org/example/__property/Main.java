package org.example.__property;

public class Main {
    static void main() {
        MyNumber example = new MyNumber();
        example.numberProperty().addListener((observableValue, oldValue, newValue) -> {
            System.out.println(observableValue);
            System.out.println(oldValue);
            System.out.println(newValue);
        });
        example.setNumber(10);
        example.setNumber(11);
        example.setNumber(12);
    }
}
