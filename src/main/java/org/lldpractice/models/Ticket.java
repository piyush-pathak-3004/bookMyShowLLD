package org.lldpractice.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Ticket extends BaseModel {
    private int amount;
    @ManyToOne
    User user;
    @ManyToOne
    Show show;
    @OneToMany(mappedBy = "ticket")
    List<ShowSeat> showSeatList;

    @Enumerated(EnumType.STRING)
    TicketStatus ticketStatus;

}
