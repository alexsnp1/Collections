package ArrayList.task_3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LongStringSearcher {
    private List<String> list;

    public LongStringSearcher() {
        this.list = new ArrayList<>(Arrays.asList("h", "hi", "hill", "hilarious"));
    }

    public String searchLongString() {
        String longest = "";
        for (String word : list) {
            if (longest.length() < word.length()) {
                longest = word;
            }
        }
        return longest;
    }
}
