package com.springcore.auto.wire.annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp {
	private Address address;

	public Address getAddress() {
		return address;
	}
    @Autowired @Qualifier("address3")

	public void setAddress(Address address) {
		System.out.println("setter");
		this.address = address;
	}

	
	public Emp() {
		super();
		System.out.println("const");
// TODO Auto-generated constructor stub
	}

	public Emp(Address address) {
		super();
		System.out.println("const-1");
this.address = address;
	}

	@Override
	public String toString() {
		return "Emp [address=" + address + "]";
	}
	
	
}
