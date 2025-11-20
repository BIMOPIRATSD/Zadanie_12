package n4;

import java.util.Comparator;

public class DateTimeComparator implements Comparator<DateTime> {

    @Override
    public int compare(DateTime dt1, DateTime dt2) {
        int cmp;

        cmp = Integer.compare(dt1.year, dt2.year);
        if (cmp != 0) return cmp;

        cmp = Integer.compare(dt1.month, dt2.month);
        if (cmp != 0) return cmp;

        cmp = Integer.compare(dt1.day, dt2.day);
        if (cmp != 0) return cmp;

        cmp = Integer.compare(dt1.hours, dt2.hours);
        if (cmp != 0) return cmp;

        cmp = Integer.compare(dt1.minutes, dt2.minutes);
        if (cmp != 0) return cmp;

        return Integer.compare(dt1.seconds, dt2.seconds);
    }
}
