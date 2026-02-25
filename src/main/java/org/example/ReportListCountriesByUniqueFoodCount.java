package org.example;

import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;

import java.io.PrintWriter;
import java.util.*;

public class ReportListCountriesByUniqueFoodCount {

    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div;
    protected Data_Read_Write drw;

    public ReportListCountriesByUniqueFoodCount(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }
    public  void reportListCountriesByUniqueFoodCount(){

        TreeMap<String , Integer> count = new TreeMap<>();
        for(Map.Entry<String, LinkedList<FoodPricesGlobal>> entry : foodMap.entrySet()){

            HashSet<String> foodList = new HashSet<>() ;
            for (FoodPricesGlobal food : entry.getValue()){
                foodList.add(food.getCommodity());
            }

             count.put(entry.getKey(),foodList.size());

        }
//        for(Map.Entry<String, Integer> entry :  count.entrySet()){
//            System.out.println(entry.getKey());
//            System.out.println(entry.getValue());
//        }

        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(count.entrySet());

        // Sort by food count (descending), then by country code (ascending) if needed
        sortedList.sort((e1, e2) -> {
            int cmp = Integer.compare(e2.getValue(), e1.getValue()); // food count desc

            return cmp;
        });

        AsciiTable at = new AsciiTable();
        //by create
        System.out.println("Report List Countries By Unique Food Count (Descending)");
        at.addRule();
        at.addRow(new Object[]{"Number", "Country Code","Country Name", "Food count"})
                .setTextAlignment(TextAlignment.CENTER);
        at.addRule();
        int no = 1;
//                        countrycode    market_id  count
        for (Map.Entry<String, Integer> me : sortedList) {

                at.addRow(new Object[]
                        {
                                no,
                                me.getKey(),
                                countriesMap.get(me.getKey()).getCountry_name(),
                              me.getValue()
                        }
                );
                no++;


        }
        at.addRule();


        System.out.println(at.render());

        try (PrintWriter writer = new PrintWriter("ReportListCountriesByUniqueFoodCount" +".csv")) {
            writer.println("Country_Code,Country_Name,market_count,food_count");

            for (Map.Entry<String, Integer> me : sortedList) {

                writer.printf("%s,%s,%s,%s\n",

                        no,
                        me.getKey(),
                        countriesMap.get(me.getKey()).getCountry_name(),
                        me.getValue()
                );


            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}