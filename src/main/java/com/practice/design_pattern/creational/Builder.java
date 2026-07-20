package com.practice.design_pattern.creational;

public class Builder {
    public static void main(String[] args) {
        User user = new User.Builder()
                .id(1)
                .name("John")
                .email("john@gmail.com")
                .phone("9999999999")
                .build();
    }
}

class User {

    private int id;
    private String name;
    private String email;
    private String phone;

    private User(Builder builder) {
        id = builder.id;
        name = builder.name;
        email = builder.email;
        phone = builder.phone;
    }

    static class Builder {

        private int id;
        private String name;
        private String email;
        private String phone;

        Builder id(int id) {
            this.id = id;
            return this;
        }

        Builder name(String name) {
            this.name = name;
            return this;
        }

        Builder email(String email) {
            this.email = email;
            return this;
        }

        Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        User build() {
            return new User(this);
        }
    }
}

