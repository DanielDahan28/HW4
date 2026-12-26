package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myBattleShip {
	public static final int BASIC_COST_FIGHTER = 2500, ENGINE_COST_RATIO = 1000;

	// You may change the type of the parameter crewMembers to Set<? extends CrewMember>
	public Fighter(String name, int commissionYear, float maximalSpeed, 
		Set<CrewMember> crewMembers, List<Weapon> weapons) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers,
			myWeaponsList.getAnnualMaintenanceCost(weapons, BASIC_COST_FIGHTER) 
			+ (int) (ENGINE_COST_RATIO * maximalSpeed), weapons);
		}
	
}
