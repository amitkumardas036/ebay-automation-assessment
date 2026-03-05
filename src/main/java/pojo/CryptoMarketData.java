package pojo;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CryptoMarketData {

    private MarketData market_data;
    private Links links;

    public MarketData getMarket_data() { return market_data; }
    public void setMarket_data(MarketData market_data) { this.market_data = market_data; }

    public Links getLinks() { return links; }
    public void setLinks(Links links) { this.links = links; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MarketData {
        private Map<String, Double> current_price;
        private Map<String, Double> market_cap;
        private Map<String, Double> total_volume;
        private Double price_change_percentage_24h;

        public Map<String, Double> getCurrent_price() { return current_price; }
        public void setCurrent_price(Map<String, Double> current_price) { this.current_price = current_price; }

        public Map<String, Double> getMarket_cap() { return market_cap; }
        public void setMarket_cap(Map<String, Double> market_cap) { this.market_cap = market_cap; }

        public Map<String, Double> getTotal_volume() { return total_volume; }
        public void setTotal_volume(Map<String, Double> total_volume) { this.total_volume = total_volume; }

        public Double getPrice_change_percentage_24h() { return price_change_percentage_24h; }
        public void setPrice_change_percentage_24h(Double price_change_percentage_24h) { this.price_change_percentage_24h = price_change_percentage_24h; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Links {
        private String[] homepage;

        public String[] getHomepage() { return homepage; }
        public void setHomepage(String[] homepage) { this.homepage = homepage; }
    }
}