package constants;

/**
 * Possible outputs of the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public enum Output {
    HELP("""
            Available commands:
            register - registers a new account
            accounts - lists all registered accounts
            create - creates a new event
            events - lists all events of an account 
            invite - invites an user to an event
            response - response to an invitation
            event - shows detailed information of an event
            topics - shows all events that cover a list of topics
            help - shows the available commands
            exit - terminates the execution of the program
            """),
    NO_COMMAND("Unknown command %s. Type help to see available commands.\n"),
    REGISTERED("%s was registered."),                REPLIED("Account %s has replied %s to the invitation.\n"),
    ALL_ACCS("All accounts:"),                       ACC_INFO("%s [%s]"),
    EVENT_SCHEDULED("%s is scheduled."),             EVENT_INFO("%s occurs on %s:"),
    ACC_EVENTS("Account %s events:"),                INVITED("%s was invited."),  INVITEE("%s [%s]"),
    EVENTS_ON_TOPICS("Events on topics %s:"),        TOPIC_EVENTS("%s promoted by %s on %s"),
    DATE_FORMAT ( "dd-MM-yyyy HH'h'"),               BYE("Bye!"),
    EVENT_STATUS("%s status [invited %d] [accepted %d] [rejected %d] [unanswered %d]"),
    EXISTENT_ACC("Account %s already exists.\n"), INVALID_TYPE("Unknown account type.\n"),
    NO_ACCOUNTS("No account registered.\n"), NONEXISTENT_ACC("Account %s does not exist.\n"),
    INVALID_PRIORITY("Unknown priority type.\n"), CANT_CREATE("Guest account %s cannot create events.\n"),
    CANT_CREATE_HIGH("Account %s cannot create high priority events.\n"),
    EXISTENT_EVENT("%s already exists in account %s.\n"), IS_BUSY("Account %s is busy.\n"),
    EMPTY_ACC("Account %s has no events.\n"), STAFF_ACCEPTS("%s accepted the invitation.\n"),
    REJECT("%s promoted by %s was rejected.\n"), NONEXISTENT_EVENT_ON_ACC("%s does not exist in account %s.\n"),
    ALREADY_INVITED("Account %s was already invited.\n"),
    ATTENDING_OTHER("Account %s already attending another event.\n"),
    ATTENDING_HIGH("Account %s already attending another event.\n"), INVALID_RESPONSE("Unknown event response.\n"),
    NOT_INVITED("Account %s is not on the invitation list.\n"), ALREADY_RESPONDED("Account %s has already responded.\n"),
    NO_TOPICS("No events on those topics.\n"), CANCEL("%s promoted by %s was removed.\n");

    private final String out;
    Output(String out) {
        this.out = out;
    }

    public String getOutput() {
        return out;
    }
}
