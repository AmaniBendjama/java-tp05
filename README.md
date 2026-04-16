# Shape Calculator

A simple shape calculator program that allows users to calculate the area and perimeter of different shapes such as circles, rectangles, and triangles. The program demonstrates Object-Oriented Programming principles including abstract classes, interfaces, and polymorphism.

## Features

- Define an abstract class `Shape` with abstract methods `area()` and `perimeter()`
- Create concrete subclasses `Circle`, `Rectangle`, and `Triangle` that extend the `Shape` class and implement the `area()` and `perimeter()` methods
- Define an interface `Drawable` with a default method `draw()` that prints "Drawing a shape"
- Implement the `Drawable` interface in the `Circle`, `Rectangle`, and `Triangle` classes, overriding the `draw()` method to print the specific shape being drawn
- Allow the user to choose which shape to calculate the area and perimeter for, and display the results
- Implement error handling to handle invalid inputs or calculations
