package com.videojuego.backend.dto;

import java.time.LocalDate;

import com.videojuego.backend.model.VideoGame;

public class VideoGameAdminResponse extends VideoGameResponse {
    private Integer id;
    private Integer stock;
    private LocalDate rawReleaseDate;
    private boolean needsRestock;


    public VideoGameAdminResponse(VideoGame game) {
        super(game);
        this.id = game.getId();
        this.stock = game.getStock();
        this.rawReleaseDate = game.getReleaseDate();
        this.needsRestock = game.getStock() < 5;

    }

    public Integer getId() { return id; }
    public Integer getStock() { return stock; }
    public LocalDate getRawReleaseDate() { return rawReleaseDate; }
    public boolean getNeedsRestock() { return needsRestock; }


}