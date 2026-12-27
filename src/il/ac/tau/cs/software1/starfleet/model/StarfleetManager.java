package il.ac.tau.cs.software1.starfleet.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> copy= new ArrayList<>(fleet);
		Collections.sort(copy, (a, b) -> {
    	int result = Integer.compare(b.getFirePower(), a.getFirePower());
			if(result!=0){
				return result;
			}
			result = Integer.compare(b.getCommissionYear(), a.getCommissionYear());
			if(result!=0){
				return result;
			}
			return a.getName().compareTo(b.getName());

	});
	
		

		return copy.stream()
			.map(ship->ship.toString())
			.collect(Collectors.toList());
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		List<Spaceship> copy= new ArrayList<>(fleet);
		Map<String,Integer> result =new HashMap<>();
		for(Spaceship ship:copy){
			if(result.containsKey(ship.getClass().getSimpleName())){
				result.put(ship.getClass().getSimpleName(),result.get(ship.getClass().getSimpleName())+1);
			}
			else{
				result.put(ship.getClass().getSimpleName(),1);
			}
		}
		return result;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		List<Spaceship>copy =new ArrayList<>(fleet);
		int sum=0;
		for(Spaceship ship:copy){
			sum+= ship.getAnnualMaintenanceCost();
		}
		return sum;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		List<Spaceship> copy = new ArrayList<>(fleet);
		Set<String> weapon=new HashSet<>();
		for(Spaceship ship:copy){
			if(ship instanceof myBattleship){
				((myBattleship) ship).getWeapon().stream().forEach(w->weapon.add(w.getName()));
			}
		}
		return weapon;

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
		return ((float)sumOfAges) / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		List<Spaceship> copy = new ArrayList<>(fleet);
		Map<Officer,Spaceship> result=new HashMap<>();
		for(Spaceship ship:copy){
			ship.getCrewMembers().stream().filter(member->member instanceof Officer)
			.map(member->(Officer)member)
			.max((a,b)->a.getRank().compareTo(b.getRank()))
			.ifPresent(officer->result.put(officer, ship));
		}
		return result;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> counts = new HashMap<>();
		for (Spaceship ship : fleet) {
			for (CrewMember member : ship.getCrewMembers()) {
				if (member instanceof Officer) {
					OfficerRank rank = ((Officer) member).getRank();
					counts.put(rank, counts.getOrDefault(rank, 0) + 1);
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> result = new ArrayList<>(counts.entrySet());
		result.sort((a, b) -> {
			int comparison = Integer.compare(a.getValue(), b.getValue());
			return comparison != 0 ? comparison : a.getKey().compareTo(b.getKey());
		});
		return result;
	}

}
