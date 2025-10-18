package org.lldpractice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel {
    private int seatNumber;
    private int r;
    private int col;
    @Enumerated(EnumType.STRING)
    private SeatType seatType;
    @ManyToOne
    private Hall hall;
}
