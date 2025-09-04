package org.Google;

//Definition:
//Classes should be open for extension but closed for modification.
//You should be able to add new functionality without changing existing code.

interface Shape {
    double area();
}

class Circle implements Shape {
    double radius;
    public double area() { return Math.PI * radius * radius; }
}

class AreaCalculator {
    double calculateArea(Shape shape) {
        return shape.area();
    }
}
