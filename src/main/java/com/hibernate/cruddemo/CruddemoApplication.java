package com.hibernate.cruddemo;

import com.hibernate.cruddemo.dao.AppDAO;
import com.hibernate.cruddemo.entity.Instructor;
import com.hibernate.cruddemo.entity.InstructorDetail;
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
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        return runner->{
         //  createInstructor(appDAO);
           // findInstructorById(appDAO);
         //   deleteInstructorById(appDAO);
           // getInstructorDetailOnly(appDAO);
           // updateInstructorAndInstructorDetail(appDAO);
            updateInstructorDetailOnly(appDAO);

        };
    }

    private void updateInstructorDetailOnly(AppDAO appDAO) {
        int theId = 15;
        InstructorDetail tempInstructorDetail = appDAO.getInstructorDetailOnly(theId);
        tempInstructorDetail.setYoutubeChennel("Kali mata ki jay bharat mata ki jay");
        appDAO.updateInstructorDetailOnly(tempInstructorDetail);
        System.out.println("Done");

    }

    private void updateInstructorAndInstructorDetail(AppDAO appDAO) {
        int theId=14;

        Instructor tempinstructor = appDAO.findInstructorById(theId);
         tempinstructor.setFirstName("Kala kutta ");
         tempinstructor.getInstructorDetail().setYoutubeChennel("Murga mobile wala kiss");

         appDAO.updateInstructor(tempinstructor);
         System.out.println("Done");


    }

    private void getInstructorDetailOnly(AppDAO appDAO) {

        int theId = 15;
        System.out.println("The Required Instructordetail is"+appDAO.getInstructorDetailOnly(theId));
    }


    private void deleteInstructorById(AppDAO appDAO) {
        int theId = 2;
        System.out.println("deleting instructor of Id" +theId);
        appDAO.deleteInstructorById(theId);

        System.out.println("ddone");
    }

    private void findInstructorById(AppDAO appDAO) {
        int theId = 4;
        System.out.println("getting the id by" +theId);
        Instructor instructor = appDAO.findInstructorById(theId);


        System.out.println("instructor is "+ instructor );
        System.out.println("instructordetail is "+ instructor.getInstructorDetail());
    }

    private void createInstructor(AppDAO appDAO) {

        Instructor tempInstructor = new Instructor("Chad","DARBY","chad@gmail.com");

        InstructorDetail tempInstructorDetail = new InstructorDetail("luv 2 cdode","www.utube,.com");

        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Instructor tempInstructor1 = new Instructor("Shailesh","Kumar","shaileshsai457@gmail.com");

        InstructorDetail tempInstructorDetail1 = new InstructorDetail("luv 2 listen music","www.linkedin.com");

        tempInstructor1.setInstructorDetail(tempInstructorDetail1);

        //Note - this will also save the detail of object due to cascading
        System.out.println("Saving Instructor" +tempInstructor);
        appDAO.save(tempInstructor);
        appDAO.save(tempInstructor1);



    }
}
