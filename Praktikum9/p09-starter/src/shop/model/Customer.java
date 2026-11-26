package shop.model;

/** Pelanggan. Versi awal: dibuat dengan constructor lima parameter. */
public class Customer {
    private String name;
    private String phone;
    private String email;
    private String address;
    private String memberLevel;

    public Customer(String name, String phone, String email,
                    String address, String memberLevel) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.memberLevel = memberLevel;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getMemberLevel() { return memberLevel; }
}
