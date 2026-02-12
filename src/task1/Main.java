package task1;

public class Main {
    public static void main(String[] args) {

        System.out.println("Проверка правильного ввода");
        System.out.println(DataType.INT.parse("12345"));
        System.out.println(DataType.DOUBLE.parse("3.1452"));
        System.out.println(DataType.BOOLEAN.parse("false"));
        System.out.println(DataType.STRING.parse("HelloWorld"));

        System.out.println("\n Проверка неправильного ввода ");
        System.out.println(DataType.INT.parse("abcdef"));
        System.out.println(DataType.DOUBLE.parse("xyz"));
        System.out.println(DataType.BOOLEAN.parse("no"));
    }
}
