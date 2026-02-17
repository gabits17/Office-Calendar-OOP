package constants;

/**
 * Available types of the Accounts of the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public enum AccountType {
    MANAGER, STAFF, GUEST, INVALID;

    public static AccountType fromString(String option)  {
        for (AccountType type : values()) {
            if (type.name().equalsIgnoreCase(option)) {
                return type;
            }
        }
        return INVALID;
    }
}
