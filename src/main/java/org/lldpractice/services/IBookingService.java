package org.lldpractice.services;

import org.lldpractice.models.Ticket;

import java.util.List;
import java.util.Optional;


public interface IBookingService {
    boolean blockSeat(long showId, List<Long> seatIds, long userId);
    Optional<Ticket> bookSeat(long showId, List<Long> seatIds, long userId);
    void clearAllBlockSeat();
}
