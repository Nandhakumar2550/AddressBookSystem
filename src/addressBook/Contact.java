package addressBook;

public class Contact {

    String firstName, lastName, address, city, state, zip, phone, email;
    // store contact details

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phone, String email) {
        // constructor → initialize data

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }

    public void display() {
        // display → print contact
        System.out.println(firstName + " " + lastName + " | " + city + " | " + phone);
    }

    @Override
    public boolean equals(Object obj) {
        // UC7 → duplicate check

        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        Contact c = (Contact) obj;

        return this.firstName.equals(c.firstName) &&
                this.lastName.equals(c.lastName);
    }

    @Override
    public int hashCode() {
        // required with equals
        return (firstName + lastName).hashCode();
    }
}