package ru.yandex.javacourse;

import ru.yandex.javacourse.entity.*;
import ru.yandex.javacourse.service.Timetable;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаем расписание
        Timetable timetable = new Timetable();

        // Создаем тренеров
        Coach coach1 = new Coach("Иванов", "Петр", "Сергеевич");
        Coach coach2 = new Coach("Петрова", "Мария", "Ивановна");
        Coach coach3 = new Coach("Сидоров", "Алексей", "Владимирович");

        // Создаем группы
        Group childGroup1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group childGroup2 = new Group("Гимнастика для детей", Age.CHILD, 45);
        Group adultGroup1 = new Group("Йога для взрослых", Age.ADULT, 90);
        Group adultGroup2 = new Group("Стретчинг", Age.ADULT, 60);

        System.out.println("=== ДОБАВЛЕНИЕ ТРЕНИРОВОК В РАСПИСАНИЕ ===\n");

        // Добавляем тренировки в понедельник
        timetable.addNewTrainingSession(new TrainingSession(childGroup1, coach1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup1, coach2, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup2, coach3, DayOfWeek.MONDAY, new TimeOfDay(16, 0)));

        // Добавляем тренировки во вторник
        timetable.addNewTrainingSession(new TrainingSession(adultGroup2, coach1, DayOfWeek.TUESDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(17, 0)));

        // Добавляем тренировки в среду (несколько в одно время)
        timetable.addNewTrainingSession(new TrainingSession(childGroup1, coach1, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup2, coach3, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup1, coach2, DayOfWeek.WEDNESDAY, new TimeOfDay(19, 0)));

        // Добавляем тренировки в другие дни
        timetable.addNewTrainingSession(new TrainingSession(childGroup2, coach1, DayOfWeek.THURSDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup1, coach3, DayOfWeek.FRIDAY, new TimeOfDay(20, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));

        System.out.println("=== РАСПИСАНИЕ НА ПОНЕДЕЛЬНИК ===\n");

        // Получаем все тренировки на понедельник
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        for (TrainingSession session : mondaySessions) {
            System.out.printf("Время: %s | Группа: %s | Тренер: %s %s %s\n",
                    session.getTimeOfDay(),
                    session.getGroup().getTitle(),
                    session.getCoach().getSurname(),
                    session.getCoach().getName(),
                    session.getCoach().getMiddleName());
        }

        System.out.println("\n=== ТРЕНИРОВКИ В СРЕДУ В 10:00 ===\n");

        // Получаем тренировки в среду в 10:00
        List<TrainingSession> wednesday10am = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0));
        for (TrainingSession session : wednesday10am) {
            System.out.printf("Группа: %s | Тренер: %s %s %s | Возраст: %s\n",
                    session.getGroup().getTitle(),
                    session.getCoach().getSurname(),
                    session.getCoach().getName(),
                    session.getCoach().getMiddleName(),
                    session.getGroup().getAge() == Age.CHILD ? "Дети" : "Взрослые");
        }

        System.out.println("\n=== СТАТИСТИКА ПО ТРЕНЕРАМ ===\n");

        // Получаем статистику по тренерам
        List<Timetable.CounterOfTrainings> coachStats = timetable.getCountByCoaches();
        System.out.println("Тренеры (по убыванию количества тренировок):");
        for (Timetable.CounterOfTrainings stat : coachStats) {
            Coach coach = stat.getCoach();
            System.out.printf("- %s %s %s: %d тренировок в неделю\n",
                    coach.getSurname(),
                    coach.getName(),
                    coach.getMiddleName(),
                    stat.getCount());
        }

        System.out.println("\n=== ПРОВЕРКА ПУСТЫХ ДНЕЙ ===\n");

        // Проверяем воскресенье (должно быть пусто)
        List<TrainingSession> sundaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.SUNDAY);
        System.out.println("Тренировок в воскресенье: " + sundaySessions.size());

        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ТРЕНИРОВКИ ===\n");

        // Добавляем новую тренировку
        TrainingSession newSession = new TrainingSession(
                new Group("Пилатес", Age.ADULT, 75),
                coach3,
                DayOfWeek.MONDAY,
                new TimeOfDay(14, 30)
        );
        timetable.addNewTrainingSession(newSession);

        System.out.println("Добавлена новая тренировка:");
        System.out.printf("Понедельник 14:30 - %s, тренер %s %s\n",
                newSession.getGroup().getTitle(),
                newSession.getCoach().getSurname(),
                newSession.getCoach().getName());

        System.out.println("\n=== ОБНОВЛЕННОЕ РАСПИСАНИЕ НА ПОНЕДЕЛЬНИК ===\n");

        // Снова выводим понедельник (должен быть отсортирован по времени)
        mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        for (TrainingSession session : mondaySessions) {
            System.out.printf("Время: %s | Группа: %s | Тренер: %s %s %s\n",
                    session.getTimeOfDay(),
                    session.getGroup().getTitle(),
                    session.getCoach().getSurname(),
                    session.getCoach().getName(),
                    session.getCoach().getMiddleName());
        }

        System.out.println("\n=== ПРОВЕРКА ПОИСКА ПО НЕСУЩЕСТВУЮЩЕМУ ВРЕМЕНИ ===\n");

        // Пытаемся найти тренировки в несуществующее время
        List<TrainingSession> noSessions = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(23, 0));
        System.out.println("Тренировок в понедельник в 23:00: " + noSessions.size());
    }
}
