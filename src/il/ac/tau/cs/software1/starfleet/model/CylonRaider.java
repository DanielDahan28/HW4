package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myBattleShip {
public static final int BASIC_COST_RAIDER = 3500, CREW_COST = 500, ENGINE_COST = 1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers,
			myWeaponsList.getAnnualMaintenanceCost(weapons, BASIC_COST_RAIDER) 
			+ CREW_COST * crewMembers.size() + (int)(ENGINE_COST * maximalSpeed), 
			weapons);
	}
}
