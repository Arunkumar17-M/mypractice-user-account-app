package com.useraccount.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CurrentTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccount{

	@Id
	@GeneratedValue
	private Integer userId;

	private String fullName;

	private String email;

	private Long phno;

	private String gender;

	private LocalDate dob;

	private Long ssn;

	private String activeSw = "Y";

	@CurrentTimestamp
	private LocalDate currentDate;

	@UpdateTimestamp
	private LocalDate updatedDate;

}
