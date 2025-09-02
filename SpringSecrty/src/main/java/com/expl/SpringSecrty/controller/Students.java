package com.expl.SpringSecrty.controller;

import lombok.Data;

@Data
public class Students {

	private int id;
	private String name;
	private double marks;
	

    public Students(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters required for JSON serialization
    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    // optional
    @Override
    public String toString() {
        return "Students{" + "id=" + id + ", name='" + name + '\'' + ", marks=" + marks + '}';
    }
	
}
