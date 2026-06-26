package com.fsc.csc325;

import javafx.beans.property.*;

public class Student {

    private final IntegerProperty id;
    private final StringProperty firstName;
    private final StringProperty lastName;
    private final StringProperty department;
    private final StringProperty major;
    private final StringProperty email;
    private final StringProperty imageURL;

    public Student(int id, String firstName, String lastName,
                   String department, String major, String email, String imageURL) {
        this.id         = new SimpleIntegerProperty(id);
        this.firstName  = new SimpleStringProperty(firstName);
        this.lastName   = new SimpleStringProperty(lastName);
        this.department = new SimpleStringProperty(department);
        this.major      = new SimpleStringProperty(major);
        this.email      = new SimpleStringProperty(email);
        this.imageURL   = new SimpleStringProperty(imageURL);
    }

    public int getId()                       { return id.get(); }
    public IntegerProperty idProperty()      { return id; }

    public String getFirstName()                   { return firstName.get(); }
    public void setFirstName(String v)             { firstName.set(v); }
    public StringProperty firstNameProperty()      { return firstName; }

    public String getLastName()                    { return lastName.get(); }
    public void setLastName(String v)              { lastName.set(v); }
    public StringProperty lastNameProperty()       { return lastName; }

    public String getDepartment()                  { return department.get(); }
    public void setDepartment(String v)            { department.set(v); }
    public StringProperty departmentProperty()     { return department; }

    public String getMajor()                       { return major.get(); }
    public void setMajor(String v)                 { major.set(v); }
    public StringProperty majorProperty()          { return major; }

    public String getEmail()                       { return email.get(); }
    public void setEmail(String v)                 { email.set(v); }
    public StringProperty emailProperty()          { return email; }

    public String getImageURL()                    { return imageURL.get(); }
    public void setImageURL(String v)              { imageURL.set(v); }
    public StringProperty imageURLProperty()       { return imageURL; }
}
