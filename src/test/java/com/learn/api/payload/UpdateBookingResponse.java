package com.learn.api.payload;

public class UpdateBookingResponse {

    private Booking booking;

    public UpdateBookingResponse() {
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
