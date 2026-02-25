package org.example;

import java.io.*;
import java.util.LinkedList;
import java.util.TreeMap;

public class Data_Read_Write {

    public TreeMap<String, LinkedList<FoodPricesGlobal>> read_Food_Prices(String filePath)
       throws IOException   {


        TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap = new TreeMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (foodMap.containsKey(data[0])) {
                    foodMap.get(data[0]).add(new FoodPricesGlobal(data[0], data[1], data[2],
                            data[3], data[4], data[5], Double.parseDouble(data[6]), Double.parseDouble(data[7])
                    ));
                } else {
                    LinkedList<FoodPricesGlobal> foodList = new LinkedList<>();
                    foodList.add(new FoodPricesGlobal(data[0], data[1], data[2],
                            data[3], data[4], data[5], Double.parseDouble(data[6]), Double.parseDouble(data[7])
                    ));
                    foodMap.put(data[0], foodList);
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return foodMap;
    }

    public int write_food(TreeMap<String, LinkedList<FoodPricesGlobal>> foodsMap, String filePath)  {

        int count = 0;

        try {
//            String country_code,date,market_id,commodity,unit,currency;
//            double price,usd_price;
            PrintWriter pw = new PrintWriter(new FileWriter(filePath, false));
            pw.println("country_code,date,market_id,commodity,unit,currency,price,usd_price");
            count++;
            for (LinkedList<FoodPricesGlobal> nameList : foodsMap.values()) {
                for (FoodPricesGlobal food : nameList) {
                    pw.println(
                            food.getCountry_code() + "," + food.getDate() + "," + food.getMarket_id()
                                    + "," + food.getCommodity() + "," + food.getUnit() + "," + food.getCurrency()
                                    + "," + food.getPrice() + "," + food.getUsd_price()

                    );
                }
            }
            pw.close();

//            System.out.println("Successfully write data amount of : " + count);


        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }


    public TreeMap<String, Countries> read_countries(String filePath) {

        TreeMap<String, Countries> countriesMap = new TreeMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                countriesMap.put(data[0], new Countries(data[0], data[1]));

            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return countriesMap;
    }
    public TreeMap<String,MarketGlobal> read_markets(String filePath) {

        TreeMap<String, MarketGlobal> marketMap = new TreeMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                marketMap.put(data[0], new MarketGlobal(data[0], data[1],data[2]));
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return marketMap;
    }


}
