# RideWise

RideWise is a console-based ride-hailing application built in Java that simulates the core workflow of a ride booking platform. The system allows riders and drivers to register, request rides, match riders with drivers using pluggable driver-matching strategies, calculate fares using configurable pricing strategies, process payments, and track ride lifecycle states.

The project follows object-oriented design principles and leverages the Strategy Pattern to support interchangeable ride-matching and fare-calculation algorithms. A layered architecture with models, repositories, services, and strategies ensures low coupling, maintainability, and ease of extension.

## Features

* Rider registration
* Driver registration
* View available drivers
* Ride request and driver assignment
* Multiple driver matching strategies
* Multiple fare calculation strategies
* Ride status tracking (REQUESTED, ASSIGNED, COMPLETED, CANCELLED)
* Payment processing with fare receipts
* Console-based interactive menu

## Design Highlights

* Strategy Pattern for ride matching and fare calculation
* Dependency Inversion Principle (DIP)
* Open/Closed Principle (OCP)
* Composition over Inheritance
* Service-oriented architecture
* Easily extensible domain model

This project serves as a practical demonstration of Low-Level Design (LLD) concepts and clean object-oriented programming in Java.
