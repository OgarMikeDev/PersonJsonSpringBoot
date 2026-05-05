package org.example.model;

public class Person {
    private String name;
    private int age;
    private String male;
    private boolean married;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String isMale() {
        return male;
    }

    public void setMale(String male) {
        this.male = male;
    }

    public boolean isMarried() {
        return married;
    }

    public void setMarried(boolean married) {
        this.married = married;
    }

    @Override
    public String toString() {
        return "org.example.model.Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", male=" + male +
                ", married=" + married +
                '}';
    }
}
