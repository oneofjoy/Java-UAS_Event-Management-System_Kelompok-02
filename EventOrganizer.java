import java.util.LinkedList;
import java.util.Scanner;

class EventOrganizer extends Account {

    Scanner input = new Scanner(System.in);

    public EventOrganizer(String username, String password) {

        super(username, password,"Event Organizer");
    }

    @Override
    public void dashboard() {

        int choice;

        do {

            System.out.println("\n===== DASHBOARD EVENT ORGANIZER =====");
            System.out.println("1. Tambah Event");
            System.out.println("2. Edit Event");
            System.out.println("3. Hapus Event");
            System.out.println("4. Lihat Semua Event");
            System.out.println("5. Verifikasi Private Event");
            System.out.println("6. Lihat Request Queue");
            System.out.println("7. Lihat History");
            System.out.println("0. Logout");

            System.out.print("Pilih menu : ");

            try {

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        addEvent(EventSystem.eventList);
                        break;

                    case 2:

                        updateEvent(EventSystem.eventList);
                        break;

                    case 3:

                        deleteEvent(EventSystem.eventList);
                        break;

                    case 4:

                        viewEvent(EventSystem.eventList);
                        break;

                    case 5:

                        verifyRequest();
                        break;

                    case 6:

                        viewRequestQueue();
                        break;

                    case 7:

                        viewHistory();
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

    // CREATE
    public void addEvent(LinkedList<Event> eventList) {

        try {

            System.out.print("Input ID : ");
            int id = input.nextInt();
            input.nextLine();

            for (Event e : eventList) {

                if (e.getId() == id) {

                    System.out.println("ID sudah digunakan!");
                    return;
                }
            }

            System.out.print("Input Name : ");
            String name = input.nextLine();

            System.out.print("Input Type : ");
            String type = input.nextLine();

            System.out.print("Input Location : ");
            String location = input.nextLine();

            System.out.print("Input Date : ");
            String date = input.nextLine();

            System.out.print("Input Price : ");
            double price = input.nextDouble();

            Event event = new Event(
                    id,
                    name,
                    type,
                    location,
                    date,
                    price
            );

            eventList.add(event);

            EventSystem.adminHistory.push(
                    "Tambah Event : " + name
            );

            System.out.println("Event berhasil ditambahkan!");

        } catch (Exception e) {

            System.out.println("Input tidak valid!");
        }
    }

    // READ
    public void viewEvent(LinkedList<Event> eventList) {

        if (eventList.isEmpty()) {

            System.out.println("Belum ada event!");
            return;
        }

        for (Event e : eventList) {

            e.showEvent();
        }
    }

    // UPDATE
    public void updateEvent(LinkedList<Event> eventList) {

        try {

            System.out.print("Input ID Event : ");
            int id = input.nextInt();
            input.nextLine();

            boolean found = false;

            for (Event e : eventList) {

                if (e.getId() == id) {

                    found = true;

                    int choice;

                    do {

                        System.out.println("\n=== UPDATE EVENT ===");

                        e.showEvent();

                        System.out.println("1. Update Name");
                        System.out.println("2. Update Type");
                        System.out.println("3. Update Location");
                        System.out.println("4. Update Date");
                        System.out.println("5. Update Price");
                        System.out.println("0. Selesai");

                        System.out.print("Pilih : ");
                        choice = input.nextInt();
                        input.nextLine();

                        switch (choice) {

                            case 1:

                                System.out.print("Nama Baru : ");
                                e.setName(input.nextLine());
                                break;

                            case 2:

                                System.out.print("Type Baru : ");
                                e.setType(input.nextLine());
                                break;

                            case 3:

                                System.out.print("Location Baru : ");
                                e.setLocation(input.nextLine());
                                break;

                            case 4:

                                System.out.print("Date Baru : ");
                                e.setDate(input.nextLine());
                                break;

                            case 5:

                                System.out.print("Price Baru : ");
                                e.setPrice(input.nextDouble());
                                break;
                        }

                    } while (choice != 0);

                    EventSystem.adminHistory.push(
                            "Update Event ID : " + id
                    );

                    break;
                }
            }

            if (!found) {

                System.out.println("Event tidak ditemukan!");
            }

        } catch (Exception e) {

            System.out.println("Input tidak valid!");
        }
    }

    // DELETE
    public void deleteEvent(LinkedList<Event> eventList) {

        try {

            System.out.print("Input ID Event : ");
            int id = input.nextInt();
            input.nextLine();

            for (Event e : eventList) {

                if (e.getId() == id) {

                    eventList.remove(e);

                    EventSystem.adminHistory.push(
                            "Delete Event ID : " + id
                    );

                    System.out.println("Event berhasil dihapus!");
                    return;
                }
            }

            System.out.println("Event tidak ditemukan!");

        } catch (Exception e) {

            System.out.println("Input tidak valid!");
        }
    }

    // VERIFY REQUEST
    public void verifyRequest() {

        if (EventSystem.requestQueue.isEmpty()) {

            System.out.println("Tidak ada request!");
            return;
        }

        PrivateRequest request =
                EventSystem.requestQueue.peek();

        request.showRequest();

        System.out.print("Approve ? (y/n) : ");
        String confirm = input.nextLine();

        // APPROVE
        if (confirm.equalsIgnoreCase("y")) {

            request.setStatus("Approved");

            // pindahkan ke private event list
            EventSystem.privateEventList
                    .add(request);

            // hapus dari queue
            EventSystem.requestQueue.poll();

            EventSystem.adminHistory.push(
                    "Approve Request : "
                            + request.getEventName()
            );

            System.out.println(
                    "Request berhasil diapprove!");
        }

        // REJECT
        else if (confirm.equalsIgnoreCase("n")) {

            request.setStatus("Rejected");

            // tetap simpan agar user bisa lihat
            EventSystem.privateEventList
                    .add(request);

            EventSystem.requestQueue.poll();

            EventSystem.adminHistory.push(
                    "Reject Request : "
                            + request.getEventName()
            );

            System.out.println(
                    "Request berhasil ditolak!");
        }

        else {

            System.out.println("Input tidak valid!");
        }
    }
    // VIEW QUEUE
    public void viewRequestQueue() {

        if (EventSystem.requestQueue.isEmpty()) {

            System.out.println("Tidak ada request!");
            return;
        }

        for (PrivateRequest request :
                EventSystem.requestQueue) {

            request.showRequest();
        }
    }

    // STACK
    public void viewHistory() {

        if (EventSystem.adminHistory.isEmpty()) {

            System.out.println("History kosong!");
            return;
        }

        System.out.println("\n===== ADMIN HISTORY =====");

        for (String history :
                EventSystem.adminHistory) {

            System.out.println(history);
        }
    }
}