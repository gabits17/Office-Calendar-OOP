package exceptions;
import calendar.event.*;
import java.util.List;

/**
 This exception is used when a Staff account automatically accepts a
 * high priority event invitation, rejecting all other invitations that
 * it has of events which will take place at the same date as the high
 * priority one.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class StaffAcceptsAndRejectsInvitationsException extends Exception {
    public StaffAcceptsAndRejectsInvitationsException(List<Event> others, String acc) {
        super(generateMessage(others,acc));
    }

    private static String generateMessage(List<Event> others, String staffAcc) {
        StringBuilder info = new StringBuilder();
        String accepts = "%s accepted the invitation.\n";
        info.append(String.format(accepts,staffAcc));
        int i = 0;
        while(i < others.size()) {
            info.append(others.get(i).getName());
            info.append(" promoted by ");
            info.append(others.get(i).getHost().getEmail());
            info.append(" was rejected.");
            i++;
            if(i != others.size())
                info.append("\n");
        }
        return info.toString();
    }
}