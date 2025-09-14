package com.useraccount.entity;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Objects;

import org.hibernate.annotations.GeneratorType;

import jakarta.persistence.Entity;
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
	//@Generatevalue differ from ashok.
	private int user_id;
	private String full_name;
	private String email;
	private long phno;
	private String gender;
	private Date dob;
	private int ssn;
	private String active_sw;
	private Timestamp create_date;
	private Timestamp update_date;

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserAccount other = (UserAccount) obj;
		return Objects.equals(active_sw, other.active_sw) && Objects.equals(create_date, other.create_date)
				&& Objects.equals(dob, other.dob) && Objects.equals(email, other.email)
				&& Objects.equals(full_name, other.full_name) && Objects.equals(gender, other.gender)
				&& phno == other.phno && ssn == other.ssn && Objects.equals(update_date, other.update_date)
				&& user_id == other.user_id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(active_sw, create_date, dob, email, full_name, gender, phno, ssn, update_date, user_id);
	}

}
