package oops.programm.customer;

public class person {
    String name ;
    int age ;
    String address;
    int num;
    String email;
    String Phone_no;
    static String Name1="Ram";
    void walk(){
        System.out.println(this);
    }
    person(){

    }
    person(String name){
        this.name=name;
    }
    person(String name,int age){
        this.name=name;
        this.age=age;
    }
    person(String name,int age,String address){
        this(name,age);
        this.address=address;
    }
    person(String name,int age,String address,int num){
        this.name=name;
        this.age=age;
        this.address=address;
        this.num=num;
    }
}
