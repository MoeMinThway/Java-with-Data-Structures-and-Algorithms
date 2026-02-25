package org.example;


import java.io.File;
import java.util.*;

public class Data_Input_Validation {
    protected Scanner sc = new Scanner(System.in);

    protected String get_Menu() {
        String menuNo = sc.nextLine();
        if (!menuNo.matches("[1-9]")) {
            System.out.println("Enter only number between 1 to 9 !!!.");
            System.out.print("Enter menu number between [1] to [9] : ");
            menuNo = get_Menu();
        }
        return menuNo;
    }

    protected String get_Confirm() {
        System.out.print("Are you sure to exit ? [Y] or [N] : ");
        String confirm = sc.nextLine();
        if (!confirm.matches("[yYnN]")) {
            System.out.println("Enter only y or n");
            confirm = get_Confirm();
        }
        return confirm;
    }

//
//    protected String get_country_code(TreeMap<String, Countries> countriesMap) {
//        System.out.print("Enter the country code : ");
//        String countryCode = sc.nextLine();
//
//        if (!countriesMap.containsKey(countryCode)) {
//            System.out.println("Country is not exist !!!.");
//            countryCode = get_country_code(countriesMap);
//        }
//        return countryCode;
//    }
    protected String get_country_code(TreeMap<String, Countries> countriesMap) throws CountryNotFoundException {
        System.out.print("Enter the country code : ");
        String countryCode = sc.nextLine();

            try {
                if (!countriesMap.containsKey(countryCode)) {
                    throw new CountryNotFoundException("Country code '" + countryCode + "' does not exist!");

                }
            }catch (CountryNotFoundException e){
                System.out.println(e.getMessage());
                countryCode = get_country_code(countriesMap);
            }
                return countryCode;
    }


    protected String get_date() {
        System.out.print("Enter Date YYYY-MM-DD :  ");
        String year = sc.nextLine();

        if (!year.matches("[1-9][0-9]{3}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])")) {
            System.out.println("Enter Year like (1990-01-15) !!!  ");
            year = get_date();

        }

        return year;
    }

    protected String get_market_id() {
        System.out.print("Enter Market ID:  ");
        String marketId = sc.nextLine();

        if (!marketId.matches("[0-9]{1,10}")) {
            System.out.println("Enter Market ID must be at least one number !!!  ");
            marketId = get_market_id();

        }

        return marketId;
    }

//    protected String get_commodity() {
//
//        while (true) {
//            System.out.print("Enter Commodity: ");
//            String commodity = sc.nextLine();
//            boolean isValid = !(commodity == null || commodity.isEmpty() ||  Character.isLowerCase(commodity.charAt(0)));
//            if(isValid) {
//                if(commodity.matches("^[A-Z][A-Za-z0-9 ()/-]*$")){
//                   return commodity;
//
//                }else{
//                    System.out.println("Invalid Commodity !!!");
//                }
//
//            }else{
//                System.out.println("Enter Commodity starting with Capital and no spacing at least 2 letter !!!");
//            }
//        }
//
//
//    }
private void validateCommodity(String commodity) throws InvalidCommodityException {
    if (commodity == null || commodity.isEmpty() || commodity.length() < 2) {
        throw new InvalidCommodityException("Commodity must be at least 2 characters long.");
    }

    if (!Character.isUpperCase(commodity.charAt(0))) {
        throw new InvalidCommodityException("Commodity must start with a capital letter.");
    }

    if (!commodity.matches("^[A-Z][A-Za-z0-9 ()/-]*$")) {
        throw new InvalidCommodityException("Commodity contains invalid characters. Only letters, numbers, space, (), /, - are allowed.");
    }
}

    protected String get_commodity() {
    while (true) {
        try {
            System.out.print("Enter Commodity: ");
            String commodity = sc.nextLine().trim();

            validateCommodity(commodity);

            return commodity;

        } catch (InvalidCommodityException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}


    protected String get_unit() {
        System.out.print("Enter Unit :   ");
        String unit = sc.nextLine();

        if (!unit.matches("[A-Z]{2}")) {

            System.out.println("Enter Unit at least 2 letter :");
            unit = get_unit();
        }
        return unit;
    }

//    protected String get_currency() {
//        System.out.print("Enter Currency :   ");
//        String currency = sc.nextLine();
//        if (!currency.matches("[A-Z]{3}")) {
//
//            System.out.println("Enter Currency at least 3 letter :");
//            currency = get_currency();
//        }
//        return currency;
//    }

    private void validateCurrency(String currency) throws InvalidCurrencyException {
        if (currency == null || !currency.matches("[A-Z]{3}")) {
            throw new InvalidCurrencyException("Currency must be exactly 3 uppercase letters (e.g., USD, EUR).");
        }
    }
    protected String get_currency() {
        while (true) {
            try {
                System.out.print("Enter Currency: ");
                String currency = sc.nextLine().trim();

                validateCurrency(currency); // Custom validation method

                return currency; // Return only if valid

            } catch (InvalidCurrencyException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }


    protected String get_price() {
        System.out.print("Enter Price :   ");
        String price = sc.nextLine();

        if (!price.matches("[0-9]{1,9}|[0-9]{1,9}.[0-9]{0,2}")) {
            System.out.println("Enter price only number");
            price = get_price();
        }
        return price;
    }

    protected String get_usd_price() {
        System.out.print("Enter USD Price :   ");
        String usd_price = sc.nextLine();

        if (!usd_price.matches("[0-9]{1,9}|[0-9]{1,9}.[0-9]{0,2}")) {

            System.out.println("Enter USD price only number");
            usd_price = get_usd_price();
        }
        return usd_price;
    }

    // Unique Identified Columns for a record: country_code, date, market_id, commodity)
    protected int search_food(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap,
                              String countryCode, String date, String marketID, String commodity) {

        Runtime runtime = Runtime.getRuntime();
        long start =System.currentTimeMillis();
        long beforeMemory = runtime.totalMemory() - runtime.freeMemory();

        int index = 0;

        for (FoodPricesGlobal f : foodMap.get(countryCode)) {
            if (f.getCountry_code().equals(countryCode) && f.getDate().equals(date)
                    && f.getMarket_id().equals(marketID) && f.getCommodity().equals(commodity)) {
                return index;
            }
            index++;
        }

        return -1;


    }

    protected String get_file_Path() {
        System.out.print("Enter File Path  : ");
        String filePath = sc.nextLine();

        File file = new File(filePath);
//        File file = new File("data/2024");


        if (!file.exists()) {
            System.out.print("File is not found!!! Enter file path again \n");
            filePath = get_file_Path();
        }

        return filePath;
    }


    protected TreeMap<String, LinkedList<FoodPricesGlobal>> search_food_by_year(
            TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String date) {
        String[] data = date.split("-");

        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = new TreeMap<>();

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : foodMap.entrySet()) {
            LinkedList<FoodPricesGlobal> tempList = new LinkedList<>();
            for (FoodPricesGlobal food : foodList.getValue()) {
                if (food.getDate().contains(data[0]) ) {
                    tempList.add(food);
                }
            }
            searchMap.put(foodList.getKey(), tempList);
        }
        return searchMap;
    }

    protected boolean checkEmptyTree(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap) {
        boolean empty = true;

        for (LinkedList<FoodPricesGlobal> foodList : foodMap.values()){
            if (!foodList.isEmpty())
            {
                empty =false;
                break;
            }
        }
        return empty;

    }


    public int search_food_for_edit(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String newCountryCode, String newDate, String newMarketId, String new_commodity, int editIndex) {
        int index = 0;



            for (FoodPricesGlobal food : foodMap.get(newCountryCode)) {
                if (food.getCountry_code().equals(newCountryCode) && food.getDate().equals(newDate)&& food.getMarket_id().equals(newMarketId) && food.getCommodity().equals(new_commodity)
                        && index != editIndex) {
                    return index;
                }
                index++;
            }


        return -1;
    }
    protected String get_year() {
        System.out.print("Enter Year:  ");
        String year = sc.nextLine();

        if (!year.matches("[1-9][0-9]{0,3}")) {
            System.out.println("Enter Year with number !!!  ");
            year = get_year();

        }

        return year;
    }


    public TreeMap<String, LinkedList<FoodPricesGlobal>> search_food_by_year(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String countryCode, String year, String commodity) {


        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = new TreeMap<>();

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : foodMap.entrySet()) {
            LinkedList<FoodPricesGlobal> tempList = new LinkedList<>();
            for (FoodPricesGlobal food : foodList.getValue()) {
                if (food.getCountry_code().equals(countryCode) && food.getCommodity().equals(commodity) && food.getDate().contains(year)){
                        tempList.add(food);

                }
            }
//            searchMap.put(foodList.getKey(), tempList);
            searchMap.put(foodList.getKey(), tempList);
        }
        return searchMap;

    }

    public TreeMap<String, LinkedList<FoodPricesGlobal>> search_food_by_year(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String countryCode, String commodity) {
        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = new TreeMap<>();

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : foodMap.entrySet()) {
            LinkedList<FoodPricesGlobal> tempList = new LinkedList<>();
            for (FoodPricesGlobal food : foodList.getValue()) {
                if (food.getCountry_code().equals(countryCode) && food.getCommodity().equals(commodity) ){
                    tempList.add(food);

                }
            }
//            searchMap.put(foodList.getKey(), tempList);
            searchMap.put(foodList.getKey(), tempList);
        }
        return searchMap;
    }

    public TreeMap<String, LinkedList<FoodPricesGlobal>> search_country_code(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String countryCode) {
        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = new TreeMap<>();

        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : foodMap.entrySet()) {
            LinkedList<FoodPricesGlobal> tempList = new LinkedList<>();
            for (FoodPricesGlobal food : foodList.getValue()) {
                if (food.getCountry_code().equals(countryCode) ){
                    tempList.add(food);

                }
            }
//            searchMap.put(foodList.getKey(), tempList);
            searchMap.put(foodList.getKey(), tempList);
        }
        return searchMap;

    }

//    public TreeMap<String, LinkedList<FoodPricesGlobal>> search_commodity_countryCode(TreeMap<String, LinkedList<FoodPricesGlobal>> foodMap, String commodity, String countryCode) {
//        TreeMap<String, LinkedList<FoodPricesGlobal>> searchMap = new TreeMap<>();
//
//        for (Map.Entry<String, LinkedList<FoodPricesGlobal>> foodList : foodMap.entrySet()) {
//            LinkedList<FoodPricesGlobal> tempList = new LinkedList<>();
//            for (FoodPricesGlobal food : foodList.getValue()) {
//                if (food.getCommodity().equals(commodity) && food.getCountry_code().equals(countryCode) ){
//                    tempList.add(food);
//
//                }
//            }
////            searchMap.put(foodList.getKey(), tempList);
//            searchMap.put(foodList.getKey(), tempList);
//        }
//        return searchMap;
//    }
}
