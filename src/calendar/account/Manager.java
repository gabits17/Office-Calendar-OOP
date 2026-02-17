package calendar.account;

/**
 * Interface representing a Manager Account.
 * Manager accounts have the authority to create
 * high-priority events and to reject high-priority
 * event's invitations.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Manager extends Account {
    String MANAGER = "manager";
}
