package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship{
    private static final int BASE_FIRE_POWER = 10;
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship (String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

	public String getName() {
		return this.name;
	}

	public int getCommissionYear() {
		return this.commissionYear;
	}

	public float getMaximalSpeed() {
		return this.maximalSpeed;
	}

	public int getFirePower() {
		return BASE_FIRE_POWER;
	}

	public Set<? extends CrewMember> getCrewMembers() {
		return this.crewMembers;
	}

	public abstract int getAnnualMaintenanceCost();

    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }

    @Override
    public boolean equals(Object obj){
        if (obj == null){return false;}
        if (!(obj instanceof Spaceship)){return false;}
        Spaceship member = (Spaceship)obj;
        String outerName = member.getName();
        return Objects.equals(this.name, outerName);
    }

    @Override
    public String toString(){
        return getClass().getSimpleName()
            + "\n\tName=" + getName()
            + "\n\tCommissionYear=" + getCommissionYear()
            + "\n\tMaximalSpeed=" + getMaximalSpeed()
            + "\n\tFirePower=" + getFirePower()
            + "\n\tCrewMembers=" + getCrewMembers().size()
            + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
