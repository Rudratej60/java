package com.codegnan;

abstract class Person {

    protected String name;

    public Person(String name) {
        this.name = name;
    }

    abstract void role();
}