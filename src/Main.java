import java.util.*;
import constants.Commands;
import constants.Output;
import exceptions.*;
import calendar.*;
import calendar.account.*;
import calendar.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Main class of the project.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        CalendarSystem calendar = new CalendarClass();
        executeCommand(in,calendar);
        in.close();
    }

    /**
     * Executes the command typed by the user.
     * If the command is unknown, an error message appears.
     * @param in Input scanner.
     * @param calendar System class.
     * @pre in != null && calendar != null
     */
    private static void executeCommand(Scanner in, CalendarSystem calendar) {
        boolean finished = false;
        do {
            String cmd = in.next().toUpperCase();
            try {
                Commands command = Commands.fromString(cmd);
                switch(command) {
                    case REGISTER -> registerCmd(in, calendar);
                    case ACCOUNTS -> accountsCmd(calendar);
                    case CREATE -> createCmd(in, calendar);
                    case EVENTS -> eventsCmd(in, calendar);
                    case INVITE -> inviteCmd(in, calendar);
                    case RESPONSE -> responseCmd(in, calendar);
                    case EVENT -> eventCmd(in, calendar);
                    case TOPICS -> topicsCmd(in, calendar);
                    case HELP -> helpCmd();
                    case EXIT -> finished = exitCmd();
                }
            }
            catch(NoCommandException e) {
                System.out.printf(Output.NO_COMMAND.getOutput(),cmd);
            }
        } while(!finished);
    }

    /**
     * Registers a new account into the Calendar System.
     * It doesn't register the new account if:
     * 1. The given email is already registered.
     * 2. The given type isn't valid in the system.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void registerCmd(Scanner in, CalendarSystem calendar) {
        String accountEmail = in.next();
        String type = in.next(); in.nextLine();
        try {
            calendar.registerAccount(accountEmail,type);
            System.out.printf(Output.REGISTERED.getOutput(), accountEmail); System.out.println();
        }
        catch(AccountAlreadyExists e) {
            System.out.printf(Output.EXISTENT_ACC.getOutput(),accountEmail);
        }
        catch(InvalidTypeException e) {
            System.out.printf(Output.INVALID_TYPE.getOutput());
        }
    }

    /**
     * Lists all registered accounts ordered alphabetical in the Calendar System.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void accountsCmd(CalendarSystem calendar) {
        try {
            Iterator<Account> it = calendar.accountsIterator();
            System.out.println(Output.ALL_ACCS.getOutput());
            while(it.hasNext()) {
                Account ac = it.next();
                System.out.printf(Output.ACC_INFO.getOutput(), ac.getEmail(), ac.getType()); System.out.println();
            }

        } catch(NoAccountsRegisteredException e) {
            System.out.printf(Output.NO_ACCOUNTS.getOutput());
        }
    }

    /**
     * Schedules an event in the Calendar System.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void createCmd(Scanner in, CalendarSystem calendar) {
        String hostEmail = in.nextLine().trim();
        String eventName = in.nextLine();
        String priority = in.next();
        LocalDateTime date = readDate(in);
        String[] topics1 = in.nextLine().split(" ");
        List<String> topics = new ArrayList<>(Arrays.asList(topics1));
        try {
            calendar.createEvent(hostEmail,eventName,priority,date,topics);
            System.out.printf(Output.EVENT_SCHEDULED.getOutput(),eventName); System.out.println();
        }
        catch(NonExistentAccountException e) {
            System.out.printf(Output.NONEXISTENT_ACC.getOutput(),hostEmail);
        }
        catch(InvalidPriorityException e) {
            System.out.printf(Output.INVALID_PRIORITY.getOutput());
        }
        catch(CantCreateEventsException e) {
            System.out.printf(Output.CANT_CREATE.getOutput(),hostEmail);
        }
        catch(CantCreateHighPriorityEventsException e) {
            System.out.printf(Output.CANT_CREATE_HIGH.getOutput(),hostEmail);
        }
        catch(EventAlreadyExistsInAccount e) {
            System.out.printf(Output.EXISTENT_EVENT.getOutput(),eventName,hostEmail);
        }
        catch(AccountIsBusyException e) {
            System.out.printf(Output.IS_BUSY.getOutput(),hostEmail);
        }
    }

    /**
     * Lists info of all events of an account.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void eventsCmd(Scanner in, CalendarSystem calendar) {
        String accountEmail = in.nextLine().trim();
        try {
            Iterator<Event> it = calendar.eventsOnAccountIterator(accountEmail);
            System.out.printf(Output.ACC_EVENTS.getOutput(),accountEmail); System.out.println();
            while(it.hasNext()) {
                Event e = it.next();
                System.out.printf(Output.EVENT_STATUS.getOutput(), e.getName(),
                        e.getInvited(), e.getAccepted(), e.getRejected(), e.getUnanswered()); System.out.println();
            }
        }
        catch(AccountHasNoEventsException e) {
            System.out.printf(Output.EMPTY_ACC.getOutput(),accountEmail);
        }
        catch(NonExistentAccountException e) {
            System.out.printf(Output.NONEXISTENT_ACC.getOutput(),accountEmail);
        }
    }

    /**
     * Invites an account to an event.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void inviteCmd(Scanner in, CalendarSystem calendar) {
        String inviteeEmail = in.nextLine().trim();
        String hostEmail = in.next().trim();
        String eventName = in.nextLine().trim();
        try {
            calendar.inviteToEvent(inviteeEmail, hostEmail, eventName);
            System.out.printf(Output.INVITED.getOutput(), inviteeEmail); System.out.println();
        }
        catch(StaffAcceptsInviteException e) {
            System.out.printf(Output.STAFF_ACCEPTS.getOutput(),inviteeEmail);
        }
        catch(StaffAcceptsAndRejectsInvitationsException e) {
            System.out.printf(Output.STAFF_ACCEPTS.getOutput(),inviteeEmail);
            printRejections(calendar,inviteeEmail,hostEmail,eventName);
        }
        catch(StaffRejectAlreadyAcceptedException | StaffAcceptsAndCancelsEventException e) {
            System.out.println(e.getMessage());
        }
        catch(NonExistentAccountException e) {
            printNonexistentAccounts(calendar,inviteeEmail,hostEmail);
        }
        catch(NonExistentEventOnAccount e) {
            System.out.printf(Output.NONEXISTENT_EVENT_ON_ACC.getOutput(),eventName,hostEmail);
        }
        catch(AlreadyInvitedException e) {
            System.out.printf(Output.ALREADY_INVITED.getOutput(),inviteeEmail);
        }
        catch(AlreadyAttendingAnotherEventException e) {
            System.out.printf(Output.ATTENDING_OTHER.getOutput(),inviteeEmail);
        }
        catch(StaffAlreadyAttendingHighPriorityException e) {
            System.out.printf(Output.ATTENDING_HIGH.getOutput(),inviteeEmail);
        }
    }


    /**
     * Responds to an invitation.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void responseCmd(Scanner in, CalendarSystem calendar) {
        String inviteeEmail = in.nextLine().trim();
        String hostEmail = in.next().trim();
        String eventName = in.nextLine().trim();
        String response = in.nextLine().trim().toLowerCase();
        try {
            calendar.respondToInvitation(inviteeEmail, hostEmail, eventName, response);
            System.out.printf(Output.REPLIED.getOutput(), inviteeEmail, response);
        }
        catch(NonExistentAccountException e) {
            printNonexistentAccounts(calendar,inviteeEmail,hostEmail);
        }
        catch(InvalidResponseException e) {
            System.out.printf(Output.INVALID_RESPONSE.getOutput());
        }
        catch(NonExistentEventOnAccount e) {
            System.out.printf(Output.NONEXISTENT_EVENT_ON_ACC.getOutput(),eventName,hostEmail);
        }
        catch(NotOnTheInvitationListException e) {
            System.out.printf(Output.NOT_INVITED.getOutput(),inviteeEmail);
        }
        catch(AlreadyRespondedException e) {
            System.out.printf(Output.ALREADY_RESPONDED.getOutput(),inviteeEmail);
        }
        catch(AccountAcceptsAndRejectsInvitationsException e) {
            System.out.printf(Output.REPLIED.getOutput(),inviteeEmail,response);
            Iterator<Event> it = calendar.sameDateInvitations(inviteeEmail,hostEmail,eventName);
            while(it.hasNext()) {
                Event event = it.next();
                System.out.printf(Output.REJECT.getOutput(),event.getName(),
                        event.getHost().getEmail());
            }
        }
    }

    /**
     * Lists all accounts that were invited to a given event.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void eventCmd(Scanner in, CalendarSystem calendar) {
        String hostEmail = in.next().trim();
        String eventName = in.nextLine().trim();
        try {
            Iterator <Account> it = calendar.eventInvitationsStatus(hostEmail,eventName);
            String date = writeDate(calendar.getEventDate(eventName,hostEmail));
            System.out.printf(Output.EVENT_INFO.getOutput(), eventName, date); System.out.println();
            while (it.hasNext()) {
                Account a = it.next();
                System.out.printf(Output.INVITEE.getOutput(),a.getEmail(),
                        a.getInvitationStatus(eventName,hostEmail));
                System.out.println();
            }
        }
        catch (NonExistentAccountException e){
            System.out.printf(Output.NONEXISTENT_ACC.getOutput(),hostEmail);
        }
        catch(NonExistentEventOnAccount e) {
            System.out.printf(Output.NONEXISTENT_EVENT_ON_ACC.getOutput(),eventName,hostEmail);
        }
    }

    /**
     * Lists all the events that have at least one topic of a given list of topics.
     * @param in Input scanner.
     * @param calendar Calendar System.
     * @pre in != null && calendar != null
     */
    private static void topicsCmd(Scanner in, CalendarSystem calendar) {
        String[] topicsArray = in.nextLine().trim().toLowerCase().split(" ");
        List<String> topics = new ArrayList<>(List.of(topicsArray));
        try {
            Iterator <Event> it = calendar.sortedEventListByTopic(topics);
            System.out.printf(Output.EVENTS_ON_TOPICS.getOutput(), printListOfTopics(topics)); System.out.println();
            while(it.hasNext()) {
                Event e = it.next();
                List<String> eventTopics = e.getTopics();
                System.out.printf(Output.TOPIC_EVENTS.getOutput(),
                        e.getName(),e.getHost().getEmail(),printListOfTopics(eventTopics)); System.out.println();
            }
        } catch (NoTopicsException e) {
            System.out.printf(Output.NO_TOPICS.getOutput());
        }
    }

    /**
     * Prints the available commands of the program.
     */
    private static void helpCmd() {
        System.out.print(Output.HELP.getOutput());
    }

    /**
     * Shuts down the program.
     * @return True, always, to exit the program.
     */
    private static boolean exitCmd() {
        System.out.println(Output.BYE.getOutput());
        return true;
    }

    /**
     * Reads date from the input.
     * @param input Input scanner.
     * @return LocalDateTime object representing the given date.
     */
    private static LocalDateTime readDate(Scanner input) {
        int year = input.nextInt();
        int month = input.nextInt();
        int day = input.nextInt();
        int hour =  input.nextInt(); input.nextLine();
        return LocalDateTime.of(year, month, day, hour, 0);
    }

    /**
     * Writes date given a static format.
     * @param date Date read.
     * @return String value of the date in the given format.
     */
    private static String writeDate(LocalDateTime date) {
        DateTimeFormatter formatterDate = DateTimeFormatter.ofPattern(Output.DATE_FORMAT.getOutput());
        return formatterDate.format(date);
    }

    /**
     * Auxiliary method of the NonExistentAccountException.
     * Prints error message when an account doesn't exist.
     * @param calendar Calendar system.
     * @param email1 First email being analyzed.
     * @param email2 Second email being analyzed.
     */
    private static void printNonexistentAccounts(CalendarSystem calendar, String email1, String email2) {
        Iterator<String> it = calendar.nonExistentAccounts(email1, email2);
        while (it.hasNext()) {
            String email = it.next();
            System.out.printf(Output.NONEXISTENT_ACC.getOutput(), email);
        }
    }

    /**
     * Auxiliary method of the StaffAcceptsAndRejectsInvitationsException.
     * @param calendar Calendar system.
     * @param inviteeEmail Email of the invited account.
     * @param hostEmail Email of the host of the event.
     * @param eventName Name of the event.
     */
    private static void printRejections(CalendarSystem calendar, String inviteeEmail, String hostEmail, String eventName) {
        Iterator<Event> it = calendar.sameDateInvitations(inviteeEmail,hostEmail,eventName);
        while(it.hasNext()) {
            Event event = it.next();
            System.out.printf(Output.REJECT.getOutput(),event.getName(),
                    event.getHost().getEmail());
        }
    }

    /**
     * Gets a given list of topics as a single String.
     * @param topics List of given topics.
     * @return All the topics as a single String.
     */
    private static String printListOfTopics(List<String> topics) {
        StringBuilder res = new StringBuilder();

        for(int i = 0; i < topics.size(); i++) {
            if (topics.size() == 1)
                return topics.get(i);
            if(i == 0)
                res.append(topics.get(i));
            else
                res.append(" ").append(topics.get(i));
        }
        return res.toString();
    }
}