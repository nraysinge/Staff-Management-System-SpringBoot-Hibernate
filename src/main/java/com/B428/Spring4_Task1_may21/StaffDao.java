package com.B428.Spring4_Task1_may21;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StaffDao {

	@Autowired
	SessionFactory snf;

	public String addStaff(Staff stf) {
		Session sn = snf.openSession();
		sn.persist(stf);
		sn.beginTransaction().commit();
		return "Staff Added....";
	}

	public String addMultipleStaff(List<Staff> list) {
		Session sn = snf.openSession();
		for (Staff staff : list) {
			sn.persist(staff);
		}
		sn.beginTransaction().commit();
		return "Added All staff";
	}

	public List<Staff> getStaffRecord() {
		Session sn = snf.openSession();
		List<Staff> list = sn.createQuery("from Staff", Staff.class).list();
		for (Staff s : list) {
			System.err.println(s);
		}
		return list;
	}

	public Staff getStaffById(int id) {
		Session sn = snf.openSession();
		Staff s = sn.get(Staff.class, id);
		return s;
	}

	public List<Staff> getStaffSalarymorethan20k() {
		Session sn = snf.openSession();
		List<Staff> list = sn.createQuery("from Staff where salary > 20000", Staff.class).list();
		return list;
	}
	
	public List<Staff> getStaffByExperience() {
		Session sn = snf.openSession();
		List<Staff> list = sn.createQuery("from Staff where experience between 10 and 20", Staff.class).list();
		return list;
	}
	
	public Staff getMaxSalaryStaff() {
	    Session sn = snf.openSession();
	    return sn.createQuery("from Staff where salary=(select max(salary) from Staff)",Staff.class).uniqueResult();
	}
	
	public String updateSalary(int id, double salary) {
	    Session sn = snf.openSession();
	    Staff st = sn.get(Staff.class,id);
	    st.setSalary(salary);
	    sn.merge(st);
	    sn.beginTransaction().commit();
	    return "Salary Updated";
	}
	
	public String getMinExperienceStaffName() {
		Session sn = snf.openSession();
		return sn.createQuery("select name from Staff where experience=(select min(experience) from Staff)",String.class).uniqueResult();
	}
	
	public List<Staff> getTrainerList() {
	    Session sn = snf.openSession();
	    return sn.createQuery("from Staff where profile='Trainer'",Staff.class).list();
	}
	
	public List<Staff> getNonTrainerList() {
	    Session sn = snf.openSession();
	    return sn.createQuery("from Staff where profile!='Trainer'",Staff.class).list();
	}
}
