package com.nt.model;
//Model cum Entity class
import java.io.Serializable;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
//implements Serializable is optional nut,in future this project wants  to talk with another project ,and want to send some data in the form of employee object that time implementing Serializable is very ussful
@Data
@Entity
@Table(name = "BOOT_STUDENT")
//custom Query for predefined method.
@SQLDelete(sql ="UPDATE BOOT_STUDENT SET STATUS='deleted' WHERE SNO=?")//if any record is delete operations is performed then this @SQLDelete annotation will softly delete the record.
//once record is delete,marked as deleted it should not participate in any type  of persistence operations thats why we have to write @Where Clause condition.
@Where(clause = "STATUS <> 'deleted'")//to avoid softly deleted records not participating in any persistence operations.
//<> means not equal to 
public class Student implements Serializable {
	
@Id
@SequenceGenerator(name = "gen1",sequenceName = "STD_ID_SEQ",initialValue = 1,allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "gen1")
private Integer sno;
private String sname;
private String sclgName="Kprit";
private String saddrs;
private Float avg;
private String result;
private String status="active";//by default it should have active.
private String dname;
@Transient
private String vflag1="no";
//while inserting record no value is given then by default active will be inserted.
}
