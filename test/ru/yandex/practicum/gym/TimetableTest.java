package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import static org.junit.jupiter.api.Assertions.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        TreeMap<TimeOfDay, List<TrainingSession>> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        TreeMap<TimeOfDay, List<TrainingSession>> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertEquals(1, mondaySessions.size()); //Проверить, что за понедельник вернулось одно занятие
        assertTrue(tuesdaySessions.isEmpty());
        //Проверить, что за вторник не вернулось занятий
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        TreeMap<TimeOfDay, List<TrainingSession>> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        TreeMap<TimeOfDay, List<TrainingSession>> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        TreeMap<TimeOfDay, List<TrainingSession>> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);


        assertEquals(1, mondaySessions.size());// Проверить, что за понедельник вернулось одно занятие
        assertEquals(2, thursdaySessions.size());// Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TimeOfDay time = thursdaySessions.firstKey();
        assertEquals(13, time.getHours());
        assertTrue(tuesdaySessions.isEmpty());// Проверить, что за вторник не вернулось занятий
        System.out.println(timetable);
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size()); //Проверить, что за понедельник в 13:00 вернулось одно занятие
        assertEquals(0, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).size());//Проверить, что за понедельник в 14:00 не вернулось занятий

    }

    @Test
    void testGetCountByCoachesForSingle() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.coaches.add(coach);
        timetable.addNewTrainingSession(singleTrainingSession);
        HashMap<Coach, Integer> result = timetable.getCountByCoaches();
        assertEquals(1, result.get(coach));
        System.out.println(result);

    }
    @Test
    void testGetCountByCoachesForMultiple() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group1 = new Group("Бокс для детей", Age.CHILD, 60);
        TrainingSession singleTrainingSession1 = new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coach1 = new Coach("Николаев", "Сергей", "Сергеевич");
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.coaches.add(coach);
        timetable.coaches.add(coach1);

        timetable.addNewTrainingSession(singleTrainingSession1); // Для наглядности сначала добавлена тренировка в 14, потом в 13 по понедельникам,
        timetable.addNewTrainingSession(singleTrainingSession);  // но компаратор отсортировал по времени
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        HashMap<Coach, Integer> result = timetable.getCountByCoaches();
        assertEquals(2, result.get(coach));
        assertEquals(1, result.get(coach1));
        // System.out.println(result);
        System.out.println(timetable);
    }

    @Test
    void testGetCountByCoachesForThreeCoaches() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group1 = new Group("Бокс для детей", Age.CHILD, 60);
        TrainingSession singleTrainingSession1 = new TrainingSession(group1, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(14, 0));

        Group group11 = new Group("Бокс для детей", Age.CHILD, 50);
        TrainingSession singleTrainingSessionForChilds = new TrainingSession(group11, coach,
                DayOfWeek.SUNDAY, new TimeOfDay(16, 0));

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coach1 = new Coach("Николаев", "Сергей", "Сергеевич");
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        Group groupAdult1 = new Group("Акробатика для взрослых", Age.ADULT, 120);
        TrainingSession fridayAdultTrainingSession = new TrainingSession(groupAdult1, coach1,
                DayOfWeek.FRIDAY, new TimeOfDay(19, 0));

        Group group2 = new Group("Бокс для взрослых", Age.ADULT, 75);
        Coach coach2 = new Coach("Васильян", "Алексей", "Сергеевич");
        TrainingSession adultSession = new TrainingSession(group2, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(18, 0));

        timetable.coaches.add(coach);
        timetable.coaches.add(coach1);
        timetable.coaches.add(coach2);

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(singleTrainingSession1);
        timetable.addNewTrainingSession(singleTrainingSessionForChilds);
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);
        timetable.addNewTrainingSession(fridayAdultTrainingSession);
        timetable.addNewTrainingSession(adultSession);

        HashMap<Coach, Integer> result = timetable.getCountByCoaches();
        assertEquals(3, result.get(coach));
        assertEquals(2, result.get(coach1));
        assertEquals(1, result.get(coach2));


        System.out.println(timetable.getListOfCoachesCountSorted());
    }

    @Test
    void testSameDayAndTimeSessions() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group1 = new Group("Бокс для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Николаев", "Сергей", "Сергеевич");
        TrainingSession singleTrainingSession1 = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(singleTrainingSession1);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        assertEquals(2, mondaySessions.size());
        assertTrue(mondaySessions.contains(singleTrainingSession));
        assertTrue(mondaySessions.contains(singleTrainingSession1));
        TreeMap<TimeOfDay, List<TrainingSession>> monday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, monday.size());
        assertEquals(2, monday.get(new TimeOfDay(13, 0)).size());
    }

    @Test
    void testForCoachesWithEqualSessions() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group1 = new Group("Бокс для детей", Age.CHILD, 60);
        TrainingSession singleTrainingSession1 = new TrainingSession(group1, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(14, 0));

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coach1 = new Coach("Николаев", "Сергей", "Сергеевич");
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        Group groupAdult1 = new Group("Акробатика для взрослых", Age.ADULT, 120);
        TrainingSession fridayAdultTrainingSession = new TrainingSession(groupAdult1, coach1,
                DayOfWeek.FRIDAY, new TimeOfDay(19, 0));

        timetable.coaches.add(coach);
        timetable.coaches.add(coach1);

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(singleTrainingSession1);
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);
        timetable.addNewTrainingSession(fridayAdultTrainingSession);
        HashMap<Coach, Integer> result = timetable.getCountByCoaches();

        assertEquals(2, result.get(coach));
        assertEquals(2, result.get(coach1));
        System.out.println(result);
    }

}
