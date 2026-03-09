class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    private int age;

    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuoi khong the am!");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class B5 {
    public static void main(String[] args) {
        User u = new User();
    
        try {
            u.setAge(-10);
            System.out.println("Tuoi: " + u.getAge());
        } catch (InvalidAgeException e) {
            e.printStackTrace();
        }
    }
}