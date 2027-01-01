package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Bomber extends myAbstractBattleship {
	private static final int BASE_COST = 5000;
	private static final int DISCOUNT_DENOMINATOR = 10;
	private static final int CONSTANT = 10;
	private int numberOfTechnicians;
	
	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int annualMaintenanceCost = BASE_COST;
		annualMaintenanceCost += getWeaponsAnnualMaintenanceCost()* (CONSTANT - this.numberOfTechnicians) / DISCOUNT_DENOMINATOR;
		return annualMaintenanceCost;
	}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return this.numberOfTechnicians;
	}

	@Override
	public String toString(){
        return super.toString()
        + "\n\tAnnualMaintenanceCost" + getAnnualMaintenanceCost()
		+ "\n\tNumberOfTechnicians" + getNumberOfTechnicians();
    }
}
