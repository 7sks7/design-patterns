package com.practice.design_pattern.solid.DIP;

//High-level modules should not depend on low-level modules. Both should depend on abstractions.

class MySQLDatabase {
    void save(String data){
    }
}

//UserService is tightly coupled to MySQL.
//Why is this bad?
//High-level module → UserService (contains business logic: creating users)
//Low-level module → MySQLDatabase (handles database operations)
//Business logic should not know which database is being used.
class UserService {
    MySQLDatabase database =
            new MySQLDatabase();

    void createUser(String user){
        database.save(user);

    }
}

//FIX
interface Database {
    void save(String data);
}

class MySQLDatabaseNew
        implements Database {

    public void save(String data){
        System.out.println("MYSQL db saving.....");
    }
}

class MongoDatabase
        implements Database {

    public void save(String data){
        System.out.println("MangoDB saving.....");
    }
}

class UserServiceNew {

    private Database database;
    UserServiceNew(Database database){
        this.database = database;
    }

    void createUser(String user){
        database.save(user);
    }
}
