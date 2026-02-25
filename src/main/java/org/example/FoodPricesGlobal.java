package org.example;

public class FoodPricesGlobal {

    private String country_code, date, market_id, commodity, unit, currency;
    private double price, usd_price;

    public FoodPricesGlobal(String country_code, String date, String market_id, String commodity, String unit, String currency, double price, double usd_price) {
        this.country_code = country_code;
        this.date = date;
        this.market_id = market_id;
        this.commodity = commodity;
        this.unit = unit;
        this.currency = currency;
        this.price = price;
        this.usd_price = usd_price;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    @Override
    public String toString() {
        return "FoodPricesGlobal{" +
                "country_code='" + country_code + '\'' +
                ", date='" + date + '\'' +
                ", market_id='" + market_id + '\'' +
                ", commodity='" + commodity + '\'' +
                ", unit='" + unit + '\'' +
                ", currency='" + currency + '\'' +
                ", price=" + price +
                ", usd_price=" + usd_price +
                '}';
    }


    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMarket_id() {
        return market_id;
    }

    public void setMarket_id(String market_id) {
        this.market_id = market_id;
    }

    public String getCommodity() {
        return commodity;
    }

    public void setCommodity(String commodity) {
        this.commodity = commodity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getUsd_price() {
        return usd_price;
    }

    public void setUsd_price(double usd_price) {
        this.usd_price = usd_price;
    }
}
