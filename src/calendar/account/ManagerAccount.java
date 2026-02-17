package calendar.account;

import constants.EventPriority;

public class ManagerAccount extends AbstractPremiumAccount implements Manager {
    public ManagerAccount(String email) {
        super(email);
    }

    @Override
    protected boolean isValidPriority(String priority) {
        return priority.equals(EventPriority.MID.name().toLowerCase()) ||
                priority.equals(EventPriority.HIGH.name().toLowerCase());
    }

    @Override
    public String getType() {
        return MANAGER;
    }

}
