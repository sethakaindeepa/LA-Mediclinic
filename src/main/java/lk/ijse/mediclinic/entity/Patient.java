package lk.ijse.mediclinic.entity;

public class Patient {
    private String id;
    private String name;
    private String address;
    private String nic;
    private String contact;
    private String email;

    public Patient() {

    }

    public Patient(String name, String address, String nic, String contact, String email) {
        this.name = name;
        this.address = address;
        this.nic = nic;
        this.contact = contact;
        this.email = email;
    }

    public Patient(String id, String name, String address, String nic, String contact, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.nic = nic;
        this.contact = contact;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "PatientDTO{" + "id=" + id + ", name=" + name + ", address=" + address + ", nic=" + nic + ", contact=" + contact + ", email=" + email + '}';
    }
}
