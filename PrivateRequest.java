class PrivateRequest {

    private int requestId;
    private String customerName;
    private String eventName;
    private String location;
    private String date;
    private String status;
    private String privateCode;

    public PrivateRequest(int requestId,
                        String customerName,
                        String eventName,
                        String location,
                        String date,
                        String privateCode) {

        this.requestId = requestId;
        this.customerName = customerName;
        this.eventName = eventName;
        this.location = location;
        this.date = date;
        this.privateCode = privateCode;

        this.status = "Pending";
    }

    // getter
    public int getRequestId() {
        return requestId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEventName() {
        return eventName;
    }

    public String getPrivateCode() {
        return privateCode;
    }

    // setter
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
    return status;
}
    // display
    public void showRequest() {

        System.out.println("================");
        System.out.println("Request ID : "
                + requestId);

        System.out.println("Customer   : "
                + customerName);

        System.out.println("Event Name : "
                + eventName);

        System.out.println("Location   : "
                + location);

        System.out.println("Date       : "
                + date);

        System.out.println("Status     : "
                + status);

        System.out.println("Private Code : "
                + privateCode);
    }
}