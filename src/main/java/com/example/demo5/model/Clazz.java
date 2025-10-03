package com.example.demo5.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "classs")
public class Clazz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int class_id;

    private String name;

    @OneToMany(mappedBy = "aClass", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Student> students;

    public Clazz() {
    }

    public Clazz(int class_id, String name, List<Student> students) {
        this.class_id = class_id;
        this.name = name;
        this.students = students;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
