import java.util.Scanner;

class Guest {

    Scanner input = new Scanner(System.in);

    public void dashboard() {

        int choice;

        do {

            System.out.println("\n===== DASHBOARD GUEST =====");
            System.out.println("1. Lihat Public Event");
            System.out.println("2. Masuk Private Event");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu : ");

            try {

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        viewPublicEvent();
                        break;

                    case 2:

                        accessPrivateEvent();
                        break;

                    case 0:

                        System.out.println("Keluar...");
                        break;

                    default:

                        System.out.println("Menu tidak tersedia!");
                }

            } catch (Exception e) {

                System.out.println("Input harus angka!");
                input.nextLine();

                choice = -1;
            }

        } while (choice != 0);
    }

    // VIEW EVENT EO
    public void viewPublicEvent() {

        if (EventSystem.eventList.isEmpty()) {

            System.out.println("Belum ada event!");
            return;
        }

        for (Event event :
                EventSystem.eventList) {

            event.showEvent();
        }
    }

    // ACCESS PRIVATE EVENT
    public void accessPrivateEvent() {

        System.out.print("Input Unique Code : ");
        String code = input.nextLine();

        // cek di privateEventList
        for (PrivateRequest request :
                EventSystem.privateEventList) {

            // code cocok + status approved
            if (request.getPrivateCode()
                    .equals(code)
                    &&
                    request.getStatus()
                            .equalsIgnoreCase("Approved")) {

                System.out.println(
                        "\nBerhasil masuk private event!");

                request.showRequest();

                return;
            }
        }

    System.out.println("Code tidak valid!");
    }

    // JOIN PUBLIC EVENT
    public void joinPublicEvent() {

        System.out.print("Input Unique Code : ");
        String code = input.nextLine();

        // cek ticket
        for (Ticket ticket :
                EventSystem.ticketList) {

            if (ticket.getUniqueCode()
                    .equals(code)) {

                System.out.println(
                        "\nBerhasil masuk public event!");

                ticket.showTicket();

                return;
            }
        }

        System.out.println(
                "Unique code tidak valid!");
    }
}