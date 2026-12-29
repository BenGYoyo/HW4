package il.ac.tau.cs.software1.starfleet.model;


import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		// TODO (Question 4): implement
		List<Spaceship> ships = new ArrayList<>(fleet);
		List<String> shipDescriptions = new ArrayList<>();
		Collections.sort(ships, new myShipComparator());
		for (Spaceship ship : ships) {
			shipDescriptions.add(ship.toString());
		}
		return shipDescriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		// TODO (Question 5): implement
		Map<String, Integer> count = new HashMap<>();
		for (Spaceship w : fleet) {
			count.put(w.getClass().getSimpleName(), count.getOrDefault(w.getClass().getSimpleName(), 0) + 1);
		}
		return count;
	}

	


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		// TODO (Question 6): implement
		int totalMaintenanceCost = 0;
		for (Spaceship ship : fleet) {
			totalMaintenanceCost += ship.getAnnualMaintenanceCost();
		}
		return totalMaintenanceCost;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		// TODO (Question 7): implement
		Set<String> weaponNames = new HashSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myBattleship) {
				for (Weapon weapon : ((myBattleship) ship).getWeapon()) {
					// Add weapon name to the set
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;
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
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		// TODO (Question 8): implement
		Map<Officer, Spaceship> officerShipMap = new HashMap<>();

		for (Spaceship ship : fleet) {
			Officer highestRankingOfficer = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officer = (Officer) crewMember;
					if (highestRankingOfficer == null || officer.getRank().compareTo(highestRankingOfficer.getRank()) > 0) {
						highestRankingOfficer = officer;
					}
				}
			}
			if (highestRankingOfficer != null) {
				// Add the highest ranking officer and their ship to the map
				officerShipMap.put(highestRankingOfficer, ship);
			}
		}
		return officerShipMap;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		// TODO (Question 9): implement
		Map<OfficerRank, Integer> officerRankMap = new HashMap<>();

		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officer = (Officer) crewMember;
					officerRankMap.put(officer.getRank(), officerRankMap.getOrDefault(officer.getRank(), 0) + 1);
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> entries = new ArrayList<>(officerRankMap.entrySet());
		entries.sort(new myRankComparator());
		return entries;
	}

}
