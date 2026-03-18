package com.a24100280.listcity;
public class City implements Comparable<City> {

    /** The name of the city */
    private String city;

    /** The province the city belongs to */
    private String province;

    /**
     * Constructor to create a City object.
     * @param city The name of the city
     * @param province The province the city is in
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return city name as String
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     * @return province name as String
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares cities alphabetically by name.
     * @param other the other city to compare
     * @return negative, zero, or positive integer
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks equality based on city name and province.
     * @param o the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return this.city.equals(other.getCityName()) &&
                this.province.equals(other.getProvinceName());
    }

    /**
     * Returns hash code for this City.
     * @return hash code integer
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}