class User {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi khong the am!");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class B3 {
    public static void main(String[] args) {
        User u = new User();
        u.setAge(-5);
        System.out.println("Tuoi: " + u.getAge());
    }
}