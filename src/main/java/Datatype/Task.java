package Datatype;

public class Task {
    protected String description;
    protected Boolean isDone;

    public Task (String description){
        this.description = description;
        this.isDone = false;
    }

    public String getDescription(){
        return this.description;
    }

    public void markAsDone() {
        if (this.isDone){
            System.out.println("This flower has already bloomed!");
        }
        else {
            this.isDone = true;
        }
    }

    public void unmarkAsDone() {
        if (this.isDone){
            this.isDone = false;
            System.out.println(this.description + " has been unmarked!");
            System.out.println("One less flower in your garden...");
        }
        else {
            System.out.println("Your lack of progress... has already been noted.");
        }
    }

    public String getStatusIcon(){
        return (isDone ? "x" : " ");
    }

    public String toFileFormat() {
        return "";
    }

    @Override
    public String toString(){
        return "[" + this.getStatusIcon() + "] " + description;
    }
}
