# Game Library Assignment

This is the game library assignment for week 1 of Java Advanced. I did
something un-conventional, and initialised the "database" in the constructor
for the service, this is because I did not want to complicate this assignment
by adding a whole database driver, or another layer of abstraction. I have used
optionals, as the errors were quite limited. I would have used Results or
Exceptions if the errors where more complicated.

## How to run the app

```sh
$ ./mvnw spring-boot:run
```

## Testing the app

You can test the app using the Swagger UI, hosted in
<http://localhost:8080/swagger-ui.html>.
