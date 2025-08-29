package management;

public class Student {
    private int id;
    private String name;
    private String dept;
    private String phone;
    private String address;

    public Student(String name, String dept, String phone, String address) {
        this.name = name;
        this.dept = dept;
        this.phone = phone;
        this.address = address;
    }

    public Student(int id, String name, String dept, String phone, String address) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.phone = phone;
        this.address = address;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + dept + " | " + phone + " | " + address;
    }
}

