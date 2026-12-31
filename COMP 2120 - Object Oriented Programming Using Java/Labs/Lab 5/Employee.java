public class Employee {

		private String EmployeeName; //encap
		private String EmployeeID;
		private String Address;
		private String JobTitle;
		private double Salary;
		private double BonusPercentage;
		
		public String getEmployeeName() {
			return EmployeeName;
		}

		public void setEmployeeName(String name) { // this is the empl name 
		    if (name == null) {
		        System.out.println("Name can't be null.");
		        return;
		    }

		    if (name.trim().isEmpty()) {
		        System.out.println("Name can't be empty.");
		        return;
		    }
		    EmployeeName = name;
		}
		
		public String getEmployeeID() {
		    return EmployeeID;
		}
		// We check that it's exactly 6 characters long and made of letters/numbers only
		public void setEmployeeID(String id) {
		    if (id != null && id.length() == 6 && id.matches("[a-zA-Z0-9]")) { //commas not needed for .matches
		        this.EmployeeID = id;
		    } else {
		        System.out.println("ID must be 6 alphanumeric characters.");
		    }
		}
		
		public double getSalary() {
		    return Salary;
		}

		public void setSalary(double salary) { // we need a salary from [30k,200k]
		    if (salary >= 30000 && salary <= 200000) {
		        this.Salary = salary;
		    } else {
		        System.out.println("Salary must be between 30,000 and 200,000.");
		    }
		}

		public double getBonusPercentage() {
		    return BonusPercentage;
		}

		public void setBonusPercentage(double bonus) { //bonus pay [0,100]
		    if (bonus >= 0 && bonus <= 100) {
		        this.BonusPercentage = bonus;
		    } else {
		        System.out.println("Bonus must be between 0 and 100.");
		    }
		}

		public String getAddress() {
		    return Address;
		}

		public void setAddress(String address) {
		    if (address != null && address.contains(" ") && !address.trim().isEmpty()) {
		        this.Address = address;
		    } else {
		        System.out.println("Address must contain a space (ex. '123 Sesame St').");
		    }
		}

		public String getJobTitle() {
		    return JobTitle;
		}

		public void setJobTitle(String jobTitle) { // these are the diff job titles empl have
		    if (jobTitle.equals("Manager") || jobTitle.equals("Developer") ||
		        jobTitle.equals("Designer") || jobTitle.equals("Tester")) {
		        this.JobTitle = jobTitle;
		    } else {
		        System.out.println("You can only be a Manager, Developer, Designer, or Tester.");
		    }
		}

	public double CalculateTotalPay() {
		return Salary + (Salary * BonusPercentage / 100);
	}
		
}



