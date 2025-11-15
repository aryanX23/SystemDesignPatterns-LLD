package Push_Observer_Design_Pattern.Observer;

public class DecrementObserver implements Observer{
    @Override
    public void update(String update) {
        System.out.println("Decrement Observer Reporting Changes: "+update);
    }
}
