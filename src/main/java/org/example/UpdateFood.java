package org.example;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.TreeMap;

public class UpdateFood {
    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div = new Data_Input_Validation();
    protected Data_Read_Write drw;


    public UpdateFood(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void edit_Food() throws CountryNotFoundException {
        String countryCode = div.get_country_code(countriesMap);
        String date = div.get_date();
        String marketId = div.get_market_id();
        String commodity = div.get_commodity();
        int edit_index = -1;
        while ((edit_index = div.search_food(foodMap, countryCode, date, marketId, commodity)) == -1) {
            System.out.println("Country Code, date , marketId, commodity could not found to edit !!!");
            countryCode = div.get_country_code(countriesMap);
            date = div.get_date();
            marketId = div.get_market_id();
            commodity = div.get_commodity();

        }
        System.out.println("Name is found to edit ");
        String new_countryCode = div.get_country_code(countriesMap);
        String new_date = div.get_date();
        String new_marketId = div.get_market_id();
        String new_commodity = div.get_commodity();
//        food map ma pr yin new Countries()
        if(foodMap.get(new_countryCode) != null){
            while ((div.search_food_for_edit(foodMap, new_countryCode, new_date, new_marketId, new_commodity, edit_index)) > -1) {
                System.out.println("Country Code, date , marketId, commodity Must be Unique !!!");
                new_countryCode = div.get_country_code(countriesMap);
                new_date = div.get_date();
                new_marketId = div.get_market_id();
                new_commodity = div.get_commodity();
            }
        }







        String unit = div.get_unit();
        String currency = div.get_currency();
        double price = Double.parseDouble(div.get_price());
        double usdPrice = Double.parseDouble(div.get_usd_price());

        foodMap.get(countryCode).remove(edit_index);


        if (foodMap.get(new_countryCode) != null) {
            foodMap.get(new_countryCode).add(new FoodPricesGlobal(new_countryCode, new_date, new_marketId, new_commodity, unit, currency, price, usdPrice));
        } else {
            LinkedList<FoodPricesGlobal> nameList = new LinkedList<>();
            nameList.add(new FoodPricesGlobal(new_countryCode, new_date, new_marketId, new_commodity, unit, currency, price, usdPrice
            ));
            foodMap.put(countryCode, nameList);

        }




        foodMap.get(countryCode).sort(Comparator.comparing(FoodPricesGlobal::getDate).thenComparing(FoodPricesGlobal::getMarket_id)
                .thenComparing(FoodPricesGlobal::getCommodity));





        drw.write_food(foodMap, "data/wfp-food-prices-global.csv");

        System.out.println("Successfully Update");
    }
}
