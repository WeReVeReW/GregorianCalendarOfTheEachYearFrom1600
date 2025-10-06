package test_task_in_Leag_of_Information_Tecnologies;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws RuntimeException, IOException {
        //Ответ на вопрос в задании: Независимо от выбранного года, всего существует 14 уникальных календарей,
        //т.к. есть всего 7 дней, с которых может начинаться календарь + каждый год может быть високосным или нет.
        //итого 2*7 = 14

        int year;

        System.out.print("Введите любой год, начиная с 1600, чтобы получить его полный календарь: ");

        //Создание реддера для получения данных из консоли
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        //Чтение данных из консоли и парсинг строкогового значения в int
        year = Integer.parseInt(reader.readLine());

        //Создание объекта выбранного календаря
        GregorianCalendarOfTheYear calendar = new GregorianCalendarOfTheYear(year);

        //Вывод результата в консоль
        System.out.println("\nВаш календарь на " + year + " год: \n");
        System.out.println(calendar.toString());
    }
}
