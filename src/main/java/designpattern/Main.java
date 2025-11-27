package designpattern;

import designpattern.factory.*;
import designpattern.adapter.*;
import designpattern.observer.*;

public class Main {

    public static void main(String[] args) {
        dbEngines();
        System.out.println();
        sleep(2000);

        employeesAdapterDemo();
        System.out.println();
        sleep(2000);

        observingThings();
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    private static void dbEngines() {
        System.out.println("=== FACTORY PATTERN DEMO ===");

        DataAnalyticsEngine sqlEngine =
                new DataAnalyticsEngine(DatabaseFactory.createDatabase(DatabaseType.SQL_SERVER));
        sqlEngine.processData("Query to process data for SQL Server");

        System.out.println();

        DataAnalyticsEngine oracleEngine =
                new DataAnalyticsEngine(DatabaseFactory.createDatabase(DatabaseType.ORACLE));
        oracleEngine.processData("Query to process data for Oracle");
    }


    private static void employeesAdapterDemo() {
        System.out.println("=== ADAPTER PATTERN DEMO ===");

        String[][] employeesArray = new String[][]{
                {"101", "John", "SE", "10000"},
                {"102", "Smith", "SE", "20000"},
                {"103", "Dev", "SSE", "30000"},
                {"104", "Pam", "SE", "40000"},
                {"105", "Sara", "SSE", "50000"}
        };

        System.out.println("HR system passes employee string array to Adapter\n");
        ITarget target = new EmployeeAdapter();
        target.processCompanySalary(employeesArray);
    }


    private static void observingThings() {
        System.out.println("=== OBSERVER PATTERN DEMO ===");

        Subject redMi = new Subject("Red MI Mobile", 10000, "Out Of Stock");

        ConcreteObserver user1 = new ConcreteObserver("Anurag");
        user1.addSubscriber(redMi);

        ConcreteObserver user2 = new ConcreteObserver("Pranaya");
        user2.addSubscriber(redMi);

        ConcreteObserver user3 = new ConcreteObserver("Priyanka");
        user3.addSubscriber(redMi);

        sleep(1000);
        System.out.println();
        System.out.println("Red MI Mobile current state : " + redMi.getAvailability());
        System.out.println();

        sleep(1000);
        System.out.println("User Priyanka unsubscribes from notifications.");
        user3.removeSubscriber(redMi);

        sleep(1000);
        redMi.setAvailability("Available");
    }
}
