/**
 * 
 */
package com.sztancsik.demo;

import java.time.LocalDate;

import org.jspecify.annotations.Nullable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;


/**
 * Data Model for a fix of a Coffee machine
 */

@Entity
public class Fix {
//	public Fix(Long id, String servicer, String model, Date start_date, @Nullable Date end_date, @Nullable int work_hours) {
//		this.id=id;
//		this.servicer=servicer;
//		this.model=model;
//		this.start_date=start_date.toLocalDate();
//		if (end_date != null) this.end_date=end_date.toLocalDate();
//		this.work_hours=work_hours;
//
//	}
	
	public Fix()
	{
		
	}
	
	@Id
	@GeneratedValue
	public long id;
	
	@NotNull(message = "servicer name is mandatory")
	public String servicer;
	
	@NotNull(message = "serviced model is mandatory")
	public String model;
	
	@NotNull(message = "start_date is mandatory")
	public LocalDate start_date;
	
	public LocalDate end_date;
	public Integer work_hours;
}
