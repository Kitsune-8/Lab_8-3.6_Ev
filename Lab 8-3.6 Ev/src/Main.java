import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashMap<Integer, List<User>> usersByAge = new HashMap<>();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Введите имя пользователя " + i + ":");
            String name = in.nextLine();

            System.out.println("Введите возраст пользователя " + i + ":");
            int age = in.nextInt();
            in.nextLine();

            User user = new User(name, age);

            if (usersByAge.containsKey(age)) {
                usersByAge.get(age).add(user);
            } else {
                List<User> userList = new ArrayList<>();
                userList.add(user);
                usersByAge.put(age, userList);
            }
        }

        System.out.println("Введите требуемый возраст");
        int requiredAge = in.nextInt();

        if (usersByAge.containsKey(requiredAge)) {
            List<User> users = usersByAge.get(requiredAge);

            Collections.sort(users, new Comparator<User>() {
                @Override
                public int compare(User u1, User u2) {
                    return u1.getName().compareTo(u2.getName());
                }
            });

            for (User user : users) {
                System.out.println(user.toString());
            }
        } else {
            System.out.println("Пользователь с возрастом '" + requiredAge + "' не найден");
        }
    }
}

class User {
    private String name;
    private Integer age;

    public User(String name, Integer age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return this.age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return name + ", возраст " + age + " лет";
    }
}