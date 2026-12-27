package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Set;

public abstract class mySpaceship implements Spaceship {
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final Set<CrewMember> crewMembers;
    private static final int BASE_FIRE_POWER = 10;
    


    public mySpaceship(String name,int commissionYear,float maximalSpeed,Set<?extends CrewMember> crewMembers){
        this.name=name;
        this.commissionYear=commissionYear;
        this.maximalSpeed=maximalSpeed;
        this.crewMembers = new HashSet<>(crewMembers);
        
    }
    public String getName(){
        return this.name;
    }
    public Set<?extends CrewMember> getCrewMembers(){
        return new HashSet<>(this.crewMembers);
    }
    public int getCommissionYear(){
        return this.commissionYear;
    }
    public float getMaximalSpeed(){
        return this.maximalSpeed;
    }
    public int getFirePower(){
        return BASE_FIRE_POWER;
    }
    public abstract int getAnnualMaintenanceCost();

}
