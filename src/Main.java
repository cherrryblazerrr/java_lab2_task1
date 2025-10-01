import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();
        Person person1 = new Person("Naushenko","Daria", 20);
        System.out.println(person1);

        String json = gson.toJson(person1);
        System.out.println(json);

        Person fromJson = gson.fromJson(json, Person.class);
        System.out.println(fromJson);

        System.out.println(person1.equals(fromJson));

    }
}