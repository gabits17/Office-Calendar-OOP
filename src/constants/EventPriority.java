package constants;

/**
 * Available priorities of Events in the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public enum EventPriority {
    MID, HIGH, INVALID;

    public static EventPriority fromString(String option)  {
        for (EventPriority type : values())
            if (type.name().equalsIgnoreCase(option))
                return type;
        return INVALID;
    }
}
