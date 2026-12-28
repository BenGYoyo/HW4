package il.ac.tau.cs.software1.starfleet.model;

public abstract class myCrewMember implements CrewMember 
{
    private String name;
    private int age;
    private int yearsInService;

    protected myCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getYearsInService() {
        return yearsInService;
    }

    @Override
    public boolean equals(Object o) {
        // 1. not a crew member? return false
        if (!(o instanceof myCrewMember)) {
            return false;
        }
        // 2. cast o
        myCrewMember other = (myCrewMember) o;
        // 3. compare the names
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        // the hash code of the name   
        name.hashCode();
        return name.hashCode();
    }
}