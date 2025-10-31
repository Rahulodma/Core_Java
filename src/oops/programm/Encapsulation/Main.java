package oops.programm.Encapsulation;

import oops.programm.Interface.RBI;
import oops.programm.Interface.SBI;

public class Main {
    public static void main(String[] args){
        Animal s=new Animal();
        s.setName("Elephant");
        System.out.println(s.getName());
        System.out.println(s.getLeg());
        SBI a=new SBI();
        RBI w=new RBI();
        System.out.println(a.getRateOfInterest());
        System.out.println(a.getDetail());
        System.out.println(w.getDetail());
        System.out.println(w.getRateOfInterest());


    }
}
