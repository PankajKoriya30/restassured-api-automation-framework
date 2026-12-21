package com.learn.api.tests;

import com.learn.api.base.BaseTest;
import com.learn.api.constants.ApiEndpointsContants;
import com.learn.api.payload.Booking;
import com.learn.api.payload.BookingRequestPayloadUsingPOJO;
import com.learn.api.payload.CreateBookingResponse;
import com.learn.api.payload.PatchBookingRequestPayloadUsingMap;
import com.learn.api.utilities.ApiResponseValidator;
import com.learn.api.utils.ApiClientRequests;
import com.learn.api.utils.AuthUtils;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class BookingPatchTest extends BaseTest {

    @Test
    public void verifyPatchBookingAPI(){

        String authToken = AuthUtils.getToken();

        Response postBookingResponse = ApiClientRequests.post(requestSpecification,
                BookingRequestPayloadUsingPOJO.createBookingRequestPayload(),
                ApiEndpointsContants.POST_BOOKING);

        ApiResponseValidator.validateResponseStatusCode(postBookingResponse, 200);

        CreateBookingResponse createBookingResponse = postBookingResponse.as(CreateBookingResponse.class);
        int bookingId = createBookingResponse.getBookingid();
        int ExpectedTotalPrice = createBookingResponse.getBooking().getTotalprice();

        Assert.assertTrue(bookingId > 0, "Booking ID is not valid. Booking ID: " + bookingId);

        Response patchBookingResponse = ApiClientRequests.patch(requestSpecification,
                PatchBookingRequestPayloadUsingMap.patchBookingRequestPayload(),
                ApiEndpointsContants.PATCH_BOOKING + bookingId,
                authToken);
        ApiResponseValidator.validateResponseStatusCode(patchBookingResponse, 200);
        Booking updatedBooking = patchBookingResponse.as(Booking.class);

        // Validate the updated fields first name and last name
        Map<String, Object> patchPayload = PatchBookingRequestPayloadUsingMap.patchBookingRequestPayload();

        Assert.assertEquals(updatedBooking.getFirstname(),
                patchPayload.get("firstname"),
                "First name is not updated correctly");
        Assert.assertEquals(updatedBooking.getLastname(),
                patchPayload.get("lastname"),
                "Last name is not updated correctly");

        // Validate the other fields remain unchanged
        Assert.assertEquals(updatedBooking.getTotalprice(),
                ExpectedTotalPrice,
                "Total price should remain unchanged");
    }
}