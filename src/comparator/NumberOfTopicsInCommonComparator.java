package comparator;
import calendar.event.*;
import java.util.Comparator;
import java.util.List;

/**
 * Compares two events based on their number of topics regarding a given list of topics.
 * If one event has more topics in common with the list of topics than the other, then it is greater.
 * If they have the same number of topics, the names of the event are compared alphabetically.
 * If they also have the same name, the emails of their hosts are also compared alphabetically.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class NumberOfTopicsInCommonComparator implements Comparator<Event> {
    List<String> topics;

    public NumberOfTopicsInCommonComparator(List<String> topics) {
        this.topics = topics;
    }

    @Override
    public int compare(Event e1, Event e2) {
        int counter1 = getNumOfTopicsInCommon(e1);
        int counter2 = getNumOfTopicsInCommon(e2);

        int res = counter2 - counter1;

        if (res == 0) res = e1.getName().compareTo(e2.getName());
        if (res == 0) res = e1.getHost().getEmail().compareTo(e2.getHost().getEmail());

        return res;
    }

    /**
     * Gets number of topics in common of an event with the given list of topics.
     * @param e Event
     * @return Number of topics in common.
     */
    private int getNumOfTopicsInCommon(Event e) {
        int counter = 0;
        List<String> top = e.getTopics();
        for (String t : topics)
            if (top.contains(t))
                counter++;

        return counter;
    }
}
