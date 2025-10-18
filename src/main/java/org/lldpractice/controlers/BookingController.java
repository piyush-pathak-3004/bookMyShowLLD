package org.lldpractice.controlers;

import org.lldpractice.dtos.BlockSeatsRequestDto;
import org.lldpractice.services.IBookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/booking")
public class BookingController {
    private final IBookingService bookingService;

    public BookingController(IBookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/block")
    public boolean blockShowSeat(@RequestBody BlockSeatsRequestDto blockSeatsRequestDto) {
        return bookingService.blockSeat(blockSeatsRequestDto.getShowId(), blockSeatsRequestDto.getSeatId(), blockSeatsRequestDto.getUserId());
    }

    @DeleteMapping
    public void clearAllSeatLocks() {
        bookingService.clearAllBlockSeat();
    }


}
