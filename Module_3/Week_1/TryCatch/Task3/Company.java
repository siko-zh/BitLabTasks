package Module_3.Week_1.TryCatch.Task3;

public class Company {
    private String name;
    private Worker director;

    public Company(String name, Worker director) {
        this.name = name;
        this.director = director;
    }

    public Company() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Worker getDirector() {
        return director;
    }

    public void setDirector(Worker director) {
        this.director = director;
    }

    String getData(){
        try {
            return "Company name: "+ name + ". Information about director -> " + director.getName() + " " + director.getSurname() + ".";
        }catch (NullPointerException e) {
            return  "Data not found";
        }
    }
}
