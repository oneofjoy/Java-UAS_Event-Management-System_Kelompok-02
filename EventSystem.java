import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Scanner;

public class EventSystem {

    // LINKED LIST
    public static LinkedList<Event> eventList = new LinkedList<>();

    // TRANSACTIONAL CLASS
    public static LinkedList<Ticket> ticketList = new LinkedList<>();

    public static LinkedList<EventUser> userList = new LinkedList<>();

    // QUEUE
    public static Queue<PrivateRequest> requestQueue = new LinkedList<>();

    // STACK
    public static Stack<String> adminHistory = new Stack<>();

    public static LinkedList<PrivateRequest> privateEventList = new LinkedList<>();

    public static void registerUser(Scanner input) {

        System.out.println("\n===== REGISTER EVENT USER =====");

        System.out.print("Input Username : ");
        String username = input.nextLine();

        // cek username duplicate
        for (EventUser user : userList) {

            if (user.username.equals(username)) {

                System.out.println("Username sudah digunakan!");
                return;
            }
        }

        System.out.print("Input Password : ");
        String password = input.nextLine();

        userList.add(new EventUser(username, password));

        System.out.println("Account berhasil dibuat!");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        EventOrganizer eo =
                new EventOrganizer("admin", "123");

        userList.add(new EventUser("user", "123"));

        Guest guest = new Guest();

        int menu;

        do {

            System.out.println("1. Login Event Organizer");
            System.out.println("2. Login Event User");
            System.out.println("3. Register Event User");
            System.out.println("4. Guest");
            System.out.println("0. Exit");

            System.out.print("Pilih menu : ");

            try {

                menu = input.nextInt();
                input.nextLine();

                switch (menu) {

                    case 1:

                        System.out.print("Username : ");
                        String eoUser =
                                input.nextLine();

                        System.out.print("Password : ");
                        String eoPass =
                                input.nextLine();

                        if (eo.login(eoUser, eoPass)) {

                            eo.dashboard();
                        }

                        else {

                            System.out.println("Login gagal!");
                        }

                        break;

                    case 2:

                        System.out.print("Username : ");
                        String userName =
                                input.nextLine();

                        System.out.print("Password : ");
                        String userPass =
                                input.nextLine();

                        boolean found = false;

                        for (EventUser user : userList) {

                            if (user.login(userName, userPass)) {

                                user.dashboard();
                                found = true;
                                break;
                            }
                        }

                        if (!found) {

                            System.out.println("Login gagal!");
                        }

                        break;
                    case 3:
                        registerUser(input);
                        break;
                    case 4:

                        guest.dashboard();
                        break;

                    case 0:

                        System.out.println("Program selesai!");
                        break;

                    default:

                        System.out.println("Menu tidak tersedia!");
                }

            } catch (Exception e) {

                System.out.println("Input harus angka!");
                input.nextLine();

                menu = -1;
            }

        } while (menu != 0);
    }
}
