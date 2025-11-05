package org.example;
import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        System.out.println( "Hello " + name );

        Tester t1 = new Tester("Артем", "Парис");
        Tester t2 = new Tester("Алексей", "Примшиц", 3);
        Tester t3 = new Tester("Алексей", "Карпач", 6, "B2", 3700);

        t1.work();
        t2.work("CarMaster");
        t3.work(6, true);

        double avg = Tester.maxSalary(t1, t2, t3);
        System.out.println("Максимальная зарплата = " + avg);
    }
}
