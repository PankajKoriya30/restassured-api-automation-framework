package com.learn.api.tests;

import com.learn.api.base.BaseTest;
import com.learn.api.constants.ApiEndpointsContants;
import com.learn.api.payload.BookingRequestPayloadUsingPOJO;
import com.learn.api.payload.CreateBookingResponse;
import com.learn.api.utilities.ApiResponseValidator;
import com.learn.api.utils.ApiClientRequests;
import com.learn.api.utils.AuthUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class BookingDeleteTest extends BaseTest {

    @Test
    public void verifyDeleteBookingAPI() {

        Response createBookingResponse = ApiClientRequests.post(requestSpecification,
                BookingRequestPayloadUsingPOJO.createBookingRequestPayload(),
                ApiEndpointsContants.POST_BOOKING);

        ApiResponseValidator.validateResponseStatusCode(createBookingResponse, 200);

        CreateBookingResponse createBooking = createBookingResponse.as(CreateBookingResponse.class);
        int bookingId = createBooking.getBookingid();

        String authToken = AuthUtils.getToken();

        Response deleteBookingResponse = ApiClientRequests.delete(requestSpecification,
                ApiEndpointsContants.DELETE_BOOKING + bookingId,
                authToken);

        ApiResponseValidator.validateResponseStatusCode(deleteBookingResponse, 201);

        Response getBookingResponse = ApiClientRequests.get(requestSpecification,
                ApiEndpointsContants.GET_BOOKING_BY_ID + bookingId);

        ApiResponseValidator.validateResponseStatusCode(getBookingResponse, 404);

    }
}
