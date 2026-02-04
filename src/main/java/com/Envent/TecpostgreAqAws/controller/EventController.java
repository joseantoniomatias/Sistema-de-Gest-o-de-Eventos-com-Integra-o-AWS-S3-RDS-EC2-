package com.Envent.TecpostgreAqAws.controller;
import com.Envent.TecpostgreAqAws.dto.EventRequestDTO;
import com.Envent.TecpostgreAqAws.domain.event.Event;
import com.Envent.TecpostgreAqAws.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
/*
Performance: Seu banco não vai travar tentando ler milhares de linhas.

Flexibilidade: O usuário pode filtrar por nome ou data.

UX (User Experience): O front-end agora sabe exatamente quantas páginas existem
 */
@RestController
@RequestMapping("/api/event")
public class EventController {
    @Autowired
    private EventService eventService;

    //Como você envia uma imagem via S3, o navegador não envia um JSON comum, ele envia um formulário com arquivos
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Event> create(
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("date") Long date,
            @RequestParam("city") String city,
            @RequestParam("state") String state,
            @RequestParam("remote") Boolean remote,
            @RequestParam("eventUrl") String eventUrl,
            @RequestParam(value = "image", required = false) MultipartFile image) {

        EventRequestDTO eventRequestDTO = new EventRequestDTO(title, description, date, city, state, remote, eventUrl, image);
        Event newEvent = this.eventService.createEvent(eventRequestDTO);
        return ResponseEntity.ok(newEvent);
    }
    @GetMapping
    public ResponseEntity<Page<Event>> getEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title,
            // : Isso garante que, se você enviar uma data na URL (ex: ?date=2024-12-31), o Spring consiga converter o texto em um objeto Date do Java sem erro.
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date) {

        // Chamando o novo método do seu Service
        Page<Event> events = eventService.getEvents(page, size, title, date);
        return ResponseEntity.ok(events);
    }
}

 /*
    @Autowired
    private EventService eventService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Event> create(@ModelAttribute EventRequestDTO body) {
        // Agora o Spring vai conseguir casar os campos do formulário com o DTO
        Event newEvent = this.eventService.createEvent(body);
        return ResponseEntity.ok(newEvent);
    }
    @GetMapping
    public ResponseEntity<List<Event>> getAll() {
        List<Event> events = this.eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }
}



  */