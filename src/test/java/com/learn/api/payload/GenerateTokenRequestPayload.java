package com.learn.api.payload;

import com.learn.api.utilities.ConfigReader;

public class GenerateTokenRequestPayload {

    public static GenerateToken generateTokenRequestPayload(){
        return new GenerateToken(
                ConfigReader.getProperty("auth.username"),
                ConfigReader.getProperty("auth.password")
        );
    }
}
