package ru.yandex.practicum.gym;

import java.util.*;


public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();
    public HashSet<Coach> coaches = new HashSet<>(); // при создании нового тренера его нужно будет добавлять в множество

    Comparator<TimeOfDay> comparator = new Comparator<TimeOfDay>() {
        @Override
        public int compare(TimeOfDay o1, TimeOfDay o2) {
            if (o1.getHours() == o2.getHours()) {
                return Integer.compare(o1.getMinutes(), o2.getMinutes());
            }
            return Integer.compare(o1.getHours(), o2.getHours());
        }
    };

    Comparator<Coach> comparatorForCoaches = new Comparator<Coach>() {
        @Override
        public int compare(Coach c1, Coach c2) {
            int count1 = getCoachCount(c1);
            int count2 = getCoachCount(c2);
            return Integer.compare(count2, count1);
        }
    };


    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, List<TrainingSession>> value = timetable.get(day);
        if (value == null) {
            value = new TreeMap<>(comparator);
            timetable.put(day, value);
        }

        List<TrainingSession> sessions = value.get(time);
        if (sessions == null) {
            sessions = new ArrayList<>();
            value.put(time, sessions);
        }

        sessions.add(trainingSession); //сохраняем занятие в расписании
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.getOrDefault(dayOfWeek, new TreeMap<>());
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessions = timetable.get(dayOfWeek);
        if (sessions != null) {
            return sessions.get(timeOfDay);
        }
        return List.of();
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
    }

    public TreeMap<Coach, Integer> getCountByCoaches() {
        TreeMap<Coach, Integer> coachesCount = new TreeMap<>(comparatorForCoaches);
        for (Coach coach : coaches) {
            int count = 0;
            for (Map.Entry<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> sessionsByDay : timetable.entrySet()) {
                TreeMap<TimeOfDay, List<TrainingSession>> session = sessionsByDay.getValue();
                for (Map.Entry<TimeOfDay, List<TrainingSession>> sessionEntry : session.entrySet()) {
                    List<TrainingSession> trainingSessions = sessionEntry.getValue();
                    for (TrainingSession trainingSession : trainingSessions) {
                        if (coach.equals(trainingSession.getCoach())) {
                            count++;
                        }
                    }
                }
            }
            coachesCount.put(coach, count);
        }
        return coachesCount;
    }

    public int getCoachCount(Coach coach) {
        int count = 0;
        for (Map.Entry<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> sessionsByDay : timetable.entrySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> session = sessionsByDay.getValue();
            for (Map.Entry<TimeOfDay, List<TrainingSession>> sessionEntry : session.entrySet()) {
                List<TrainingSession> trainingSessions = sessionEntry.getValue();
                for (TrainingSession trainingSession : trainingSessions) {
                    if (coach.equals(trainingSession.getCoach())) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "Timetable{" +
                "timetable=" + timetable +
                '}';
    }
}
