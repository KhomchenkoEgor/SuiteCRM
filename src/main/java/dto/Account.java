package dto;

public class Account {

    private String name;
    private String phone;
    private String website;
    private String fax;
    private String street;
    private String description;
    private String type;
    private String industry;
    private String city;
    private String country;
    private String state;
    private String postalcode;
    private boolean copyAddress;
    private String email;
    private String secondEmail;

    public Account(String name, String phone,String website, String fax, String street,
                   String description, String type, String industry, String city, String country,
                   String state, String postalcode, boolean copyAddress, String email, String secondEmail) {
        this.name = name;
        this.phone = phone;
        this.website = website;
        this.fax = fax;
        this.street = street;
        this.description = description;
        this.type = type;
        this.industry = industry;
        this.city = city;
        this.country = country;
        this.state = state;
        this.postalcode = postalcode;
        this.copyAddress = copyAddress;
        this.email = email;
        this.secondEmail = secondEmail;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPostalcode() {
        return postalcode;
    }

    public void setPostalcode(String postalcode) {
        this.postalcode = postalcode;
    }

    public boolean isCopyAddress() {
        return copyAddress;
    }

    public void setCopyAddress(boolean copyAddress) {
        this.copyAddress = copyAddress;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSecondEmail() {
        return secondEmail;
    }

    public void setSecondEmail(String secondEmail) {
        this.secondEmail = secondEmail;
    }
}
