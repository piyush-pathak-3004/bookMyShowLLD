package org.lldpractice.services;

import org.lldpractice.models.*;
import org.lldpractice.repositories.ShowRepo;
import org.lldpractice.repositories.ShowSeatRepo;
import org.lldpractice.repositories.TicketRepo;
import org.lldpractice.repositories.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService implements IBookingService {
    private final ICacheService redisService;
    private final ShowSeatRepo showSeatRepo;
    private final UserRepo userRepo;
    private final ShowRepo showRepo;
    private final TicketRepo ticketRepo;


    BookingService(ICacheService redisService, ShowSeatRepo showSeatRepo, UserRepo userRepo1, ShowRepo showRepo, TicketRepo ticketRepo) {
        this.redisService = redisService;
        this.showSeatRepo = showSeatRepo;
        this.userRepo = userRepo1;
        this.showRepo = showRepo;
        this.ticketRepo = ticketRepo;
    }

    @Override
    public boolean blockSeat(long showId, List<Long> seatIds, long userId) {

        System.out.println("Inside blockSeat method.....");
        redisService.getAllKeysAndValues();

        // check in db if seats are booked or not
        List<ShowSeat> showSeats = showSeatRepo.findByShowIDAndSeatIDIn(showId, seatIds);
        for(ShowSeat seat: showSeats) {
            if(seat.getShowSeatType().equals(ShowSeatType.BOOKED)) return false;
        }


        // check in redis if it is locked or not

        for(ShowSeat seat: showSeats) {
            String status = (String) redisService.get("seatId-"+seat.getID()+"-userId-"+userId);

            // if status is not null and the user who has locked the seat is the same user then continue
            if(status != null) {
                return false;
            }
        }


        for(ShowSeat seat: showSeats) {
            redisService.set("seatId-"+seat.getID()+"-userId-"+userId, "LOCKED");
        }

        System.out.println("Printing cache after logic");
        redisService.getAllKeysAndValues();

        return true;
    }

    @Override
    public Optional<Ticket> bookSeat(long showId, List<Long> showSeatIds, long userId) {

        for(long showSeatId: showSeatIds) {
            String key = "seatId-"+showSeatId+"-userId-"+userId;
            String value = redisService.get(key).toString();
            if(value == null) return Optional.empty();
        }

        // get User
        User user = userRepo.findById(userId).get();
        // get show
        Show show = showRepo.findById(showId).get();

        Ticket t = generateTicket(user, show, showSeatIds);
        return Optional.of(t);
    }

    private Ticket generateTicket(User user, Show show, List<Long> showSeatIds) {
        Ticket ticket = new Ticket();
        ticket.setUser(user);
        ticket.setShow(show);
        ticket.setTicketStatus(TicketStatus.BOOKED);

        ticket = ticketRepo.save(ticket);

        showSeatRepo.bookShowSeatsBulk(showSeatIds, ticket);

        return ticket;
    }

    @Override
    public void clearAllBlockSeat() {
        redisService.deleteAll();
    }
}
