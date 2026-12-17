package uranai;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Uranai {
    public String getLuck() {
        String[] luckArray = {"超スッキリ", "スッキリ", "最悪"};
        int index = (int)(Math.random() * 3);
        return luckArray[index];
    }

    public String getToday() {
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM月dd日");
        return date.format(formatter);
    }
}