package com.videojuego.backend.controller;

import com.videojuego.backend.service.VideoGameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/game")
public class VideoGameController {

    @Autowired
    private VideoGameService videoGameService;

    @GetMapping("/{role}")
    public ResponseEntity<?> getGames(@PathVariable String role){
        return ResponseEntity.ok().body(videoGameService.getAllVideoGames(role));
    }

}
