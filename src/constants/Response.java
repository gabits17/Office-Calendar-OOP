package constants;

/**
 * Available responses status of invitations in the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public enum Response {
    ACCEPT, REJECT, NO_ANSWER, INVALID;

    public static Response fromString(String option)  {
        for (Response reply : values()) {
            if (reply.name().equalsIgnoreCase(option)) {
                return reply;
            }
        }
        return INVALID;
    }
}

