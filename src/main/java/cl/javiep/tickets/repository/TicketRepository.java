package cl.javiep.tickets.repository;

import cl.javiep.tickets.model.Ticket;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TicketRepository {
    List<Ticket> tickets;

    long currentId = 1L;

    public TicketRepository() {
        tickets = new ArrayList<>();
        tickets.add(new Ticket(currentId++, "Ticket 1", "Ticket 1", "NEW",LocalDateTime.now(),null,null));
        tickets.add(new Ticket(currentId++, "Ticket2", "Ticker 2", "NEW",LocalDateTime.now(),null,null));
    }

    public List<Ticket> getAll() {
        return tickets;
    }

    public Ticket save(Ticket newTicket){
        newTicket.setId(currentId++);
        tickets.add(newTicket);
        return newTicket;
    }

    public boolean existsByTitle (String aTitle) {
        for (Ticket ticket : tickets) {
            if (ticket.getTitle().equals(aTitle)) {
                return true;
            }
        }
        return false;
    }
}
