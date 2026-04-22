package seng201.team0.services;

public class SetUpService {

    public boolean isValidGuildName(String name) {
        return name.length() >= 5 && name.length() <= 15;
    }


}
