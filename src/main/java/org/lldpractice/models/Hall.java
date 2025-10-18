package org.lldpractice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Hall extends BaseModel {
    private String name;
    @OneToMany(mappedBy = "hall")
    private List<Seat> seats;
    @ManyToOne
    private Theater theater;
    @OneToMany(mappedBy = "hall")
    private List<Show> shows;
}
