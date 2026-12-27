package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		// TODO (Question 4): implement
		List<Spaceship> sort = new ArrayList<>(fleet);
		sort.sort(new myComparator());
		List<String> output = new ArrayList<>();
		for(Spaceship ship : sort)
		{
			output.add(ship.toString());
		}
		return output;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		// TODO (Question 5): implement
		Map<String,Integer> count = new HashMap<>();
		for(Spaceship ship : fleet)
		{
			String type = ship.getClass().getSimpleName();
			if(count.containsKey(type))
				count.put(type, count.get(type) + 1);
			else
				count.put(type, 1);
		}
		return count;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		// TODO (Question 6): implement
		int total = 0;
		for(Spaceship ship : fleet)
		{
			total += ship.getAnnualMaintenanceCost();
		}
		
		return total;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		// TODO (Question 7): implement
		Set<String> weapons = new HashSet<>();
		for(Spaceship ship : fleet)
		{
			if(ship instanceof myBattleShip)
			{
				List<Weapon> shipWeapons = ((myBattleShip)ship).getWeapon();
 				for(Weapon weapon : shipWeapons)
				{
					weapons.add(weapon.getName());
				}
			}
		}
		return weapons;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float)sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		// TODO (Question 8): implement
		Map<Officer, Spaceship> officers = new HashMap<>();
		for (Spaceship ship : fleet)
		{
			Officer highestRanking = null;
			for(CrewMember cm : ship.getCrewMembers())
			{
				if(cm instanceof Officer)
				{
					if(highestRanking == null)
						highestRanking = (Officer)cm;
					else if(highestRanking.getRank().compareTo(((Officer)cm).getRank()) < 0)
						highestRanking = (Officer)cm;
				}
			}
			if(highestRanking != null)
			{
				officers.put(highestRanking, ship);
			}
		}
		return officers;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		// TODO (Question 9): implement
		List<Map.Entry<OfficerRank, Integer>> ranks = new ArrayList<>();
		Map<OfficerRank, Integer> ranksMap = new HashMap<>();
		for (Spaceship ship : fleet)
		{
			for(CrewMember cm : ship.getCrewMembers())
			{
				if(cm instanceof Officer)
				{
					ranksMap.put(((Officer)cm).getRank(),
					 ranksMap.getOrDefault(((Officer)cm).getRank(), 0) + 1);
				}
			}
		}
		for(Map.Entry<OfficerRank, Integer> entry : ranksMap.entrySet())
		{
			ranks.add(entry);
		}
		Collections.sort(ranks, new myComparatorRanks());
		return ranks;
	}

}
