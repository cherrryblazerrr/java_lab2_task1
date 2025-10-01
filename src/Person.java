class Person {
    private String surname;
    private String name;
    private int age;

    public Person(String surname, String name, int age) {
        this.surname = surname;
        this.name = name;
        setAge(age);
    }

    public String getSurname() {return surname;}
    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {return name;}
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {return age;}
    public void setAge(int age) {
        if(age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
            this.age = age;
    }

    public String toString() {
        return surname + ", " + name + ", " + age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return surname.equals(person.surname) && age == person.age && name.equals(person.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(surname, name, age);
    }
}