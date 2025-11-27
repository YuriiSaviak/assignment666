package designpattern.observer;


public class ConcreteObserver implements IObserver {

    private String userName;

    public ConcreteObserver(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(String availability) {
        System.out.println("Hello " + userName + ", the product is now '" + availability + "'.");
    }


    public void addSubscriber(ISubject subject) {
        subject.registerObserver(this);
    }


    public void removeSubscriber(ISubject subject) {
        subject.removeObserver(this);
    }
}
