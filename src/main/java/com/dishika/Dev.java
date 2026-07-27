package com.dishika;

public class Dev {
    private Laptop laptop ;    //laptop.compile() will not work as this is just a reference and we have not created any object here.
    // laptop is also a property so use it in spring.xml file to make it work.

    public Laptop getLaptop() {
        return this.laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    };

    private int age;

	public int getAge() {
		return this.age;
	}

    //parameterized constructor of dev with age as a parameter and then using <constructor-arg> in spring.xml file to inject it
	public Dev(int age, Laptop laptop) {
        this.laptop = laptop;
        this.age = age;    
        System.out.println("Dev 1 constructor...");
    }

    public void setAge(int age) {
		this.age = age;
	}

    public Dev(){
        System.out.println("Dev constructor");
    }
    public void build(){
        System.out.println("Building a project");
        laptop.Compile();
    }
}
