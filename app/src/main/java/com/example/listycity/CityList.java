package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 * */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This is function takes in a city and returns whether the city is the city list
     * @param city The city in question
     * @return Returns a boolean value whether the city is in the list
     * */
    public boolean hasCity(City city) {
        for (City c: cities) {
            if (c.equals(city)) return true;
        }

        return false;
    }

    /**
     * This function takes in a city to delete from the city list
     * @param city This is the city to be deleted from the city list
     * @throws IllegalArgumentException Throws an exception if the city doesn't exist in the list
     * */
    public void deleteCity(City city) throws IllegalArgumentException {
        if (!this.hasCity(city))
        {
            throw new IllegalArgumentException("City not in List");
        }

        cities.remove(city);
    }

    /**
     * This function returns the number of cities we have in the list
     * @return The current size of the city list
     * */
    public int countCities() {
        return cities.size();
    }
;}
