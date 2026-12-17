package com.irctc.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.booking.request.BookingRequest;
import com.irctc.booking.response.BookingResponse;
import com.irctc.booking.services.BookingService;

@RestController
@RequestMapping("irctc/train")
public class BookingController {

	@Autowired
	BookingService bookingService;

	@PostMapping("booking")
	public BookingResponse book(@RequestBody BookingRequest bookingRequest) {
		BookingResponse response = bookingService.bookTicket(bookingRequest);
		return response;
	}
}
