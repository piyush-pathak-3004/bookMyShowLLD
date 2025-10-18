package org.lldpractice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel {
    String name;

    @OneToMany(mappedBy = "user")
    List<Ticket> ticketList;
}
