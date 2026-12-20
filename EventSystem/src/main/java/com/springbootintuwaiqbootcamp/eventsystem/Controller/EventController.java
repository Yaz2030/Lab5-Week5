package com.springbootintuwaiqbootcamp.eventsystem.Controller;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.springbootintuwaiqbootcamp.eventsystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event-system")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();
    private int nextID = 1;

    @PostMapping("/add-event")
    public ApiResponse addEvent(@RequestBody Event event){
        event.setID(String.valueOf(nextID));
        events.add(event);
        nextID++;
        return new ApiResponse("Added Successfully");
    }

    @GetMapping("/events")
    public ArrayList<Event> getAllEvents(){
        return events;
    }


    @PutMapping("/update-event/{index}")
    public ApiResponse updateEvent(@PathVariable int index,@RequestBody Event event){
        try {
            event.setID(events.get(index).getID());
            events.set(index, event);
            return new ApiResponse("Updated successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }
    }

    @DeleteMapping("/delete-event/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        try {
            events.remove(index);
            return new ApiResponse("Deleted successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }

    }

    @PutMapping("/change-capacity/{index}")
    public ApiResponse changeCapacity(@PathVariable int index, @RequestBody int capacity){
        events.get(index).setCapacity(capacity);
        return new ApiResponse("Capacity changed successfully");
    }

    @GetMapping("/event-by-id/{id}")
    public Event searchByID(@PathVariable String id){
        for (Event event : events){
            if (event.getID().equals(id)){
                return event;
            }
        }
        return null;
    }
}
