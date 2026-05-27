package com.B428.Spring4_Task1_may21;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
//@RequestMapping("/staff")
public class StaffController {

	@Autowired
	StaffService service;

	@PostMapping("/add-staff")
	public String addStaff(@RequestBody Staff stff) {
		System.err.println("Added");
		return service.addStaff(stff);
	}

	@PostMapping("/add-staffList")
	public String addMultipleStaff(@RequestBody List<Staff> list) {
		System.err.println("List Added");
		return service.addMultipleStaff(list);
	}

	@GetMapping("/get-allStaff")
	public List<Staff> getAllStaff() {
		System.err.println("list display in postman");
		return service.getStaffRecord();
	}

	@GetMapping("/get-1Staff/{id}")
	public Staff getStaffById(@PathVariable int id) {
		System.err.println("Staff....");
		return service.getStaffById(id);
	}

	@GetMapping("/get-morethan-20k")
	public Object getStaffSalarymorethan20k() {
		List<Staff> list = service.getStaffSalarymorethan20k();
		if (list != null) {
			System.err.println("More than 20k");
			return list;
		}
		return "No staff found with salary more than 20000";
	}

	@GetMapping("/get-staff-experience")
	public List<Staff> getStaffByExperience() {
		System.err.println("Experience Staff print in postman ");
		return service.getStaffSalarymorethan20k();
	}
	
	@GetMapping("/get-max-salaryStaff")
	public Staff getMaxSalaryStaff() {
		System.err.println("staff show in postman");
		return service.getMaxSalart();
	}
	
	@PatchMapping("/update-staf-salary/{id}/{salary}")
	public String updateSalary(@PathVariable int id,@PathVariable double salary) {
		String msg = service.updateSalary(id, salary);
		System.err.println("update in postman22");
		return msg;
	}
	
	@GetMapping("/min-experience-name")
	public String getMinExperienceStaffName() {

	    return service.getMinExperienceStaffName();
	}
	
	@GetMapping("/trainer-list")
	public List<Staff> getTrainerList() {

	    return service.getTrainerList();
	}
	
	@GetMapping("/non-trainer-list")
	public List<Staff> getNonTrainerList() {

	    return service.getNonTrainerList();
	}
}
