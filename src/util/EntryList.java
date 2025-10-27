package util;

import java.util.ArrayList;

public class EntryList extends ArrayList<Entry>{

  public String toShortString() {
    String res = "[";
    for(int i = 0; i < this.size(); i++) {
      res = res.concat(this.get(i).toShortString() + ", " + System.lineSeparator());
    }
    return res.substring(0, (res.length() - 2) - System.lineSeparator().length()) + "]";
  }
}
