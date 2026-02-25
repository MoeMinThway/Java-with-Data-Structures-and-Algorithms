package org.example;

public class MarketGlobal {
    String  market_id,market_name,country_code;

    public MarketGlobal(String market_id, String market_name, String country_code) {
        this.market_id = market_id;
        this.market_name = market_name;
        this.country_code = country_code;
    }

    @Override
    public String toString() {
        return "MarketGlobal{" +
                "market_id='" + market_id + '\'' +
                ", market_name='" + market_name + '\'' +
                ", country_code='" + country_code + '\'' +
                '}';
    }

    public String getMarket_id() {
        return market_id;
    }

    public void setMarket_id(String market_id) {
        this.market_id = market_id;
    }

    public String getMarket_name() {
        return market_name;
    }

    public void setMarket_name(String market_name) {
        this.market_name = market_name;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }
}
