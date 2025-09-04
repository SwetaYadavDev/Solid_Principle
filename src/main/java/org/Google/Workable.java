package org.Google;
//Definition:
//No client should be forced to depend on methods it does not use.
//Instead of one big interface, create smaller, more specific interfaces.

interface Workable { void work(); }
interface Eatable { void eat(); }

class Human implements Workable, Eatable {
    public void work() {}
    public void eat() {}
}

class Robot implements Workable {
    public void work() {}
}
