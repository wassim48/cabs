# Cabs

Cabs is a team project for managing practices and appointments. This fork contains Spring Boot contributions in account management and ratings.

## Local configuration

Run with Java 21, Spring Boot 4.2 and PostgreSQL. Set SPRING_MAIL_HOST and SPRING_MAIL_PORT to the SMTP service for appointment notifications. Set SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME, and SPRING_DATASOURCE_PASSWORD for a local database. Set the application properties app.secretKey and app.expirationTime in an external configuration file. Use a random JWT key of at least 32 bytes and set the expiry in milliseconds.

The API creates an initial platform administrator only when CABS_BOOTSTRAP_ADMIN_ENABLED is true and there is no platform administrator. Supply CABS_BOOTSTRAP_ADMIN_EMAIL and CABS_BOOTSTRAP_ADMIN_PASSWORD for first startup, then turn off bootstrapping.

For an existing installation, disable or reset any accounts created by the earlier administrator seeder. Rotate any shared database credentials and JWT keys that were stored in repository configuration, and have users sign in again after rotating the signing key.
