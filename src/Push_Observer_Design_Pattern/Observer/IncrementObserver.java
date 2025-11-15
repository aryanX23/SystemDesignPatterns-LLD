package Push_Observer_Design_Pattern.Observer;

public class IncrementObserver implements Observer{
    @Override
    public void update(String update) {
        System.out.println("Increment Observer Reporting changes: "+ update);
    }
}
