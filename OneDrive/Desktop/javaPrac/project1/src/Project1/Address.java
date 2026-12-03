package Project1;

class Address {
    private int houseNumber;
    private String street;
    private String city;
    private String pincode;

    public Address(int houseNumber, String street,
                   String city, String pincode) {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    public void displayAddress() {
        System.out.println("House No: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Pincode: " + pincode);
    }
}

class Customer {
    private int customerId;
    private String name;
    private Address address;

    public Customer(int customerId, String name, Address address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        address.displayAddress();
    }
}