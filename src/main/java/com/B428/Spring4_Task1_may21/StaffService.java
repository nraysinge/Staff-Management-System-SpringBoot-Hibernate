package com.B428.Spring4_Task1_may21;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StaffService {

	@Autowired
	StaffDao dao;

	public String addStaff(Staff stf) {
		return dao.addStaff(stf);
	}

	public String addMultipleStaff(List<Staff> list) {
		return dao.addMultipleStaff(list);
	}

	public List<Staff> getStaffRecord() {
		return dao.getStaffRecord();
	}

	public Staff getStaffById(int id) {
		Staff staff = dao.getStaffById(id);
		if (staff != null) {
			return staff;
		}
		return null;
	}

	public List<Staff> getStaffSalarymorethan20k() {
		List<Staff> list = dao.getStaffSalarymorethan20k();
		if (!list.isEmpty()) {

			return list;
		}
		return null;
	}

	public List<Staff> getStaffByExperience() {
		return dao.getStaffByExperience();
	}

	public Staff getMaxSalart() {
		return dao.getMaxSalaryStaff();
	}

	public String updateSalary(int id, double salary) {
		return dao.updateSalary(id, salary);
	}

	public String getMinExperienceStaffName() {

		return dao.getMinExperienceStaffName();
	}

	public List<Staff> getTrainerList() {

		return dao.getTrainerList();
	}

	public List<Staff> getNonTrainerList() {

		return dao.getNonTrainerList();
	}
}
