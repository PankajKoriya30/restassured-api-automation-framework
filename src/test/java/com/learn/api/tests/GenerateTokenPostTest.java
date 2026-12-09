package com.learn.api.tests;

import com.learn.api.base.BaseTest;
import com.learn.api.client.ApiClientRequests;
import com.learn.api.constants.ApiEndpointsContants;
import com.learn.api.payload.GenerateTokenRequestPayload;
import com.learn.api.payload.GenerateTokenResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GenerateTokenPostTest extends BaseTest {

    @Test
    public static String generateToken() {

        Response response = ApiClientRequests.post(requestSpecification,
                GenerateTokenRequestPayload.generateTokenRequestPayload(),
                ApiEndpointsContants.AUTH_TOKEN);

        Assert.assertEquals(response.getStatusCode(), 200,
                "Token request failed. Status: " + response.statusLine()
                        + "; body: " + response.asString());

        GenerateTokenResponse generateTokenResponse = response.as(GenerateTokenResponse.class);
        String authToken = generateTokenResponse.getToken();

        Assert.assertNotNull(authToken,
                "Token is not generated successfully");
        Assert.assertFalse(authToken.trim().isEmpty(),
                "Token is empty");

        System.out.println("Token generated successfully");
        return authToken;
    }
}
