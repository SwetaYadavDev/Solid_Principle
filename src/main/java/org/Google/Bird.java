package org.Google;
//3. Liskov Substitution Principle (LSP)
//
//Definition:
//Objects of a superclass should be replaceable with objects of a subclass without breaking the application.

class Bird {}
class FlyingBird extends Bird { void fly() {} }
class Sparrow extends FlyingBird {}
class Ostrich extends Bird {}
