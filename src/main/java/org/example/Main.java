package org.example;


import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main implements WFP_Food_ADT{
    public class Main implements WFP_Food_ADT{

    protected TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap = new TreeMap<>();
    protected TreeMap<String, Countries> countriesMap = new TreeMap<>();
    protected TreeMap<String, MarketGlobal> marketsMap = new TreeMap<>();
    protected Data_Input_Validation div = new Data_Input_Validation();
    protected Data_Read_Write drw = new Data_Read_Write();

    public Main() throws IOException  {
        foodMap = drw.read_Food_Prices("data/wfp-food-prices-global.csv");
//        System.out.println(foodMap.size());

        countriesMap = drw.read_countries("data/countries-iso3.csv");
//        System.out.println(countriesMap.size());

            marketsMap = drw.read_markets("data/wfp-markets-global.csv");
//            System.out.println(marketsMap.size());


//            int totalRows = 0;
//            List<LinkedList<FoodPricesGlobal>> lists = new ArrayList<>(foodMap.values());
//
//            for (int i = 0; i < lists.size(); i++) {
//                totalRows += lists.get(i).size();
//        }
//
//        System.out.println("Total Food rows: " + totalRows);

    }

    public static void main(String[] args) throws IOException, CountryNotFoundException {
        Main m = new Main();
        m.display_menu();
    }


    private void menu() {
        System.out.println("==========================");
        System.out.println("WELCOME TO WFP FOOD PRICES PROGRAM");
        System.out.println("==========================");


        System.out.println("[1] Insert a new food price record");
        System.out.println("[2] Add the WFP Food Prices 2025");
        System.out.println("[3] Update existing food price data");
        System.out.println("[4] Delete existing food price data");
        System.out.println("[5] Reporting Market And Food Counts By Country For Year");
        System.out.println("[6] Reporting List All Foods In Country Markets");
        System.out.println("[7] Reporting Yearly Average Food Prices With Trends");
        System.out.println("[8] Reporting List Countries By Unique Food Count");
        System.out.println("[9] Exit program");
        System.out.println("==========================");
        System.out.print("Enter menu number between [1] to [9] : ");
    }

    private void display_menu() throws IOException, CountryNotFoundException {
        menu();
        String menuNo = div.get_Menu();
        switch (menuNo) {
            case "1": {

                insertOneFood();
                break;

            }
            case "2": {
                addFoodByYear();
                break;

            }
            case "3":
                updateFood();
                break;


            case "4":
                deleteFood();
                break;


            case "5":
                reportMarketAndFoodCountsByCountryForYear();
                break;


            case "6":
                reportListAllFoodsInCountryMarkets();
                break;


            case "7":
                reportAveragePriceForFoodInCountry();
//
                break;

            case "8":
                reportListCountriesByUniqueFoodCount();

                break;
            case "9":
//                System.out.println("EXIT");

                if (div.get_Confirm().equalsIgnoreCase("y")) {
                    System.out.println("Thank you👋");
                    System.exit(0);

                }
                break;


        }
        display_menu();


    }

    @Override
    public void insertOneFood() throws CountryNotFoundException {
        Runtime runtime = Runtime.getRuntime();

        long start =System.currentTimeMillis();
        new InsertOneFood(foodMap, countriesMap, marketsMap, div, drw).add_Food();

        long memory = runtime.totalMemory() - runtime.freeMemory();


        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Memory Usage of Insert of One Food: " + memory + " bytes");
        System.out.println("Time Complexity of Insert One Food : " + time + " ms");
    }

    @Override
    public void addFoodByYear() throws IOException {
        new AddFoodByYear(foodMap, countriesMap, marketsMap, div, drw).add_Food_By_Year();
    }

    @Override
    public void updateFood() {
        try {
            new UpdateFood(foodMap, countriesMap, marketsMap, div, drw).edit_Food();
        } catch (CountryNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void deleteFood() throws CountryNotFoundException {
        long start =System.currentTimeMillis();
        new DeleteOneFood(foodMap, countriesMap, marketsMap, div, drw).delete_food();
        Runtime runtime = Runtime.getRuntime();
        long memory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memory Usage of Delete of One Food: " + memory + " bytes");
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Time Complexity of Delete One Food : " + time + " ms");

    }

    @Override
    public void reportMarketAndFoodCountsByCountryForYear() {
        new ReportMarketAndFoodCountsByCountryForYear(foodMap, countriesMap, marketsMap, div, drw).report_market_food_count_by_country();
    }

    @Override
    public void reportListAllFoodsInCountryMarkets()  {
        try {
            new ReportListAllFoodsInCountryMarkets(foodMap, countriesMap, marketsMap, div, drw).reportListAllFoodsInCountryMarkets();
        } catch (CountryNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void reportAveragePriceForFoodInCountry() throws CountryNotFoundException {
        new ReportAveragePriceForFoodInCountry(foodMap, countriesMap, marketsMap, div, drw).reportAveragePriceForFoodInCountry();
    }

    @Override
    public void reportListCountriesByUniqueFoodCount() {
        new ReportListCountriesByUniqueFoodCount(foodMap, countriesMap, marketsMap, div, drw).reportListCountriesByUniqueFoodCount();
    }
}