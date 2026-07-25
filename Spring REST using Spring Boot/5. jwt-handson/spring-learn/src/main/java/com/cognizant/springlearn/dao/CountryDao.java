package com.cognizant.springlearn.dao;

import com.cognizant.springlearn.model.Country;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CountryDao {

    public List<Country> getAllCountries() {

        return List.of(
                new Country("US", "United States"),
                new Country("DE", "Germany"),
                new Country("IN", "India"),
                new Country("JP", "Japan")
        );
    }
}