package projects;

import java.io.*;

public class Tasks implements Serializable{

    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private boolean status;

    public Tasks(int id, String title) {
        this.id = id;
        this.title = title;
        status = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void markCompleted(){
        this.status = true;
    }

    public String isCompleted() {
        if (isStatus() == true) {
            return "Completed.";
        }else {
            return "Incompleted";
        }
    }

    public String toString() {
        return "ID -> " + id + " \n" + "Title -> " + title + "\n" + "Status -> " + isCompleted();
    }
}
