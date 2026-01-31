class Animal{
    void sound(){
        System.out.println("Animal");
    }
}
class Cat extends Animal {
    void meyow(){
        System.out.println("meyow");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("bark");
    }
}
class code3{
    public static void main(String[]args){
        Cat ct=new Cat();
        Dog dg=new Dog();
        dg.bark();
        ct.meyow();
        dg.sound();
    }
}