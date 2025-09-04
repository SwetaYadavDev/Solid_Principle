package org.Google;

//5. Dependency Inversion Principle (DIP)
//
//Definition:
//High-level modules should not depend on low-level modules.
//Both should depend on abstractions (interfaces).


// ✅ Good: Depend on abstraction
interface Database {
    void connect();
}

class MySQLDatabase implements Database {
    public void connect() {}
}

class Application {
    Database db;
    Application(Database db) { this.db = db; }
    void start() { db.connect(); }
}