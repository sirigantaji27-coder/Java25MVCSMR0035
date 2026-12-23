package week4;

class TarakDad {

    int height() {
        return 6;
    }
}

class Tarak extends TarakDad {

    int height() {
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {

        Tarak obj = new Tarak();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquring properties & methods from 1 class to another class

total 5

Single
Mutiple Level
Hierarchial

java doesnot

 */
