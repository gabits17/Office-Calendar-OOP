package calendar.account;

/**
 * Interface representing a Guest Account.
 * Guest accounts can only accept/decline invitations.
 * They can't create events nor be compelled to accept
 * invitations.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Guest extends Account {
    String GUEST = "guest";
}

