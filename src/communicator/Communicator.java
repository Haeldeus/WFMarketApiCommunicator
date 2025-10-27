package communicator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.util.StringTokenizer;

import org.json.JSONArray;
import org.json.JSONObject;

import util.EntryList;
import util.ItemEntry;
import util.Lists;
import util.ModEntry;

/**
 * The Communicator to the market API.
 * @author Haeldeus
 * @version 0.1
 */
public class Communicator {
  
  private final String[] listSimaris = {"item companion_weapon_riven_mod_(veiled)"};
  
  public Communicator() {    
    try {
//      System.out.println(fillList(Lists.getHoldfasts()).toShortString());
//      System.out.println("---");
//      Thread.sleep(1000);
//      System.out.println(fillList(Lists.getOstron()).toShortString());
//      System.out.println("---");
//      Thread.sleep(1000);
//      System.out.println(fillList(Lists.getQuills()).toShortString());
//      System.out.println("---");
//      Thread.sleep(1000);
      System.out.println(fillList(Lists.getJadeArcanes()).toShortString());
      System.out.println("---");
      Thread.sleep(1000);
      System.out.println(fillList(Lists.getKahlMods()).toShortString());
      System.out.println("---");
      Thread.sleep(1000);
      System.out.println(fillList(Lists.getCorruptedMods()).toShortString());
    } catch (IOException e) {
      System.err.println("Error when parsing JSONS!");
      e.printStackTrace();
    } catch (NullPointerException e) {
      //Fires, when there was an Error while parsing the Modlist.
      return;
    } catch (InterruptedException e) {
      //In case the Sleep gets interrupted by any means
      e.printStackTrace();
      return;
    }
  }
  
  private EntryList fillList(String[] list) throws IOException {
    EntryList res = new EntryList();
    
    for (String s : list) {
      StringTokenizer st = new StringTokenizer(s, " ");
      String token = st.nextToken();
      switch (token) {
        case "mod":
         res.add(getMod(st.nextToken(), Integer.parseInt(st.nextToken())));
         break;
        case "item":
          res.add(getItem(st.nextToken()));
          break;
        default:
          System.err.println("Error in modlist: " + token + " is undefined!");
          return null;
      }
    }
    return res;
  }
  
  private ItemEntry getItem(String name) throws IOException {
    System.out.println("Adding item: " + name);
    String url = getJSON("https://api.warframe.market/v1/items/" + name + "/statistics");      
    JSONObject json = new JSONObject(url);
    JSONArray stats = (JSONArray) json.query("/payload/statistics_closed/90days");
    
    return new ItemEntry(name, (JSONObject) stats.get(stats.length() - 1));
    }
  
  private ModEntry getMod(String name, int maxRank) throws IOException {
    System.out.println("Adding mod: " + name);
    String url = getJSON("https://api.warframe.market/v1/items/" + name + "/statistics");      
    JSONObject json = new JSONObject(url);
    JSONArray stats = (JSONArray) json.query("/payload/statistics_closed/90days");
      
    return new ModEntry(name, getLatestMaxRank(stats, maxRank));
  }
  
  private JSONObject getLatestMaxRank(JSONArray array, int maxRank) {
    for (int i = array.length() - 1; i >= 0; i--) {
      JSONObject line = (JSONObject) array.get(i);
      if ((int) line.query("/mod_rank") == maxRank) {
        return line;
      }
    }
    return null;
  }
  
  private String getJSON(String url) throws IOException {
    // Make a URL to the web page
    URL s = new URL(url);
    
    // Get the input stream through URL Connection
    URLConnection con = s.openConnection();
    InputStream is = con.getInputStream();        
    
    String res = "";
    
    try(BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
        String line = null;
        while ((line = br.readLine()) != null) {
            res = res.concat(line);
        }
    }
    return res;
  }
  
  public static void main(String[] args) {
    new Communicator();
    System.out.println(Instant.now().toString().substring(0, 10));
  }
}
