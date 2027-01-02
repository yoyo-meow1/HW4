package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myAbstractSpaceship{
	private int cargoCapacity, passengerCapacity;
	static final int BASE_COST = 3000, CARGO_COST_PER_MEGATON = 5, PASSENGER_COST = 3;
	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int annualMaintenanceCost = BASE_COST;
		annualMaintenanceCost += CARGO_COST_PER_MEGATON*this.cargoCapacity;
		annualMaintenanceCost += PASSENGER_COST*this.passengerCapacity;
		return annualMaintenanceCost;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.passengerCapacity;
	}

	@Override
	public String toString(){
        return super.toString()
        + "\n\tCargoCapacity=" + getCargoCapacity()
		+ "\n\tPassengerCapacity=" + getPassengerCapacity();
    }
}
