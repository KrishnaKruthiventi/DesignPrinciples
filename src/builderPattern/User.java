package builderPattern;

public class User {
	
	private String firstName;
	private String lastName;
	private int age;
	private String address;
	private String phone;
	
	private User(UserBuilder builder) {
		this.firstName = builder.firstName;
		this.lastName = builder.lastName;
		this.age = builder.age;
		this.phone = builder.phone;
		this.address = builder.address;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	public String toString() {
		return "User: " + this.firstName + ", " + this.lastName + ", " + this.age + ", " + this.phone + ", " + this.address;
	}
	
	public static class UserBuilder {
		private final String firstName;
		private final String lastName;
		private int age = 0;
		private String phone = "";
		private String address = "";
		
		public UserBuilder(String firstName, String lastName) {
			this.firstName = firstName;
			this.lastName = lastName;
		}
		
		public UserBuilder age(int age) {
			this.age = age;
			return this;
		}
		
		public UserBuilder phone(String phone) {
			this.phone = phone;
			return this;
		}
		
		public UserBuilder address(String address) {
			this.address = address;
			return this;
		}
		
		public User build() {
			User user = new User(this);
			validateUserObject(user);
			return user;
		}
		
		private void validateUserObject(User user) {
			if(user.getAge() < 0) {
				throw new IllegalStateException("Age can't be negative");
			}
		}
	}
	
}
