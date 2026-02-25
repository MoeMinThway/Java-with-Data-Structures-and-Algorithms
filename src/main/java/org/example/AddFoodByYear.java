package org.example;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;

public class AddFoodByYear {

    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div = new Data_Input_Validation();
    protected Data_Read_Write drw;


    public AddFoodByYear(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void add_Food_By_Year() throws IOException {
        String filePath = div.get_file_Path();

        TreeMap<String, LinkedList<FoodPricesGlobal>> newFoodMap = drw.read_Food_Prices(filePath);


        String date = newFoodMap.get(newFoodMap.firstKey()).getFirst().getDate();


//        System.out.println("date: " + date);

        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = div.search_food_by_year(foodMap, date);

        while (!div.checkEmptyTree(searchMap)) {
            System.out.println("Date is already existed in data !!! ");

            filePath = div.get_file_Path();
            newFoodMap = drw.read_Food_Prices(filePath);


            date = newFoodMap.get(newFoodMap.firstKey()).getFirst().getDate();
            searchMap = div.search_food_by_year(foodMap, date);

        }

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : newFoodMap.entrySet()) {
            foodMap.get(foodList.getKey()).addAll(foodList.getValue());
        }


        drw.write_food(foodMap, "data/wfp-food-prices-global.csv");

        System.out.println("Successfully Inserted of "+ date.split("-")[0] + " in Data !!! ");
    }
}
