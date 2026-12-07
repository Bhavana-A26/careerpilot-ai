package com.careerpilot.backend.model;

public class Student {

    private String name;
    private String college;
    private String skill;
    
    public Student(String name, String college, String skill) 
    {
    this.name = name;
    this.college = college;
    this.skill = skill;
    }
    public String getName()
    {
        return name;
    }
    public String getCollege()
    {
        return college;
    }
    public String getSkill()
    {
        return skill;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setCollege(String college)
    {
        this.college = college;
    }
    public void setSkill(String skill)
    {
        this.skill = skill;
    }


}