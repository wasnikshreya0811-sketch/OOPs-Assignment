class Employee {
    int empno;
    String ename;
    float basic, hra, da, netpay;

    float Calculate() {
        netpay = basic + hra + da;
        return netpay;
    }

    void havedata(int no, String name, float b, float h, float d) {
        empno = no;
        ename = name;
        basic = b;
        hra = h;
        da = d;
        Calculate();
    }

    void dispdata() {
        System.out.println(empno + " " + ename + " Net Pay: " + netpay);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.havedata(1, "Shreya", 20000, 5000, 3000);
        e.dispdata();
    }
}