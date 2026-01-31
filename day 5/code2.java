class Animal{
    void sound(){
    System.out.println("Animal");
    }
}
class Mamals extends Animal{
    void noise(){
    System.out.println("Mamals");
}
}
class Humans extends Mamals{
    void colour(){
        System.out.println("colour");
    }
}
class code2{
    public static void main(String[]args){
        Humans hu=new Humans();
        hu.sound();
        hu.noise();
        hu.colour();
    }
}