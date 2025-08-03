package com.utm.app.moga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

class GeneticAlgorithm {
    private List<MogaLecturer> lecturers;
    private List<MogaStudent> students;
    private List<MogaClassroom> classrooms;
    private List<MogaCourse> courses;
    private List<String> timeSlots;
    private int populationSize;
    private int generations;
    private double mutationRate;
    private Random random = new Random();
    
    GeneticAlgorithm(List<MogaLecturer> lecturers, List<MogaStudent> students, List<MogaClassroom> classrooms, List<MogaCourse> courses, List<String> timeSlots, int populationSize, int generations, double mutationRate) {
        this.lecturers = lecturers;
        this.students = students;
        this.classrooms = classrooms;
        this.courses = courses;
        this.timeSlots = timeSlots;
        this.populationSize = populationSize;
        this.generations = generations;
        this.mutationRate = mutationRate;
    }


    public List<ClassSchedule> run() {
        List<List<ClassSchedule>> population = initializePopulation();
        for (int generation = 0; generation < generations; generation++) {
            population = evolvePopulation(population);
        }
        return getBestSchedule(population);
    }

    private List<List<ClassSchedule>> initializePopulation() {
        List<List<ClassSchedule>> population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            population.add(generateRandomSchedule());
        }
        return population;
    }

    private List<ClassSchedule> generateRandomSchedule() {
        List<ClassSchedule> schedule = new ArrayList<>();
        for (MogaCourse course : courses) {
        	MogaClassroom classroom = classrooms.stream()
                                            .filter(c -> c.getCapacity() >= course.getRequiredCapacity())
                                            .findAny()
                                            .orElse(null);

        	MogaLecturer lecturer = lecturers.stream()
                                         .filter(l -> l.getSpecializations().contains(course.getName()))
                                         .findAny()
                                         .orElse(null);

            List<MogaStudent> classStudents = new ArrayList<>();
            for (MogaStudent student : students) {
                if (student.getAvailableTimes().contains(timeSlots.get(0)) && random.nextBoolean()) {
                    classStudents.add(student);
                }
            }
            schedule.add(new ClassSchedule(lecturer, course,  classroom, classStudents, timeSlots.get(0)));
        }
        return schedule;
    }

    private List<List<ClassSchedule>> evolvePopulation(List<List<ClassSchedule>> population) {
        List<List<ClassSchedule>> newPopulation = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            List<ClassSchedule> parent1 = selectParent(population);
            List<ClassSchedule> parent2 = selectParent(population);
            List<ClassSchedule> child = crossover(parent1, parent2);
            if (random.nextDouble() < mutationRate) {
                mutate(child);
            }
            newPopulation.add(child);
        }
        return newPopulation;
    }

    private List<ClassSchedule> selectParent(List<List<ClassSchedule>> population) {
        return population.get(random.nextInt(population.size()));
    }

    private List<ClassSchedule> crossover(List<ClassSchedule> parent1, List<ClassSchedule> parent2) {
        List<ClassSchedule> child = new ArrayList<>();
        for (int i = 0; i < parent1.size(); i++) {
            child.add(random.nextBoolean() ? parent1.get(i) : parent2.get(i));
        }
        return child;
    }

    private void mutate(List<ClassSchedule> schedule) {
        int index = random.nextInt(schedule.size());
        MogaLecturer lecturer = lecturers.get(random.nextInt(lecturers.size()));
        schedule.get(index).setLecturer(lecturer);
    }

    private List<ClassSchedule> getBestSchedule(List<List<ClassSchedule>> population) {
        return Collections.max(population, Comparator.comparingDouble(this::evaluateSchedule));
    }

    private double evaluateSchedule(List<ClassSchedule> schedule) {
        double fitness = 0.0;

        // Measure the number of conflicts (to be minimized)
        fitness += evaluateConflicts(schedule);

        // Measure room utilization efficiency (to be maximized)
        fitness += evaluateRoomUtilization(schedule);

        // Measure how well teachers' preferences are met (to be maximized)
        fitness += evaluateTeacherPreferences(schedule);

        // Measure student schedule gaps (to be minimized)
        fitness += evaluateStudentGaps(schedule);

        return fitness;
    }

    private double evaluateConflicts(List<ClassSchedule> schedule) {
        double penalty = 0.0;
        Map<String, List<String>> studentSchedule = new HashMap<>();
        Map<Long, List<String>> lecturerSchedule = new HashMap<>();

        for (MogaStudent student : students) {
            studentSchedule.put(student.getName(), new ArrayList<>());
        }
        for (MogaLecturer lecturer : lecturers) {
            lecturerSchedule.put(lecturer.getId(), new ArrayList<>());
        }

        for (ClassSchedule cs : schedule) {
            for (MogaStudent s : cs.getStudents()) {
                List<String> times = studentSchedule.get(s.getName());
                if (times.contains(cs.getTimeSlot())) {
                    penalty -= 50.0; // Penalize for overlapping classes
                } else {
                    times.add(cs.getTimeSlot());
                }
            }
            List<String> lecturerTimes = lecturerSchedule.get(cs.getLecturer().getId());
            if (lecturerTimes.contains(cs.getTimeSlot())) {
                penalty -= 50.0; // Penalize for overlapping classes
            } else {
                lecturerTimes.add(cs.getTimeSlot());
            }
        }
        return penalty;
    }

    private double evaluateRoomUtilization(List<ClassSchedule> schedule) {
        double utilization = 0.0;
        for (ClassSchedule cs : schedule) {
            utilization += ((double) cs.getStudents().size() / cs.getClassroom().getCapacity()) * 100.0; // Maximize room utilization
        }
        return utilization;
    }

    private double evaluateTeacherPreferences(List<ClassSchedule> schedule) {
        double preferenceScore = 0.0;
        for (ClassSchedule cs : schedule) {
            if (cs.getLecturer().getSpecializations().contains(cs.getCourse().getName())) {
                preferenceScore += 10.0; // Reward for meeting teacher specialization
            }
            // Additional preferences can be added here
        }
        return preferenceScore;
    }

    private double evaluateStudentGaps(List<ClassSchedule> schedule) {
        double gapPenalty = 0.0;
        Map<String, List<Integer>> studentTimes = new HashMap<>();

        for (MogaStudent student : students) {
            studentTimes.put(student.getName(), new ArrayList<>());
        }

        for (ClassSchedule cs : schedule) {
            for (MogaStudent s : cs.getStudents()) {
                int timeIndex = timeSlots.indexOf(cs.getTimeSlot());
                studentTimes.get(s.getName()).add(timeIndex);
            }
        }

        for (Map.Entry<String, List<Integer>> entry : studentTimes.entrySet()) {
            List<Integer> times = entry.getValue();
            Collections.sort(times);
            for (int i = 1; i < times.size(); i++) {
                gapPenalty -= (times.get(i) - times.get(i - 1) - 1) * 10.0; // Penalize for gaps between classes
            }
        }

        return gapPenalty;
    }
}
