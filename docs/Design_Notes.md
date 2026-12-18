
# LearnTrack Design Notes

## 1. Why ArrayList Instead of Array?

ArrayList provides dynamic resizing.

Unlike arrays, we do not need to define the size in advance.

Students, courses and enrollments can be added dynamically.

ArrayList also provides useful methods such as add(),
get(), remove() and size().

## 2. Where Did We Use Static Members?

IdGenerator contains static counters and static methods.

Static members belong to the class rather than individual
objects.

This allows us to generate IDs without creating an
IdGenerator object.

## 3. Where Did We Use Inheritance?

Student and Trainer extend Person.

Person contains common fields such as:

- ID
- First name
- Last name
- Email

Student and Trainer reuse these properties.

This reduces code duplication.

## 4. Where Did We Use Polymorphism?

Student overrides the getDisplayName() method inherited
from Person.

The overridden method provides student-specific output.

## 5. Where Did We Use Encapsulation?

Entity fields are private.

Public getters and setters provide controlled access
to object properties.

## 6. Why Separate Service Classes?

Service classes contain business logic.

Main.java handles console input and output.

Entity classes represent application data.

This separation makes the application easier to
understand, maintain and extend.

## 7. Exception Handling

EntityNotFoundException handles missing entities.

IllegalArgumentException handles invalid input and
business validation errors.

Try-catch blocks prevent the application from terminating
unexpectedly for handled errors.

## 8. Data Storage

ArrayList stores data in memory.

No database or permanent storage is implemented.
