package oops.programm.Interface;

public class RBI implements Bank{

    @Override
    public int getRateOfInterest() {
        return 7;
    }

    @Override
    public String getDetail() {
        return "This is RBI Bank";
    }
}
