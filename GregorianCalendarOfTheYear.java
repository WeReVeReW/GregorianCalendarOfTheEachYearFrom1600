package test_task_in_Leag_of_Information_Tecnologies;

import java.time.*;
import java.util.*;

public class GregorianCalendarOfTheYear {
    //Год календаря
    private final int yearOfCalendar;
    //Объект календаря, в котором ключем мапы является один из 12 месяцев, а значением является список дней в этом месяце.
    //День месяца = (индекс списка + 1), а значение индекса = соответсвующему дню недели.
    private LinkedHashMap<String, ArrayList<DayOfWeek>> calendarOfYear;

    //Константы - количество дней в каждом месяце в високосном году, и в обычном
    private static final int[] NUMBER_OF_DAYS_IN_EACH_MONTH_IN_LEAP_YEAR = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final int[] NUMBER_OF_DAYS_IN_EACH_MONTH_IN_NONE_LEAP_YEAR = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    //Конструктор класса, которые в качестве аргумента получает год,
    //календарь которого нужно создать, и инициализирует им поле yearOfCalendar
    public GregorianCalendarOfTheYear(int yearOfCalendar){
        this.yearOfCalendar = yearOfCalendar;

        //Инициализация объекта-календаря
        calendarOfYear = new LinkedHashMap<>();

        //Вызов метода калькуляции года
        calculateCalendar();
    }

    //Метод калькуляции года, который  высчитывает первый день нужного года,
    //Проверяет переданный год на високосность и, в зависимости от результата,
    //вызывает функцию заполения объекта calendarOfYear с констой класса, и первым днем
    //выбранного года в качестве передаваемых параметров
    private void calculateCalendar(){
        //Получение первого дня нужного года
        LocalDate firstDay = LocalDate.of(yearOfCalendar, 1, 1);
        //Получение дня недели первого
        DayOfWeek firstDayOfWeekInYear = firstDay.getDayOfWeek();

        //Проверка выбранного года на високосность
        boolean isLeapYear = firstDay.isLeapYear();

        if(isLeapYear){
            fillCalendar(firstDayOfWeekInYear, NUMBER_OF_DAYS_IN_EACH_MONTH_IN_LEAP_YEAR);
        } else {
            fillCalendar(firstDayOfWeekInYear, NUMBER_OF_DAYS_IN_EACH_MONTH_IN_NONE_LEAP_YEAR);
        }
    }

    //Переопределение toString для форматированного человека-читаемого вывода календаря в консоль
    @Override
    public String toString() {

        //Создание стрингбилдера для поэтапного создания строки с информацией об одном месяце
        StringBuilder str = new StringBuilder();

        //Цикл, в котором для каждого месяца в мапе создается форматированный вывод
        for (Map.Entry<String, ArrayList<DayOfWeek>> entry : calendarOfYear.entrySet()) {
            //Получение локальных переменных с текущим месяцем в цикле, и списком его дней
            String month = entry.getKey();
            ArrayList<DayOfWeek> days = entry.getValue();

            //Создание "шапки" для календаря
            str.append(String.format("      %s      \n", month));
            str.append("Пн Вт Ср Чт Пт Сб Вс\n");

            //Получение количества дней недели, которые пропущены в данном месяце, перед первым днём недели.
            int offSet = days.getFirst().getValue() - 1;

            //Добавление отступа для первой строчки, чтобы первый день месяца находился под нужной неделей;
            str.append("   ".repeat(offSet));

            //Цикл добавления к строчке всех дней месяца, что есть в списке days
            for (int i = 0; i < days.size(); i++) {
                int dayOfMonth = i + 1;
                str.append(String.format("%2d ", dayOfMonth));

                //Если текущий день воскресенье, то переходим на новую строку
                if (days.get(i) == DayOfWeek.SUNDAY) {
                    str.append("\n");
                }
            }

            //Добавление отступа после создания каждого месяца
            str.append("\n\n");
        }

        //Возврат значения, и преобразование стрингбилдера в строку
        return str.toString();
    }

    //Функция заполнения мапы, где создаётся 12 ключей месяцев, и инициализация списка дней в месяце
    private void fillCalendar (DayOfWeek firstDayOfWeekInYear, int[] NUMBER_OF_DAYS_IN_EACH_MONTH){

        for (int monthInt = 0; monthInt < 12; monthInt++) {

            //Создание локального списка дней месяца
            ArrayList<DayOfWeek> daysInMonth = new ArrayList<>();

            //Заполнение списка днями недели
            for (int i = 0; i < NUMBER_OF_DAYS_IN_EACH_MONTH[monthInt]; i++) {
                //Добавление в список дня недели и замена текущего дня недели на следующий
                daysInMonth.add(firstDayOfWeekInYear);
                firstDayOfWeekInYear = firstDayOfWeekInYear.plus(1);
            }

            //Перевод значения месяца из числового в строковый, для последующего добавления в мапу
            Month month = Month.of(monthInt+1);

            //Добавление в мапу месяца со списком дней
            calendarOfYear.put(month.name(), daysInMonth);
        }
    }


}
