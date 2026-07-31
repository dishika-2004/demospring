package com.dishika;

public class Laptop implements Computer {
    public Laptop(){
        System.out.println("Laptop constructor..");
    }
    @Override
    public void Compile(){
        System.out.println("Compiling in laptop....");
    }
}
