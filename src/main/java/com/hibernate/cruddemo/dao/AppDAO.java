package com.hibernate.cruddemo.dao;

import com.hibernate.cruddemo.entity.Instructor;
import com.hibernate.cruddemo.entity.InstructorDetail;


public interface AppDAO {

    void save(Instructor theInstructor);
    Instructor findInstructorById(int theId);
    void deleteInstructorById(int theId);

    InstructorDetail getInstructorDetailOnly(int theId);
    void updateInstructor(Instructor tempInstructor);
    void updateInstructorDetailOnly(InstructorDetail tempInstructorDetail);

}
