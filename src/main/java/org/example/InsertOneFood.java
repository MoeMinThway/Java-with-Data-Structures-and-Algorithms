package org.example;

import java.util.*;

public class InsertOneFood {
    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div = new Data_Input_Validation();
    protected Data_Read_Write drw;

    public InsertOneFood(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void add_Food() throws CountryNotFoundException {
        String countryCode = div.get_country_code(countriesMap);
        String date = div.get_date();
        String marketId = div.get_market_id();
        String commodity = div.get_commodity();

        Runtime runtime = Runtime.getRuntime();

        long start =System.currentTimeMillis();
        long beforeMemory = runtime.totalMemory() - runtime.freeMemory();

        if (foodMap.get(countryCode) != null) {
            while (div.search_food(foodMap, countryCode, date, marketId, commodity) > -1) {
                System.out.println("Country Code, date , marketId, commodity Must be Unique !!!");
                countryCode = div.get_country_code(countriesMap);
                date = div.get_date();
                marketId = div.get_market_id();
                commodity = div.get_commodity();

            }
        }
        long afterMemory = runtime.totalMemory() - runtime.freeMemory();
        long memory = afterMemory - beforeMemory;

        System.out.println("Memory Usage of Searching One Food: " + memory + " bytes");
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Time Complexity of Searching One Food : " + time + " ms");

        String unit = div.get_unit();
        String currency = div.get_currency();
        double price = Double.parseDouble(div.get_price());
        double usdPrice = Double.parseDouble(div.get_usd_price());

        if (foodMap.get(countryCode) != null) {
            foodMap.get(countryCode).add(
                    new FoodPricesGlobal(countryCode, date, marketId, commodity, unit, currency, price, usdPrice));
        } else {
            LinkedList<FoodPricesGlobal> nameList = new LinkedList<>();
            nameList.add(new FoodPricesGlobal(countryCode, date, marketId, commodity, unit, currency, price, usdPrice
            ));
            foodMap.put(countryCode, nameList);

        }


        long startSort =System.currentTimeMillis();
        long beforeMemorySort = runtime.totalMemory() - runtime.freeMemory();

        foodMap.get(countryCode).sort(Comparator.comparing(FoodPricesGlobal::getDate)
                .thenComparing(FoodPricesGlobal::getMarket_id).thenComparing(FoodPricesGlobal::getCommodity));


        long afterMemorySort = runtime.totalMemory() - runtime.freeMemory();
        long memorySort = afterMemorySort - beforeMemorySort;
        System.out.println("Memory Usage of Sorting One Food: " + memorySort + " bytes");
        long endSort = System.currentTimeMillis();
        long timeSort = endSort - startSort;
        System.out.println("Time Complexity of Sorting One Food : " + timeSort + " ms");

        drw.write_food(foodMap, "data/wfp-food-prices-global.csv");

        System.out.println("Successfully Inserted One Food");
    }
}
