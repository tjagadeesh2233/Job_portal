package com.example.demo;

public class ApplicationDTO {
	
	 private Long id;
	    private Long jobId;
	    private String name;
	    private String email;
	    private String phone;
		public ApplicationDTO(Long id, Long jobId, String name, String email, String phone) {
			super();
			this.id = id;
			this.jobId = jobId;
			this.name = name;
			this.email = email;
			this.phone = phone;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getJobId() {
			return jobId;
		}
		public void setJobId(Long jobId) {
			this.jobId = jobId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}

	    // Constructors, Getters, and Setters
	

}
