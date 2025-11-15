package Push_Observer_Design_Pattern.StringOperations;

import Push_Observer_Design_Pattern.Observable.Observable;
import Push_Observer_Design_Pattern.Observer.DecrementObserver;
import Push_Observer_Design_Pattern.Observer.IncrementObserver;
import Push_Observer_Design_Pattern.Observer.Observer;

import java.util.ArrayList;

public class StringOperations implements Observable {
    private final ArrayList<Observer> observerList;
    private String str;

    public StringOperations(){
        this.observerList = new ArrayList<>();
        this.str = "";
    }

    @Override
    public void registerObserver(Observer obj) {
        observerList.add(obj);
    }

    @Override
    public void unRegisterObserver(Observer obj) {
        observerList.remove(obj);
    }

    @Override
    public void notifyObserver(String updateType, String update) {
        for(Observer obj: observerList){
            if(obj instanceof IncrementObserver && updateType.equals("increment")){
                obj.update(update);
            }

            if(obj instanceof DecrementObserver && updateType.equals("decrement")){
                obj.update(update);
            }
        }
    }

    public void incrementString(String update){
        this.str = this.str + update;

        notifyObserver("increment", "New String after update: "+this.str+" and updated value: "+update);
    }

    public void decrementString(int length){
        if(length > this.str.length()){
            this.str = "";
        }

        this.str = this.str.substring(0, this.str.length() - length);

        notifyObserver("decrement", "New String after update: "+this.str+" and decreased length: "+length);
    }
}
