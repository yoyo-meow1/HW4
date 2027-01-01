package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {
	private static final String STANDARD_WEAPON_NAME = "Laser Cannons";
	private static final int STANDARD_WEAPON_FIRE_POWER = 10;
	private static final int STANDARD_WEAPON_MAINTENANCE_COST = 100;
	private static final int CLOAKING_COST_PER_SHIP = 50;
	private static int stealthCruiserCount = 0;

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		stealthCruiserCount++;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, createStandardWeapons());
	}
	private static List<Weapon> createStandardWeapons(){
		List<Weapon> standardWeapons = new ArrayList<>();
		standardWeapons.add(new Weapon(STANDARD_WEAPON_NAME,STANDARD_WEAPON_FIRE_POWER, STANDARD_WEAPON_MAINTENANCE_COST));
		return standardWeapons;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int annualMaintenanceCost = super.getAnnualMaintenanceCost();
		annualMaintenanceCost += CLOAKING_COST_PER_SHIP * stealthCruiserCount;
		return annualMaintenanceCost;
	}
}
