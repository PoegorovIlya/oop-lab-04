import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Среднее: "
                + StreamTasks.average(List.of(1, 3, 6)));
        System.out.println("Строки: "
                + StreamTasks.uppercaseWithPrefix(List.of("java", "джава")));
        System.out.println("Квадраты: "
                + StreamTasks.squaresOfUnique(List.of(1, 2, 2, -4)));
        System.out.println("Последний элемент: "
                + StreamTasks.last(List.of("первый", "последний")));
        System.out.println("Сумма чётных: "
                + StreamTasks.sumEven(new int[] {1, 2, 4, 5}));
        System.out.println("Map: "
                + StreamTasks.toMap(List.of("cow", "dog", "cat")));
    }
}
