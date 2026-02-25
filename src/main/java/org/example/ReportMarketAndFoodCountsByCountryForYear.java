package org.example;

import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;

import java.io.PrintWriter;
import java.util.*;

public class ReportMarketAndFoodCountsByCountryForYear {

    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div;
    protected Data_Read_Write drw;

    public ReportMarketAndFoodCountsByCountryForYear(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void report_market_food_count_by_country () {

        String year = div.get_year();
//                countryCode
        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = div.search_food_by_year(foodMap, year);

        while (div.checkEmptyTree(searchMap)) {
            System.out.println("Name not found at " + year);
            year = div.get_year();
            searchMap = div.search_food_by_year(foodMap, year);
        }
        TreeMap<String, TreeMap<String, Integer>> nameCountMap = new TreeMap<>();



        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> me : searchMap.entrySet()) {
            // use sets to avoid duplicates
            Set<String> uniqueMarkets = new HashSet<>();
            Set<String> uniqueFoods = new HashSet<>();

            for (FoodPricesGlobal record : me.getValue()) {
                uniqueMarkets.add(record.getMarket_id());
                uniqueFoods.add(record.getCommodity());
            }

            TreeMap<String, Integer> countMap = new TreeMap<>();

            countMap.put("market_Count", uniqueMarkets.size());
            countMap.put("food_Count", uniqueFoods.size());

            nameCountMap.put(me.getKey(), countMap);
        }

        List<Map.Entry<String, TreeMap<String, Integer>>> sortedList = new ArrayList<>(nameCountMap.entrySet());
        sortedList.sort(Comparator.comparingInt(e -> e.getValue().get("food_Count")));
        Collections.reverse(sortedList);

        AsciiTable at = new AsciiTable();
        //by create
        System.out.println("Report Country Market Food Count by Year");
        at.addRule();
        at.addRow(new Object[]{"Number", "Country Code","Country Name", "market count","food count"})
                .setTextAlignment(TextAlignment.CENTER);
        at.addRule();
        int no = 1;
//                        countrycode    market_id  count
        for (Map.Entry<String, TreeMap<String, Integer>> me : sortedList) {

            if(me.getValue().get("market_Count") !=0 && me.getValue().get("food_Count") !=0) {
                at.addRow(new Object[]
                        {
                                no,
                                me.getKey(),
                                countriesMap.get(me.getKey()).getCountry_name(),
                                me.getValue().get("market_Count")
                                ,me.getValue().get("food_Count")
                        }
                );
                no++;
            }

        }
        at.addRule();


        System.out.println(at.render());

        try (PrintWriter writer = new PrintWriter("ReportCountryMarketFoodCountByYear" +"_" +year +".csv")) {
            writer.println("Country_Code,Country_Name,market_count,food_count");

            for (Map.Entry<String, TreeMap<String, Integer>> me : sortedList) {

                writer.printf("%s,%s,%s,%s\n",

                        me.getKey(),
                        countriesMap.get(me.getKey()).getCountry_name(),
                        me.getValue().get("market_Count")
                        ,me.getValue().get("food_Count")
                );


            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}


