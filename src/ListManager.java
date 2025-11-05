import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListManager
{
    private List<Integer> numbers;
    private Scanner scanner;

    public ListManager()
    {
        numbers = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void start()
    {

        System.out.println("Введите набор чисел через пробел:");
        String input = scanner.nextLine();

        if (!input.trim().isEmpty())
        {
            String[] numberStrings = input.split("\\s+");
            for (String numStr : numberStrings)
            {
                try
                {
                    numbers.add(Integer.parseInt(numStr));
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Ошибка: '" + numStr + "' не является числом и будет пропущено.");
                }
            }
        }

        // Основной цикл меню
        while (true)
        {
            showMenu();
            try
            {
                int choice = Integer.parseInt(scanner.nextLine());
                handleChoice(choice);
            }
            catch (NumberFormatException e)
            {
                System.out.println("Ошибка: введите число от 1 до 6!");
            }
            catch (Exception e)
            {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void showMenu()
    {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Добавить элемент в список");
        System.out.println("2. Удалить элемент из списка");
        System.out.println("3. Показать содержимое списка");
        System.out.println("4. Проверить есть ли значение в списке");
        System.out.println("5. Заменить значение в списке");
        System.out.println("6. Выйти из программы");
        System.out.print("Выберите пункт меню: ");
    }

    private void handleChoice(int choice)
    {
        switch (choice)
        {
            case 1:
            {
                addElement();
                break;
            }
            case 2:
            {
                removeElement();
                break;
            }
            case 3:
            {
                showList();
                break;
            }
            case 4:
            {
                checkValue();
                break;
            }
            case 5:
            {
                replaceValue();
                break;
            }
            case 6:
            {
                System.out.println("Программа завершена.");
                System.exit(0);
                break;
            }
            default:
            {
                System.out.println("Ошибка: выберите пункт от 1 до 6!");
            }
        }
    }

    private void addElement()
    {
        System.out.print("Введите число для добавления: ");
        try
        {
            int number = Integer.parseInt(scanner.nextLine());
            numbers.add(number);
            System.out.println("Число " + number + " успешно добавлено в список.");
        }
        catch (NumberFormatException e)
        {
            System.out.println("Ошибка: введите корректное число!");
        }
    }

    private void removeElement()
    {
        if (numbers.isEmpty())
            throw new IllegalStateException("Список пуст! Нечего удалять.");


        System.out.print("Введите число для удаления: ");
        try
        {
            int number = Integer.parseInt(scanner.nextLine());

            if (!numbers.contains(number))
                throw new IllegalArgumentException("Элемент " + number + " не найден в списке!");


            boolean removed = numbers.remove(Integer.valueOf(number));
            if (removed)
                System.out.println("Число " + number + " успешно удалено из списка.");

        }
        catch (NumberFormatException e)
        {
            System.out.println("Ошибка: введите корректное число!");
        }
    }

    private void showList()
    {
        if (numbers.isEmpty())
            throw new IllegalStateException("Список пуст!");

        System.out.println("Содержимое списка: " + numbers);
        System.out.println("Размер списка: " + numbers.size());
    }

    private void checkValue()
    {
        System.out.print("Введите число для проверки: ");
        try
        {
            int number = Integer.parseInt(scanner.nextLine());
            boolean exists = numbers.contains(number);

            if (exists)
                System.out.println("Число " + number + " присутствует в списке.");
            else
                System.out.println("Число " + number + " отсутствует в списке.");

        }
        catch (NumberFormatException e)
        {
            System.out.println("Ошибка: введите корректное число!");
        }
    }

    private void replaceValue()
    {
        if (numbers.isEmpty())
            throw new IllegalStateException("Список пуст! Нечего заменять.");


        System.out.print("Введите число, которое нужно заменить: ");
        try
        {
            int oldValue = Integer.parseInt(scanner.nextLine());

            if (!numbers.contains(oldValue))
                throw new IllegalArgumentException("Элемент " + oldValue + " не найден в списке!");


            System.out.print("Введите новое число: ");
            int newValue = Integer.parseInt(scanner.nextLine());

            int index = numbers.indexOf(oldValue);
            numbers.set(index, newValue);

            System.out.println("Число " + oldValue + " успешно заменено на " + newValue + ".");
        }
        catch (NumberFormatException e)
        {
            System.out.println("Ошибка: введите корректное число!");
        }
    }
}