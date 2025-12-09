package backend;

public class Checkout {

    public enum DeliveryType { PICKUP, DELIVERY }
    public enum PaymentMethod { CASH, EWALLET, COD }

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String city;
    private String house;
    private String street;
    private DeliveryType deliveryType;
    private PaymentMethod paymentMethod;
    private String notes;
    private String gcashNo;

    // Constructor with all fields
    public Checkout(String firstName, String lastName, String email, String phone,
                    String city, String house, String street,
                    DeliveryType deliveryType, PaymentMethod paymentMethod,
                    String notes, String gcashNo) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.city = city;
        this.house = house;
        this.street = street;
        this.deliveryType = deliveryType;
        this.paymentMethod = paymentMethod;
        this.notes = notes;
        this.gcashNo = gcashNo;
    }

    // Getters and setters if needed
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public String getHouse() { return house; }
    public String getStreet() { return street; }
    public DeliveryType getDeliveryType() { return deliveryType; }
    public PaymentMethod getPaymentMethod() { return paymentMethod;}
    public String getNotes() { return notes; }
    public String getFullName() {return firstName + " " + lastName;}
    public String getFullAddress() {return house + ", " + street + ", " + city;}
    public String getGcashNo() {return gcashNo;}
}
