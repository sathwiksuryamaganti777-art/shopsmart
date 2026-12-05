package com.shopsmart.model;

/*
 * ============================================================
 *  CLASS: Customer
 * ============================================================
 *  Represents a person who shops on ShopSmart.
 *
 *  Each customer has:
 *   - customerId     : unique ID like "C001"
 *   - name           : full name
 *   - email          : email address
 *   - address        : delivery address
 *   - membershipType : REGULAR, PREMIUM, or VIP
 * ============================================================
 */
public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String address;
    private String membershipType;

    // Constructor
    public Customer(String customerId, String name, String email,
                    String address, String membershipType) {
        this.customerId     = customerId;
        this.name           = name;
        this.email          = email;
        this.address        = address;
        this.membershipType = membershipType;
    }

    // Getters
    public String getCustomerId()     { return customerId; }
    public String getName()           { return name; }
    public String getEmail()          { return email; }
    public String getAddress()        { return address; }
    public String getMembershipType() { return membershipType; }

    @Override
    public String toString() {
        return String.format("[%s] %-20s | %-30s | %s",
            customerId, name, email, membershipType);
    }
}
