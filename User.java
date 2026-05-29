package com.codegnan;

class User extends Person {

    public User(String name) {
        super(name);
    }

    @Override
    void role() {
        System.out.println(name + " is a Library User");
    }
}