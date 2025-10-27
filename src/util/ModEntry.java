package util;

import java.math.BigDecimal;

import org.json.JSONObject;

public class ModEntry implements Entry {

  private String name;
  private int rank;
  private BigDecimal avgPrice;
  private int volume;
  private String dateTime;
  private BigDecimal median;
  private BigDecimal movingAvg;
  private String id;

  public ModEntry() {
    this.name = "";
    this.rank = 0;
    this.avgPrice = new BigDecimal(0.0);
    this.volume = 0;
    this.dateTime = "";
    this.median = new BigDecimal(0.0);
    this.movingAvg = new BigDecimal(0.0);
    this.id = "";
  }
  
  public ModEntry(String name, int rank, BigDecimal avgPrice, int volume, String dateTime, BigDecimal median, BigDecimal movingAvg, String id) {
    this.name = name;
    this.rank = rank;
    this.avgPrice = avgPrice;
    this.volume = volume;
    this.dateTime = dateTime;
    this.median = median;
    this.movingAvg = movingAvg;
    this.id = id;
  }
  
  public ModEntry(String name, JSONObject json) {
    this.name = name;
    this.rank = (int) json.query("/mod_rank");
    this.volume = (int) json.query("/volume");
    this.dateTime = (String) json.query("/datetime");
    this.id = (String) json.query("/id");
   
    //These values are either Integers or BigDecimals, so ClassCasting isn't always successful. 
    //Thus, each of these catches a possible ClassCastException and just creates a new BigDecimal 
    //from the given query Result
    
    try {
      this.avgPrice = (BigDecimal) json.query("/avg_price");
    } catch (ClassCastException e) {
      this.avgPrice = new BigDecimal("" + json.query("/avg_price"));
    }    
    try {
      this.median = (BigDecimal) json.query("/median");
    } catch (ClassCastException e) {
      this.median = new BigDecimal("" + json.query("/median"));
    }
    try {
      this.movingAvg = (BigDecimal) json.query("/moving_avg");
    } catch (ClassCastException e) {
      this.movingAvg = new BigDecimal("" + json.query("/moving_avg"));
    }
  }
  
  // Getter and Setter for name
  public String getName() {
      return name;
  }

  public void setName(String name) {
      this.name = name;
  }

  // Getter and Setter for rank
  public int getRank() {
      return rank;
  }

  public void setRank(int rank) {
      this.rank = rank;
  }

  // Getter and Setter for avgPrice
  public BigDecimal getAvgPrice() {
      return avgPrice;
  }

  public void setAvgPrice(BigDecimal avgPrice) {
      this.avgPrice = avgPrice;
  }

  // Getter and Setter for volume
  public int getVolume() {
      return volume;
  }

  public void setVolume(int volume) {
      this.volume = volume;
  }

  // Getter and Setter for dateTime
  public String getDateTime() {
      return dateTime;
  }

  public void setDateTime(String dateTime) {
      this.dateTime = dateTime;
  }

  // Getter and Setter for median
  public BigDecimal getMedian() {
      return median;
  }

  public void setMedian(BigDecimal median) {
      this.median = median;
  }

  // Getter and Setter for movingAvg
  public BigDecimal getMovingAvg() {
      return movingAvg;
  }

  public void setMovingAvg(BigDecimal movingAvg) {
      this.movingAvg = movingAvg;
  }

  // Getter and Setter for id
  public String getId() {
      return id;
  }

  public void setId(String id) {
      this.id = id;
  }
  
  public String toString() {
    String res = "{ ";
    res = res.concat("Name: " + name + System.lineSeparator());
    res = res.concat("Rank: " + rank + System.lineSeparator());
    res = res.concat("avgPrice: " + avgPrice + System.lineSeparator());
    res = res.concat("Volume: " + volume + System.lineSeparator());
    res = res.concat("dateTime: " + dateTime + System.lineSeparator());
    res = res.concat("Median: " + median + System.lineSeparator());
    res = res.concat("MovingAvg: " + movingAvg + System.lineSeparator());
    res = res.concat("ID: " + id);
    
    return res.concat(" }");
  }

  @Override
  public String toShortString() {
    String res = "{MOD: ";
    res = res.concat("Name: " + name + "("+ rank + ")" + ", movAvg: " + movingAvg + ", volume: " + volume + ", date: " 
        + dateTime.substring(0, dateTime.indexOf("T")) + "}");
    return res;
  }
}
