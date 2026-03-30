
public class CustomVectorTest {

    public static void main(String[] args) {
        System.out.println("=== Тестування CustomVector ===\n");


        CustomVector vector = new CustomVector();

        // 1. Тестування додавання в кінець
        System.out.println("1. Додавання елементів в кінець:");
        vector.add("Елемент 1");
        vector.add("Елемент 2");
        vector.add("Елемент 3");
        System.out.println("Вектор: " + vector);
        System.out.println("Розмір: " + vector.size());
        System.out.println("Ємність: " + vector.capacity() + "\n");

        // 2. Тестування додавання в середину
        System.out.println("2. Додавання елементу в середину (індекс 1):");
        vector.add(1, "Вставлений елемент");
        System.out.println("Вектор: " + vector);
        System.out.println("Розмір: " + vector.size() + "\n");

        // 3. Тестування додавання на початок
        System.out.println("3. Додавання елементу на початок:");
        vector.addFirst("Перший елемент");
        System.out.println("Вектор: " + vector);
        System.out.println("Розмір: " + vector.size() + "\n");

        // 4. Тестування отримання елементу за індексом
        System.out.println("4. Отримання елементів за індексами:");
        System.out.println("Елемент за індексом 0: " + vector.get(0));
        System.out.println("Елемент за індексом 2: " + vector.get(2));
        System.out.println("Елемент за індексом 4: " + vector.get(4) + "\n");

        // 5. Тестування метрик
        System.out.println("5. Метрики структури даних:");
        System.out.println("Поточний розмір: " + vector.size());
        System.out.println("Поточна ємність: " + vector.capacity());


        System.out.println("\nДодаємо 10 елементів для демонстрації збільшення ємності:");
        for (int i = 1; i <= 10; i++) {
            vector.add("Додатковий " + i);
            System.out.println("Додано елемент " + i + ", розмір: " + vector.size() +
                    ", ємність: " + vector.capacity());
        }
        System.out.println();

        // 6. Тестування видалення за індексом
        System.out.println("6. Видалення елементів за індексом:");
        System.out.println("Поточний вектор: " + vector);
        Object removed = vector.remove(3);
        System.out.println("Видалено елемент за індексом 3: " + removed);
        System.out.println("Вектор після видалення: " + vector);
        System.out.println("Розмір: " + vector.size());
        System.out.println("Ємність: " + vector.capacity() + "\n");

        // 7. Тестування очищення
        System.out.println("7. Очищення структури даних:");
        System.out.println("Вектор до очищення: " + vector);
        vector.clear();
        System.out.println("Вектор після очищення: " + vector);
        System.out.println("Розмір: " + vector.size());
        System.out.println("Чи порожній? " + vector.isEmpty() + "\n");


        System.out.println("=== Додаткові тести ===");


        CustomVector mixedVector = new CustomVector();
        mixedVector.add(42);
        mixedVector.add(3.14);
        mixedVector.add("Рядок");
        mixedVector.add(true);
        mixedVector.add(null);

        System.out.println("Вектор з різними типами даних: " + mixedVector);


        System.out.println("Індекс елементу 'Рядок': " + mixedVector.indexOf("Рядок"));
        System.out.println("Індекс елементу null: " + mixedVector.indexOf(null));


        mixedVector.set(2, "Замінений рядок");
        System.out.println("Після заміни елементу за індексом 2: " + mixedVector);


        Object[] array = mixedVector.toArray();
        System.out.print("Масив з вектора: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        
        System.out.println("\nТест обробки винятків:");
        try {
            vector.get(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Виняток при отриманні елементу: " + e.getMessage());
        }

        try {
            vector.add(5, "Тест");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Виняток при додаванні за індексом: " + e.getMessage());
        }

        try {
            new CustomVector(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Виняток при створенні з від'ємною ємністю: " + e.getMessage());
        }
    }
}