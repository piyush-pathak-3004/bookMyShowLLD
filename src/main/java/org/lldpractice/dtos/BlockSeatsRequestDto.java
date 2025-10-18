package org.lldpractice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BlockSeatsRequestDto {
    private long showId;
    private List<Long> seatId;
    private long userId;
}
