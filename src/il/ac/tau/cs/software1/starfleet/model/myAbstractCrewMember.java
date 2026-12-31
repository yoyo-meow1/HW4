package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

abstract public class myAbstractCrewMember implements CrewMember{
    private int age;
	private int yearsInService;
	private String name;

	public myAbstractCrewMember(int age, int yearsInService, String name){
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public int getAge() {
		return this.age;
	}

	public int getYearsInService() {
		return this.yearsInService;
	}

    public int hashCode(){
        return Objects.hashCode(this.name);
    }

    public boolean equals(Object obj){
        if (obj == null){return false;}
        if (!(obj instanceof CrewMember)){return false;}
        CrewMember member = (CrewMember)obj;
        String outerName = member.getName();
        return Objects.equals(this.name, outerName);
    }
}
