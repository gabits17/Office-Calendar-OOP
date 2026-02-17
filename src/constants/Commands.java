package constants;
import exceptions.NoCommandException;

/**
 * Available commands of the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */

public enum

Commands {
    REGISTER, ACCOUNTS, CREATE, EVENTS,
    INVITE, RESPONSE, EVENT, TOPICS, HELP, EXIT;

    public static Commands fromString(String option) throws NoCommandException {
        for (Commands command : values())
            if (command.name().equalsIgnoreCase(option))
                return command;
        throw new NoCommandException();
    }
}
