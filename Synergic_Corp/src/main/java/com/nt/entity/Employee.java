package com.nt.entity;

import java.util.Date;

import javax.persistence.Id;

import org.hibernate.annotations.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {
	
	@Id
	private Integer id;
	private String name;
	private String mail;
	private Date dateOfBirth;
	private String gender;
	private String address;
	private String city;
	private String state;
	private Integer pinCod;
	private String country;

}
