package com.learn.api.utils;

import com.learn.api.base.BaseTest;
import com.learn.api.constants.ApiEndpointsContants;
import com.learn.api.payload.GenerateTokenRequestPayload;
import com.learn.api.payload.GenerateTokenResponse;
import com.learn.api.utilities.ApiResponseValidator;
import io.restassured.response.Response;

public class AuthUtils extends BaseTest {

    public static String getToken(){

        Response response = ApiClientRequests.post(requestSpecification,
                GenerateTokenRequestPayload.generateTokenRequestPayload(),
                ApiEndpointsContants.AUTH_TOKEN);

        ApiResponseValidator.validateResponseStatusCode(
                response,
                200
        );

        GenerateTokenResponse generateTokenResponse = response.as(GenerateTokenResponse.class);
        return generateTokenResponse.getToken();



    }
}
