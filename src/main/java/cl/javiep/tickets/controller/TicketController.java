package cl.javiep.tickets.controller;

import cl.javiep.tickets.model.Ticket;
import cl.javiep.tickets.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private TicketService service;
    //Inyeccion de dependencias
    public TicketController(TicketService service){
        this.service = service;
    }
    //Mapeo
    @GetMapping
    public List<Ticket> getAllTickets(){
        return this.service.getTickets();
    }

    @PostMapping
    public Ticket create(@RequestBody Ticket ticket ){
        Ticket created = this.service.create(ticket);
        if (created != null){
            return created;
        }
        return null;
    }
}
