package oops.programm.Interface;

public class SBI implements Bank{

    @Override
    public int getRateOfInterest() {
        return 4;
    }

    @Override
    public String getDetail() {
        return "this is SBI Bank";
    }
}
