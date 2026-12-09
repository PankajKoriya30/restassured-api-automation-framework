package com.learn.api.tests;

import com.learn.api.base.BaseTest;
import com.learn.api.client.ApiClientRequests;
import com.learn.api.constants.ApiEndpointsContants;
import com.learn.api.payload.Booking;
import com.learn.api.payload.BookingRequestPayloadUsingPOJO;
import com.learn.api.payload.UpdateBookingResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingPutTest extends BaseTest {

    @Test
    public void verifyUpdateBookingAPI(){

        String authToken = GenerateTokenPostTest.generateToken();
        Response response = ApiClientRequests.put(requestSpecification,
                BookingRequestPayloadUsingPOJO.bookingRequestPayload(),
                ApiEndpointsContants.PUT_BOOKING,
                authToken);

        System.out.println("Status: " + response.statusLine());
        System.out.println("Content-Type: " + response.getContentType());
        System.out.println("Body: " + response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "PUT failed. Content-Type: " + response.getContentType()
                        + "; response body: " + response.asString());

        Booking updateBookingResponse = response.as(Booking.class);

        //Validate the field firstname using POJO
        Assert.assertEquals(updateBookingResponse.getFirstname(),
                BookingRequestPayloadUsingPOJO.bookingRequestPayload().getFirstname(),
                "Firstname is not matching with the expected value");

        //Validate the field lastname using POJO
        Assert.assertEquals(updateBookingResponse.getLastname(),
                BookingRequestPayloadUsingPOJO.bookingRequestPayload().getLastname(),
                "Last  name is not matching with the expected value");

        Assert.assertEquals(response.getStatusCode(), 200,
                "Status code is not matching with the expected code");
    }
}
