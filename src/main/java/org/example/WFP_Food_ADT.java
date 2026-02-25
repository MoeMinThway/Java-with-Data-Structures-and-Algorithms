package org.example;

import java.io.IOException;

public interface WFP_Food_ADT {
    void insertOneFood() throws CountryNotFoundException;
    void addFoodByYear() throws IOException;
    void updateFood();
    void  deleteFood() throws CountryNotFoundException;
    void  reportMarketAndFoodCountsByCountryForYear();
    void  reportListAllFoodsInCountryMarkets();
    void reportAveragePriceForFoodInCountry() throws CountryNotFoundException;
    void  reportListCountriesByUniqueFoodCount();
}
