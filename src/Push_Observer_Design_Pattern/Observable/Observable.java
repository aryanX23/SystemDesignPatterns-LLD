package Push_Observer_Design_Pattern.Observable;

import Push_Observer_Design_Pattern.Observer.Observer;

public interface Observable {
    public void registerObserver(Observer obj);

    public void unRegisterObserver(Observer obj);

    public void notifyObserver(String updateType, String update);
}
