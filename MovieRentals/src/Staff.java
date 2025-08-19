public class Staff extends Person{
    private int staffID;
    private String role;

    public Staff(String name, String race,int staffID,String role) {
        super(name, race);
        this.role = role;
        this.staffID = staffID;
    }

}
