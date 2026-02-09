class animal{
    void eat(){
        System.out.println("The animal is eating.");
    }
}

class lion extends animal{
    void roar(){
        System.out.println("Lion class roar method.");
    }
}


class Babylion extends lion{
    void weep(){
        System.out.println("Babylion class weep function.");
    }
}

class main2{
    public static void main(String[] args) {
        Babylion b1 = new Babylion();
        b1.eat();
        b1.roar();
        b1.weep();
    }
}