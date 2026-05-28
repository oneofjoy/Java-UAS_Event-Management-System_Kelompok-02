import java.util.Scanner;

class EventUser extends Account {

    Scanner input = new Scanner(System.in);

    public EventUser(String username, String password) {

        super(username, password,
                "Event User");
    }

    @Override
    public void dashboard() {

        int choice;

        do {

            System.out.println("\n===== DASHBOARD EVENT USER =====");
            System.out.println("1. Lihat Event");
            System.out.println("2. Lihat Private Event");
            System.out.println("3. Beli Ticket");
            System.out.println("4. Buat Private Event");
            System.out.println("5. Lihat Status Request Saya");
            System.out.println("6. Lihat Ticket Saya");
            System.out.println("0. Logout");

            System.out.print("Pilih menu : ");

            try {

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        viewEvent();
                        break;

                    case 2:
                        viewPrivateEvent();
                        break;

                    case 3:

                        buyTicket();
                        break;

                    case 4:

                        createRequest();
                        break;

                    case 5:

                        viewMyRequest();
                        break;

                    case 6:

                        viewMyTicket();
                        break;

                    case 0:

                        System.out.println("Logout berhasil!");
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

    // VIEW EVENT
    public void viewEvent() {

        if (EventSystem.eventList.isEmpty()) {

            System.out.println("Belum ada event!");
            return;
        }

        for (Event event :
                EventSystem.eventList) {

            event.showEvent();
        }
    }

    // VIEW PRIVATE EVENT
    public void viewPrivateEvent() {

        boolean found = false;

        System.out.println(
                "\n===== PRIVATE EVENT =====");

        for (PrivateRequest request :
                EventSystem.privateEventList) {

            // hanya tampilkan milik user login
            if (request.getCustomerName()
                    .equals(username)) {

                System.out.println("================");

                request.showRequest();

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Belum ada private event!");
        }
    }

    // BUY TICKET
    public void buyTicket() {

        if (EventSystem.eventList.isEmpty()) {

            System.out.println("Belum ada event!");
            return;
        }

        viewEvent();

        try {

            System.out.print("Input ID Event : ");
            int id = input.nextInt();
            input.nextLine();

            for (Event event :
                    EventSystem.eventList) {

                if (event.getId() == id) {

                    String uniqueCode =
                            generateUniqueCode();

                    Ticket ticket =
                            new Ticket(
                                    username,
                                    event.getName(),
                                    event.getPrice(),
                                    uniqueCode
                            );

                    EventSystem.ticketList
                            .add(ticket);

                    System.out.println(
                            "Ticket berhasil dibeli!");

                    ticket.showTicket();

                    return;
                }
            }

            System.out.println("Event tidak ditemukan!");

        } catch (Exception e) {

            System.out.println("Input tidak valid!");
        }
    }

    // UNIQUE CODE
    public String generateUniqueCode() {

        String code;

        boolean exists;

        do {

            code = "EVT"
                    + (int)(Math.random()
                    * 100000);

            exists = false;

            // cek ticket
            for (Ticket ticket :
                    EventSystem.ticketList) {

                if (ticket.getUniqueCode()
                        .equals(code)) {

                    exists = true;
                    break;
                }
            }

            // cek private request
            for (PrivateRequest request :
                    EventSystem.requestQueue) {

                if (request.getPrivateCode()
                        .equals(code)) {

                    exists = true;
                    break;
                }
            }

        } while (exists);

        return code;
    }

    // PRIVATE EVENT
    public void createRequest() {

        try {

            System.out.print("Input Request ID : ");
            int requestId = input.nextInt();
            input.nextLine();

            for (PrivateRequest request :
                    EventSystem.requestQueue) {

                if (request.getRequestId()
                        == requestId) {

                    System.out.println(
                            "Request ID sudah digunakan!");

                    return;
                }
            }

            System.out.print("Input Nama Event : ");
            String eventName =
                    input.nextLine();

            System.out.print("Input Location : ");
            String location =
                    input.nextLine();

            System.out.print("Input Date : ");
            String date =
                    input.nextLine();

            String privateCode =
                    generateUniqueCode();

            PrivateRequest request =
                    new PrivateRequest(
                            requestId,
                            username,
                            eventName,
                            location,
                            date,
                            privateCode
                    );

            EventSystem.requestQueue
                    .offer(request);

            System.out.println(
                    "Private Event berhasil dibuat!");

            System.out.println(
                    "Private Code : "
                            + privateCode);

        } catch (Exception e) {

            System.out.println("Input tidak valid!");
        }
    }

    // VIEW REQUEST
    public void viewMyRequest() {

        boolean found = false;

        for (PrivateRequest request :
                EventSystem.requestQueue) {

            if (request.getCustomerName()
                    .equals(username)) {

                request.showRequest();

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Belum ada request!");
        }
    }

    // VIEW TICKET
    public void viewMyTicket() {

        boolean found = false;

        for (Ticket ticket :
                EventSystem.ticketList) {

            if (ticket.getCustomerName()
                    .equals(username)) {

                ticket.showTicket();

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Belum ada ticket!");
        }
    }
}