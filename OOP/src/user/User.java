package user;

public abstract class User {
    private String name;
    private int age;
    private String gender;
    private String address;

    private String phone;
    private String email;

    public User(UserBuilder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.address = builder.address;
        this.phone = builder.phone;
        this.email = builder.email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Builder pattern, for learning purposes
    /*
    It’s a self-referential generic — also called a recursive type bound.       T extends UserBuilder<T>
    This is used when you want methods in a superclass to return the type of the subclass,
    Makes all setter methods (setAge, setName, etc.) return the correct subclass type.
     */
    public static abstract class UserBuilder<T extends UserBuilder<T>> {
        private String name;
        private int age;
        private String gender;
        private String address;

        private String phone;
        private String email;

        public T setName(String name) {
            this.name = name;
            return self();
        }

        public T setAge(int age) {
            this.age = age;
            return self();
        }

        public T setGender(String gender) {
            this.gender = gender;
            return self();
        }

        public T setAddress(String address) {
            this.address = address;
            return self();
        }

        public T setPhone(String phone) {
            this.phone = phone;
            return self();
        }

        public T setEmail(String email) {
            this.email = email;
            return self();
        }

        protected abstract T self();

        public abstract User build();
    }
}
