package org.example;

import java.io.IOException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.TreeMap;

public class DeleteOneFood {

    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap ;
    protected TreeMap<String, Countries> countriesMap ;
    protected TreeMap<String, MarketGlobal> marketsMap ;
    protected Data_Input_Validation div = new Data_Input_Validation();
    protected Data_Read_Write drw ;

    public DeleteOneFood(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void delete_food() throws CountryNotFoundException {
        String countryCode = div.get_country_code(countriesMap);
        String date  = div.get_date();
        String marketId = div.get_market_id();
        String commodity = div.get_commodity();


        int delete_index = -1;
        while ((delete_index = div.search_food(foodMap, countryCode,date, marketId, commodity)) == -1) {
            System.out.println("Country Code,Date , marketId, commodity cound not found to delete !!!");
            countryCode = div.get_country_code(countriesMap);
            date  = div.get_date();
            marketId = div.get_market_id();
            commodity = div.get_commodity();
        }

        foodMap.get(countryCode).remove(delete_index);
        foodMap.get(countryCode).sort(Comparator.comparing(FoodPricesGlobal::getDate)
                .thenComparing(FoodPricesGlobal::getMarket_id).thenComparing(FoodPricesGlobal::getCommodity));


        drw.write_food(foodMap, "data/wfp-food-prices-global.csv");
        System.out.println("Delete Successfully");
    }
}
