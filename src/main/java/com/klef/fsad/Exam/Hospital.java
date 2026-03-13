package com.klef.fsad.Exam;

import javax.annotation.Generated;

@Entity
@Table(name="Hospital")
public class Hospital {
@id
@Generated=(strategy=generationType.Auto)
private int id;
private string name;
private String description;
private int Data;
private double price;
private int Status;

public Hospital() {}

public Hospital(String name, String description, double price, int quantity) {
    this.name = name;
    this.description = description;
    this.Data=Data;
    this.price = price;
    this.Status= Status;
}

public int getId() {
    return id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}
public int getData() {
	return Data;
}
public void setData(int Data) {
	this.Data=Data;

public double getPrice() {
    return price;
}

public void setPrice(double price) {
    this.price = price;
}

public String getStatus() {
    return quantity;
}

public void setStatus(String Status) {
    this.Status = Status;
}
}

}
