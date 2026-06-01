package dto;

import com.github.javafaker.Faker;

public class AccountFactory {

    public static Account getAccount(String type, String industry, boolean copyAddress) {
        Faker faker = new Faker();
        return new Account(
                faker.company().name(),
                faker.phoneNumber().phoneNumber(),
                faker.internet().domainName(),
                faker.phoneNumber().phoneNumber(),
                faker.address().streetAddress(),
                faker.lorem().paragraph(),
                type,
                industry,
                faker.address().city(),
                faker.address().country(),
                faker.address().state(),
                faker.address().zipCode(),
                copyAddress,
                faker.internet().emailAddress(),
                faker.internet().emailAddress()
        );
    }
}
