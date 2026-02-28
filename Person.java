public class Person {
    int age=23;
    int weight=56;
    String color="Light";

    void eat(){
        System.out.println("I am Eating");
    }

    void sleep(){
        System.out.println("I am Sleeping");
    }

    public static void main(String[] args) {
        Person p=new Person();
        System.out.println(p.age);
        System.out.println(p.weight);
        System.out.println(p.color);
       p.eat();
       p.sleep();
    }
}
