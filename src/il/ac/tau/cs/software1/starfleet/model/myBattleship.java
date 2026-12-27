package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class myBattleship extends mySpaceship {
    private final List<Weapon> weapons;



    public myBattleship(String name,int commissionYear,float maximalSpeed,Set<?extends CrewMember> crewMembers,List<Weapon>weapons){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons=new ArrayList<>(weapons);
    }
    public List<Weapon> getWeapon(){
        return new ArrayList<>(weapons);
    }
    @Override
    public int getFirePower(){
        return super.getFirePower()+weapons.stream().mapToInt(Weapon::getFirePower).sum();
    }

    public int getWeaponsCost(){
        return this.getWeapon().stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
    }
    public abstract int getAnnualMaintenanceCost();
    @Override
    public String toString(){
        return super.toString()+"\n\t"+"WeaponArray="+this.weapons.toString();
    }
}
