package com.videojuego.backend.dto;

import com.videojuego.backend.model.VideoGame;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.springframework.security.web.savedrequest.FastHttpDateFormat.formatDate;


public class VideoGameResponse {
    private String title;
    private Double price;
    private String developer;
    private String formattedReleaseDate;
    private String stockStatus;

    public VideoGameResponse(VideoGame game) {
        this.title = game.getTitle();
        this.price = game.getPrice();
        this.developer = game.getDeveloper();
        this.formattedReleaseDate = formatReleaseDate(game.getReleaseDate());
        this.stockStatus = game.getStock() > 0 ? "Available" : "Sold Out";

    }

    private String formatReleaseDate(LocalDate releaseDate) {
        return releaseDate != null ?
                releaseDate.format(DateTimeFormatter.ofPattern("MMMM, dd, yyyy")) :
                "Coming Soon";
    }


    public String getDeveloper() {
        return developer;
    }

    public String getFormattedReleaseDate() {
        return formattedReleaseDate;
    }

    public Double getPrice() {
        return price;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public String getTitle() {
        return title;
    }
}
