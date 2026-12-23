package week4;

class Mom {
    int height() {
        return 6;
    }

}

class Sister extends Mom {
}

class Brother extends Mom {
}

public class HierarEx {
    public static void main(String[] args) {

        Sister s = new Sister();
        Brother b = new Brother();

        System.out.println(b.height());
        System.out.println(s.height());


    }
}
