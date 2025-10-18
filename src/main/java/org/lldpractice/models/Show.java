package org.lldpractice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "shows")
public class Show extends BaseModel {
    @ManyToOne
    private Movie movie;
    private String startTime;
    private String endTime;
    @ManyToOne
    private Hall hall;
    @OneToMany(mappedBy = "show")
    List<ShowSeat> showSeats;
}
