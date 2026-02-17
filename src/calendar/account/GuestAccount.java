package calendar.account;

public class GuestAccount extends AbstractAccount implements Guest {
    /**
     * Constructor of Guest Account.
     * @param email Account's email.
     */
    public GuestAccount(String email) {
        super(email);
    }

    @Override
    public String getType() {
        return GUEST;
    }

}
