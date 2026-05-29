package com.codegnan;

class Admin extends Person {

    public Admin(String name) {
        super(name);
    }

    @Override
    void role() {
        System.out.println(name + " is Library Admin");
    }
}
