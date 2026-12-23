package com.phegon.PhegonAirline.enums;

public enum City {

    LAGOS(Country.NIGERIA),
    ABUJA(Country.NIGERIA),

    MIAMI(Country.USA),
    DALLAS(Country.USA),

    LONDON(Country.UK),
    MANCHESTER(Country.UK);

    private final Country country;

    City(Country country) {
        this.country = country;
    }
}
