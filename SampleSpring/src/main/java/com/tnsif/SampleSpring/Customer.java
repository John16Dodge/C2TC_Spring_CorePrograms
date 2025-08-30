package com.tnsif.SampleSpring;

public class Customer {
	private int id;
	private String Name;
	private String City;
	
	private Shopping s1;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getCity() {
		return City;
	}

	public void setCity(String city) {
		City = city;
	}

	public Shopping getS1() {
		return s1;
	}

	public void setS1(Shopping s1) {
		this.s1 = s1;
	}
	
}
