package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CruddemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO) {
        return runner -> {

//            createCourseAndStudents(appDAO);
//            findCourseAndStudents(appDAO);
//            findStudentAndCourses(appDAO);
//addMoreCoursesForStudent(appDAO);
//            deleteCourse(appDAO);
            deleteStudent(appDAO);
        };
    }

    private void deleteStudent(AppDAO appDAO) {
        int theId=1;
        System.out.println("deleting student id" + theId);
        appDAO.deleteStudentById(theId);
        System.out.println("done");
    }

    private void deleteCourse(AppDAO appDAO) {
        int theId=20;
        System.out.println("deletingcourse id" + theId);
        appDAO.deleteCourseById(theId);
        System.out.println("completed");
    }

    private void addMoreCoursesForStudent(AppDAO appDAO) {
        int theId=5;
        Student tempStudent = appDAO.findStudentAndCourseByStudentId(theId);
        Course tempCourse1 = new Course("Rubi's cube =how to found ");
        Course tempCourse2 = new Course("Atsri 2600-Game development");
        tempCourse1.addCourse(tempCourse1);
        tempCourse2.addCourse(tempCourse2);
        System.out.println("updating  student "+tempStudent );
        System.out.println("associated courses "+ tempStudent.getCourses());
        appDAO.update(tempStudent);
        System.out.println("completed");
    }

    private void findStudentAndCourses(AppDAO appDAO) {

        int theId=3;
        Student tempStudent=appDAO.findStudentAndCourseByStudentId(theId);
        System.out.println("loaded student" +tempStudent);
        System.out.println("courses :" + tempStudent.getCourses());
        System.out.println("done");
    }

    private void findCourseAndStudents(AppDAO appDAO) {

        int theId = 10;
        Course tempCourse = appDAO.findCourseAndStudentByCourseId(theId);
        System.out.println("Loaded course:" + tempCourse);
        System.out.println("Students:" + tempCourse.getStudents());
        System.out.println("completed");
    }


    private void createCourseAndStudents(AppDAO appDAO) {

        Course tempCourse = new Course("Java Basics");

        Student tempStudent1 = new Student("mani", "kondireddy", "manikondi016@gmail.com");
        Student tempStudent2 = new Student("vani", "Nagireddy", "nagireddyvani@gmail.com");

        tempCourse.addStudent(tempStudent1);
        tempCourse.addStudent(tempStudent2);

        System.out.println("saving the course " + tempCourse);
        System.out.println("associated students " + tempCourse.getStudents());



        System.out.println("completed");
    }
}


//    private void deleteCourseAndReviews(AppDAO appDAO) {
//        int theId=22;
//        System.out.println("deleting course id:"+theId );
//        appDAO.deleteCourseById(theId);
//        System.out.println("done");
//    }

//    private void retrieveCourseAndReviews(AppDAO appDAO) {
//
//        int theId=10;
//        Course tempCourse = appDAO.findCourseAndReviewsByCoursesId(theId);
//        System.out.println(tempCourse);
//        System.out.println(tempCourse.getReviews());
//        System.out.println("completed");
//
//    }
//
//    private void createcourseAndReviews(AppDAO appDAO) {
//
//        Course tempCourse = new Course();
//
//        tempCourse.addReview(new Review("great course  "));
//        tempCourse.addReview(new Review("cool course  "));
//        tempCourse.addReview(new Review("dumb  course  "));
//
//        System.out.println("saving the course");
//        System.out.println(tempCourse);
//        System.out.println(tempCourse.getReviews());
//
//        appDAO.saveCourse(tempCourse);   // <-- FIXED
//        System.out.print("completed");
//    }
//
//
//
//    private void updateInstructor(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("finding instructor id:" + theId);
//        Instructor tempInstructor = appDAO.findInstructorById(theId);
//        System.out.println("updating instructor id: " + theId);
//        tempInstructor.setLastName("kondireddy");
//        appDAO.update(tempInstructor);
//        System.out.println("done");
//    }
//
//    private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("finding instructor id:" + theId);
//        Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);
//        System.out.println("tempInstructor" + tempInstructor);
//        System.out.println("the associated courses" + tempInstructor.getCourses());
//        System.out.println("sucessful");
//    }
//
//    private void findcoursesForInstructor(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("finding instructor id: " + theId);
//
//        Instructor tempInstructor = appDAO.findInstructorById(theId);
//        System.out.println("tempInstructor: " + tempInstructor);
//
//        System.out.println("finding courses for instructor id:" + theId);
//        List<Course> courses = appDAO.findCoursesByInstructorId(theId);
//        tempInstructor.setCourses(courses);
//        System.out.println("the associated courses: " + tempInstructor.getCourses());
//        System.out.println("done");
//    }
//
//    private void findInstructorWithCourses(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("finding instructor id: " + theId);
//
//        Instructor tempInstructor = appDAO.findInstructorById(theId);
//        System.out.println("tempInstructor: " + tempInstructor);
//        System.out.println("the associated courses :" + tempInstructor.getCourses());
//        System.out.println("done");
//    }
//
//    private void createInstructorWithCourses(AppDAO appDAO) {
//        InstructorDetail tempInstructorDetail =
//                new InstructorDetail("http://www.youtube.com", "circket");
//
//        Instructor tempInstructor =
//                new Instructor("madhu", "madhureddy", "madhureddy@gmail.com", tempInstructorDetail);
//
//        System.out.println("Saving instructor: " + tempInstructor);
//        appDAO.save(tempInstructor);
//        System.out.println("Done!");
//    }
//
//    private void deleteInstructorDetail(AppDAO appDAO) {
//        int theId = 3;
//        System.out.println("deleting instructor detail id: " + theId);
//        appDAO.deleteInstructorDetailById(theId);
//
//        System.out.println("done");
//    }
//
//    private void findInstructionDetail(AppDAO appDAO) {
//
//        int theId = 2;
//        InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);
//        System.out.println("tempInstructorDetail:" + tempInstructorDetail);
//        System.out.println("the associated instructor:" + tempInstructorDetail.getInstructor());
//        System.out.println("done");
//    }
//
//    private void deleteInstructor(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("deleting instructor id:" + theId);
//        appDAO.deleteInstructorById(theId);
//        System.out.println("successfully completed");
//    }
//
//    private void findInstructor(AppDAO appDAO) {
//        int theId = 1;
//        System.out.println("finding instructor id: " + theId);
//        Instructor tempInstructor = appDAO.findInstructorById(theId);
//        System.out.println("tempInstructor:" + tempInstructor);
//        System.out.println("the associated instructorDetail only:" + tempInstructor.getInstructorDetail());
//    }
//}
//
