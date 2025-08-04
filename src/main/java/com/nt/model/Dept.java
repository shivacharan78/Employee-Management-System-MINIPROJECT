package com.nt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "DEPARTMENT")
public class Dept {
	@Id
	@GeneratedValue
	private Integer dno;
	private String dname;
}
