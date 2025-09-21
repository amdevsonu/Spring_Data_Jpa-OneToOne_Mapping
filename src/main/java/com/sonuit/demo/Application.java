package com.sonuit.demo;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		PersonRepository personrepo = context.getBean(PersonRepository.class);
		PassportRepository passportrepo = context.getBean(PassportRepository.class);
		Person person = new Person();
		person.setPersonName("Sonu");
		person.setPersonGender("Male");
		
		Passport passport = new Passport();
		passport.setPassportNo("MJK525Th9K");
		passport.setIssueDate(LocalDate.now());
		passport.setExpiryDate(LocalDate.now().plusYears(10)); //10 years from now will be the expire date of the passport
		
		passport.setPerson(person);
		person.setPassport(passport);
		
		personrepo.save(person);
		System.out.println("Record inserted...");
	}

}
