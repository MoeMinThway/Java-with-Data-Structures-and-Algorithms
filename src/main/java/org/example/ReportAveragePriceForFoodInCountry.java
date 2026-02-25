package org.example;

import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class ReportAveragePriceForFoodInCountry {
    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div;
    protected Data_Read_Write drw;

    public ReportAveragePriceForFoodInCountry(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public void reportAveragePriceForFoodInCountry() throws CountryNotFoundException {
        String countryCode = div.get_country_code(countriesMap);
        String commodity = div.get_commodity();


        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = div.search_food_by_year(foodMap, countryCode, commodity);
        while (div.checkEmptyTree(searchMap)) {
            System.out.println(countryCode+" and " + commodity + " is not exist!");
            countryCode = div.get_country_code(countriesMap);
             commodity = div.get_commodity();
            searchMap = div.search_food_by_year(foodMap, countryCode, commodity);

        }


        TreeMap<String, List<FoodPricesGlobal>> makeMarketID = new TreeMap<>();
        TreeMap<String, TreeMap<String, Double>> nameCountMap = new TreeMap<>();

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> fMap : searchMap.entrySet()) {


            for (FoodPricesGlobal food : fMap.getValue()) {

                makeMarketID.computeIfAbsent(food.getMarket_id(), k -> new ArrayList<>()).add(food);


//                System.out.println(food);

            }
        }


        for (Map.Entry<String, List<FoodPricesGlobal>> fMap : makeMarketID.entrySet()) {

//            System.out.println(fMap.getKey()); // market id uniqure
//            System.out.println("=============" + fMap.getValue());
//            System.out.println(list);
            double price = 0;
            double usdPrice = 0;
            for (FoodPricesGlobal food : fMap.getValue()) {
                price += food.getPrice();
                usdPrice += food.getUsd_price();
            }
            int marketCount = fMap.getValue().size();

            double averagePrice = new BigDecimal(price / marketCount)
                    .setScale(0, RoundingMode.HALF_UP)
                    .doubleValue();

            double averageUsdPrice = new BigDecimal(usdPrice / marketCount)
                    .setScale(6, RoundingMode.HALF_UP)
                    .doubleValue();



            TreeMap<String, Double> countMap = new TreeMap<>();
            countMap.put("price_average", averagePrice);
            countMap.put("usd_price_average", averageUsdPrice);
            nameCountMap.put(fMap.getKey(), countMap);
        }


        AsciiTable at = new AsciiTable();
        //by create

            System.out.println("Report Average Price For Food In Country ");
            at.addRule();
            at.addRow(new Object[]{
                            "Number", "Market ID",
                            "Average Local Price", "Average USD Price"})
                    .setTextAlignment(TextAlignment.CENTER);
            at.addRule();
            int no = 1;
//                        countrycode    Food   count
            for (Map.Entry<String, TreeMap<String, Double>> me : nameCountMap.entrySet()) {


                at.addRow(new Object[]
                        {
                                no,

                                marketsMap.get(me.getKey()).getMarket_id(),
                                me.getValue().get("price_average"), me.getValue().get("usd_price_average")
                        }
                );
                no++;


            }


            at.addRule();

            System.out.println(at.render());
        }





}
