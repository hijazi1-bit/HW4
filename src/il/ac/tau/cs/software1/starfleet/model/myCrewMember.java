package il.ac.tau.cs.software1.starfleet.model;

public abstract class myCrewMember implements CrewMember {
    private final String name;
    private final int age;
    private final int yearsInService;




    public myCrewMember(String name, int age, int yearsInService){
        this.name=name;
        this.age=age;
        this.yearsInService=yearsInService;
    }
    public int getAge(){
        return this.age;
    }
    public int getYearsInService(){
        return this.yearsInService;
    }
    public String getName(){
        return this.name;
    }
    @Override
    public int hashCode() {
    return this.getName().hashCode();
    }
    @Override
    public boolean equals(Object other){
        if(other instanceof myCrewMember){
            return ((myCrewMember)other).getName().equals(this.getName());
        }
        else{
            return false;
        }
        
    }

}
