package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myBattleShip {
	public static final int BASIC_COST_VIPER = 4000, CREW_COST = 500, ENGINE_COST = 500;
	
	public ColonialViper(String name, int commissionYear, float maximalSpeed, 
		Set<CrewWoman> crewMembers, List<Weapon> weapons) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers,
			myWeaponsList.getAnnualMaintenanceCost(weapons, BASIC_COST_VIPER) 
			+ CREW_COST * crewMembers.size() + (int)(ENGINE_COST * maximalSpeed), 
			weapons);
	}
}
