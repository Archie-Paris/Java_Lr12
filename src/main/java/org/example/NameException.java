package org.example;

public class NameException extends Exception{
    private String Ename;

    public NameException(String Ename){
        super("Нельзя что бы имя сотрудника было пустым: " + Ename);
        this.Ename = Ename;
    }
    public String getEname(){
        return Ename;
    }

}
