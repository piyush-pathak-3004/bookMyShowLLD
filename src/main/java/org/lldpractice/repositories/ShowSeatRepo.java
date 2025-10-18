package org.lldpractice.repositories;

import org.lldpractice.models.ShowSeat;
import org.lldpractice.models.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepo extends JpaRepository<ShowSeat, Long> {
    List<ShowSeat> findByShowIDAndSeatIDIn(Long showId, List<Long> seatIds);

    @Modifying
    @Query("UPDATE ShowSeat s SET s.ticket = :ticket, s.showSeatType = 'BOOKED' WHERE s.id IN :ids")
    void bookShowSeatsBulk(@Param("ids") List<Long> ids, @Param("ticket") Ticket ticket);
}
