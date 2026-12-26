package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myBasicSpaceShip {
	private static final int BASIC_COST_TRANSPORT = 3000, PASSENGER_COST = 3, CARGO_COST = 5;
	private int cargoCapacity, passengerCapacity;

	public TransportShip(String name, int commissionYear, float maximalSpeed,
		 Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers, BASIC_FIREPOWER, 
			(BASIC_COST_TRANSPORT + CARGO_COST * cargoCapacity + PASSENGER_COST * passengerCapacity));
		this.passengerCapacity = passengerCapacity;
		this.cargoCapacity = cargoCapacity;
	}

	

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		// TODO (Question 2): implement
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		// TODO (Question 2): implement
		return passengerCapacity;
	}

	@Override
	public String toString()
	{
		return super.toString() + "\n\tCargoCapacity=" + cargoCapacity
		+ "\n\tPassengerCapacity=" + passengerCapacity;
	}

	// TODO (Question 3): ships also need toString, equals and hashCode.
	// Decide in which classes they should be written.
}
