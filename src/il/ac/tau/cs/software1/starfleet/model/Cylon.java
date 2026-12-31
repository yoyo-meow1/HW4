package il.ac.tau.cs.software1.starfleet.model;

/*
 * A Cylon crew member: a robot that looks like a human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Cylon extends myAbstractCrewMember {
	private int modelNumber;

	public Cylon(String name, int age, int yearsInService, int modelNumber) {
		super(age, yearsInService, name);
		this.modelNumber = modelNumber;
	}

	// The number of the model that this Cylon was built from (between 1 and 12)
	public int getModelNumber() {
		return this.modelNumber;
	}
}