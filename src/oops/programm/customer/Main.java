package oops.programm.customer;

public class Main {
    public static void main(String[] args){
        person p=new person("ram",12,"Noida",3434343);

        p.walk();
        System.out.println("my name is "+p.name);
        System.out.println("my age is "+p.age);
        person p1=new person();
        System.out.println(p1);
        System.out.println(p.name);
        System.out.println(p.age);
        System.out.println(p.address);
        System.out.println(person.Name1);
        System.out.println(p.num);
    }
}
