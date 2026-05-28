class Ticket {

    private String customerName;
    private String eventName;
    private double price;
    private String uniqueCode;

    public Ticket(String customerName, String eventName, double price, String uniqueCode) {

        this.customerName = customerName;
        this.eventName = eventName;
        this.price = price;
        this.uniqueCode = uniqueCode;
    }

    // getter
    public String getCustomerName() {
        return customerName;
    }

    public String getUniqueCode() {
        return uniqueCode;
    }

    // display
    public void showTicket() {

        System.out.println("================");
        System.out.println("Customer    : "
                + customerName);

        System.out.println("Event       : "
                + eventName);

        System.out.println("Price       : "
                + price);

        System.out.println("Unique Code : "
                + uniqueCode);
    }
}