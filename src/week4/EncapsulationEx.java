package week4;

class Student {
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {

        Student obj = new Student();
        obj.sname = "indu";
        obj.setSid(-101);

        System.out.println(obj.sid);

    }


}
/*
Encapsulation  Binding data and methods together in an single entity
(to protect data through methods)

keep variables private,
access variables through methods(which are public)
 */
