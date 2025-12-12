package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import com.luv2code.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppDAOImpl implements AppDAO {

    private final EntityManager entityManager;

    @Autowired
    public AppDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Instructor instructor) {
        entityManager.merge(instructor); // merge() works for save and update
    }

    @Override
    public Instructor findInstructorById(int id) {
        return entityManager.find(Instructor.class, id);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int id) {
        Instructor instructor = entityManager.find(Instructor.class, id);
        if (instructor != null) {
            entityManager.remove(instructor);
        }
    }

    public List<Instructor> findAll() {
        return entityManager.createQuery("from Instructor", Instructor.class).getResultList();
    }

    @Override
    public InstructorDetail findInstructorDetailById(int id) {
        return entityManager.find(InstructorDetail.class, id);
    }
    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {
        InstructorDetail tempInstructorDetail = entityManager.find(InstructorDetail.class, theId);
        List<Course> courses = tempInstructorDetail.getInstructor().getCourses();

        for (Course tempCourse : courses) {
            tempCourse.setInstructor(null);
        }

        entityManager.remove(tempInstructorDetail);
    }



    @Override
    public List<Course> findCoursesByInstructorId(int theId) {

        TypedQuery<Course> query =
                entityManager.createQuery("from Course where instructor.id = :data", Course.class);

        query.setParameter("data", theId);

        List<Course> courses = query.getResultList();
        return courses;
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int theId) {
        TypedQuery<Instructor> query =
                entityManager.createQuery(
                        "select i from Instructor i " +
                                "JOIN FETCH i.courses " +
                                "JOIN FETCH i.instructorDetail " +
                                "where i.id = :data",
                        Instructor.class);

        query.setParameter("data", theId);

        Instructor instructor = query.getSingleResult();
        return instructor;
    }

    @Override
    @Transactional
    public void update(Instructor tempInstructor) {
        entityManager.merge(tempInstructor);
    }

    @Override
    @Transactional
    public void update(Course tempCourse) {
        entityManager.merge(tempCourse);
    }

    @Override
    public Course findCourseById(int theId) {
        return null; // unchanged as requested
    }

    @Override
    @Transactional
    public void deleteCourseById(int theId) {
        Course tempCourse=entityManager.find(Course.class,theId);
        entityManager.remove(tempCourse);
    }

    @Override
    public void saveCourse(Course tempCourse) {

    }

    @Override
    public Course findCourseAndReviewsByCoursesId(int theId) {
        TypedQuery<Course> query=entityManager.createQuery("select c from Course c" + "JOIN FETCH c.reviews"+"Where c.id =:data",Course.class);
        query.setParameter("data",theId);
        Course course = query.getSingleResult();
        return course;
    }

    @Override
    public Course findCourseAndStudentByCourseId(int theId) {
        TypedQuery<Course> query=entityManager.createQuery("select c from Course c" + "JOIN FETCH c.Students "+"Where c.id =:data",Course.class);
        query.setParameter("data",theId);
        Course course = query.getSingleResult();
        return course;
    }

    @Override
    public Student findStudentAndCourseByStudentId(int theId) {
        TypedQuery<Student> query=entityManager.createQuery("select s from Course s" + "JOIN FETCH s.courses "+"Where s.id =:data",Student.class);
        query.setParameter("data",theId);
        Student student = query.getSingleResult();
        return student;
    }

    @Override
    @Transactional
    public void update(Student tempStudent) {
      entityManager.merge(tempStudent);
    }

    @Override
    @Transactional
    public void deleteStudentById(int theId) {
      Student tempStudent = entityManager.find(Student.class,theId);
      if(tempStudent!=null)
      {
        List<Course>  courses = tempStudent.getCourses();
        for(Course tempCourse :courses)
        {
            tempCourse.getStudents().remove(tempStudent);
entityManager.remove(tempStudent);
        }

      }

    }


    @Transactional
    public void save(Course theCourse) {
        entityManager.persist(theCourse);

    }



}


