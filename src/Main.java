import java.util.Random;
import java.util.Scanner;

class Triangle
{
    private double x1, y1, x2, y2, x3, y3;
    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3)
    {
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.x3 = x3; this.y3 = y3;
    }

    private double getSideA() { return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)); }
    private double getSideB() { return Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2)); }
    private double getSideC() { return Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2)); }

    public boolean isValid()
    {
        double a = getSideA();
        double b = getSideB();
        double c = getSideC();
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public double getPerimeter()
    {
        return getSideA() + getSideB() + getSideC();
    }

    public double getArea()
    {
        double p = getPerimeter() / 2.0; // напівпериметр
        return Math.sqrt(p * (p - getSideA()) * (p - getSideB()) * (p - getSideC()));
    }

    @Override
    public String toString()
    {
        return String.format("A(%.1f; %.1f), B(%.1f; %.1f), C(%.1f; %.1f) | Площа: %.2f",
                x1, y1, x2, y2, x3, y3, getArea());
    }
}

class HashTable
{
    private Triangle[] table;
    private int size;

    public HashTable(int size)
    {
        this.size = size;
        this.table = new Triangle[size];
    }

    private int hashFunction(double key)
    {
        int intKey = (int) Math.round(key);
        return Math.abs(intKey % size);
    }

    public boolean insert(Triangle triangle)
    {
        double key = triangle.getPerimeter();
        int index = hashFunction(key);

        if (table[index] != null)
        {
            return false;
        }

        table[index] = triangle;
        return true;
    }

    public void printTable()
    {
        System.out.println("\n------------------------------------------------------------------------------------------");
        System.out.printf("%-8s | %-8s | %s\n", "Позиція", "Ключ (P)", "Елемент (Трикутник)");
        System.out.println("------------------------------------------------------------------------------------------");
        for (int i = 0; i < size; i++)
        {
            if (table[i] == null)
            {
                System.out.printf("%-8d | %-8s | %s\n", i, "---", "Порожньо");
            } else {
                System.out.printf("%-8d | %-8.2f | %s\n", i, table[i].getPerimeter(), table[i].toString());
            }
        }
        System.out.println("------------------------------------------------------------------------------------------");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір хеш-таблиці: ");
        int size = scanner.nextInt();

        HashTable hashTable = new HashTable(size);

        System.out.println("\nГенерація та вставлення елементів...");

        int attempts = size * 2;

        for (int i = 0; i < attempts; i++)
        {
            Triangle triangle;

            do
            {
                double x1 = random.nextInt(20);
                double y1 = random.nextInt(20);
                double x2 = random.nextInt(20);
                double y2 = random.nextInt(20);
                double x3 = random.nextInt(20);
                double y3 = random.nextInt(20);
                triangle = new Triangle(x1, y1, x2, y2, x3, y3);
            }
            while (!triangle.isValid());

            boolean isInserted = hashTable.insert(triangle);

            if (isInserted)
            {
                System.out.printf("Успіх: Трикутник з ключем (периметром) %.2f додано.\n", triangle.getPerimeter());
            } else
            {
                System.out.printf("Колізія: Позиція для трикутника з ключем %.2f вже зайнята. (Відхилено)\n", triangle.getPerimeter());
            }
        }

        hashTable.printTable();

        scanner.close();
    }
}