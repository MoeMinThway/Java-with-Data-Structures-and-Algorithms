package org.example;

import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;

import java.io.IOException;
import java.util.*;

public class ReportListAllFoodsInCountryMarkets  {
    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap;
    protected TreeMap<String, Countries> countriesMap;
    protected TreeMap<String, MarketGlobal> marketsMap;
    protected Data_Input_Validation div;
    protected Data_Read_Write drw;

    public ReportListAllFoodsInCountryMarkets(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, TreeMap<String, Countries> countriesMap, TreeMap<String, MarketGlobal> marketsMap, Data_Input_Validation div, Data_Read_Write drw) throws IOException {
        this.foodMap = foodMap;
        this.countriesMap = countriesMap;
        this.marketsMap = marketsMap;
        this.div = div;
        this.drw = drw;
    }

    public  void reportListAllFoodsInCountryMarkets() throws CountryNotFoundException {
        String country_code = null;

            country_code = div.get_country_code(countriesMap);


        TreeMap<String , LinkedList<FoodPricesGlobal>> searchMap =  div.search_country_code(foodMap,country_code);
        while (div.checkEmptyTree(searchMap)) {
            System.out.println("There is no data for " + country_code);
            country_code = div.get_country_code(countriesMap);
        }
        Set<String> avaFood = new HashSet<>();
        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> fp : searchMap.entrySet()) {

            for (FoodPricesGlobal f : fp.getValue()) {
//                System.out.println(f);
                avaFood.add(f.getCommodity());

            }
        }
        AsciiTable at = new AsciiTable();
        //by create
        System.out.println("Report Average Price For Food In Country");
        at.addRule();
        at.addRow(new Object[]{"No","Type of Food"})
                .setTextAlignment(TextAlignment.CENTER);
        at.addRule();
        int no = 1;
//
        for (String me : avaFood) {

            at.addRow(new Object[]
                    {
                            no,
                            me

                    }
            );
            no++;


        }
        at.addRule();


        System.out.println(at.render());



    }
}
