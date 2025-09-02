package com.hackerrank.gevents.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.gevents.model.Event;
import com.hackerrank.gevents.repository.EventRepository;

@RestController
public class EventController {

    @Autowired
    private  EventRepository eventRepository;

       @PostMapping("/events")
       public ResponseEntity<Event>createEvent(@RequestBody Event event){

               return ResponseEntity.status(HttpStatus.CREATED).body(eventRepository.save(event));
       }

       @GetMapping("/events")
       public ResponseEntity <List<Event>>getAllEvents(){
            List<Event>events=eventRepository.findAll(Sort.by(Sort.Direction.ASC,"id"));

            return  ResponseEntity.ok().body(events);
       }


       @GetMapping("/repos/{repoId}/events")
       public ResponseEntity<List<Event>>getEventByRepoId(@PathVariable("repoId") Integer repoId){
              Optional<Event>event=eventRepository.findById(repoId);

              if(!event.isPresent()){
                   return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
              }

              List<Event>allEvents=eventRepository.findByRepoIdOrderByIdAsc(repoId);

              return ResponseEntity.ok().body(allEvents);

       }

       @GetMapping("/events/{eventId}")
       public ResponseEntity<?>getEventById(@PathVariable("eventId") Integer eventId){

          Optional<Event>event=eventRepository.findById(eventId);

          if(!event.isPresent()){
              return ResponseEntity.notFound().build();
          }
          else{
               return ResponseEntity.status(200).body(event);
          }

       }



}
