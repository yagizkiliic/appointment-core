# Appointment Core

A Java appointment scheduler for barbershops. It prevents overlapping
bookings for the same barber, allows back-to-back appointments, and frees
a time slot when an appointment is cancelled.

## Run the tests

Requires JDK 23 and Maven.

    mvn test

## Run the demo

    mvn compile
    java -cp target/classes Main

The demo shows a conflicting booking being rejected, the original booking
being cancelled, and the freed slot being booked again.