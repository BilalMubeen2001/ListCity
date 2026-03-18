package com.a24100280.listcity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps track of a list of City objects.
 * @author Your Name
 * @version 1.0
 */
public class CityList {

    /** Internal list that stores City objects */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city if it does not already exist.
     * @param city the city to add
     * @throws IllegalArgumentException if city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities.
     * @return sorted List of City objects
     */
    public List<City> getCities() {
        Collections.sort(cities);
        return cities;
    }

    /**
     * Checks whether a city exists in the list.
     * @param city the city to search for
     * @return true if found, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city if it exists.
     * @param city the city to remove
     * @throws IllegalArgumentException if city does not exist
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     * @return count of cities
     */
    public int countCities() {
        return cities.size();
    }
}