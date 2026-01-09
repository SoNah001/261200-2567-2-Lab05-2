import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;

    protected User (){
        this.name = "null";
        this.dob = LocalDate.now(); // current date
    }

    protected User (String Name,int year,int month,int day){
        this.name = Name;
        this.dob = LocalDate.of(year,month,day);
    }

    public String getName(){
        return this.name;
    }

    public LocalDate getdob(){
        return this.dob;
    }

    public void displayInfo(){
        System.out.println("Name: " + getName());
        System.out.println("Birthday: " + getdob());
    }

    public boolean isBirthday(){
        if(this.dob.getMonth() ==  LocalDate.now().getMonth() && this.dob.getDayOfMonth() ==  LocalDate.now().getDayOfMonth() ){
            return true;
        }
        else{
            return false;
        }
    }

    public void displayHappyBirthday() {
        if(isBirthday())
            System.out.println("Happy birthday " + this.name + "!");
    }

}
