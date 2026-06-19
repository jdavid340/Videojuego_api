package com.videojuego.backend.service;

import com.videojuego.backend.dto.VideoGameAdminResponse;
import com.videojuego.backend.dto.VideoGameRequest;
import com.videojuego.backend.dto.VideoGameResponse;
import com.videojuego.backend.model.ERole;
import com.videojuego.backend.model.GameGenre;
import com.videojuego.backend.model.Role;
import com.videojuego.backend.model.VideoGame;
import com.videojuego.backend.repository.VideoGameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VideoGameService {

    @Autowired
    private VideoGameRepository videoGameRepository;

    // Buscar videojuegos que contengan el texto en el título (insensible a mayúsculas)
    public List<VideoGame> searchByTitle(String title) {
        return videoGameRepository.findByTitleContainingIgnoreCase(title);
    }

    // Actualizar un videojuego existente
    public Optional<VideoGame> updateVideoGame(Integer id, VideoGame videoGameDetails) {
        Optional<VideoGame> existingGame = videoGameRepository.findById(id);

        if (existingGame.isPresent()) {
            VideoGame gameToUpdate = existingGame.get();

            // Actualizar solo los campos no nulos
            if (videoGameDetails.getTitle() != null && !videoGameDetails.getTitle().isEmpty()) {
                gameToUpdate.setTitle(videoGameDetails.getTitle());
            }
            if (videoGameDetails.getPrice() != null && videoGameDetails.getPrice() > 0) {
                gameToUpdate.setPrice(videoGameDetails.getPrice());
            }
            if (videoGameDetails.getStock() != null && videoGameDetails.getStock() >= 0) {
                gameToUpdate.setStock(videoGameDetails.getStock());
            }
            if (videoGameDetails.getDeveloper() != null) {
                gameToUpdate.setDeveloper(videoGameDetails.getDeveloper());
            }
            if (videoGameDetails.getGenre() != null) {
                gameToUpdate.setGenre(videoGameDetails.getGenre());
            }
            if (videoGameDetails.getPlatform() != null) {
                gameToUpdate.setPlatform(videoGameDetails.getPlatform());
            }

            return Optional.of(videoGameRepository.save(gameToUpdate));
        }
        return Optional.empty();
    }

    // Eliminar un videojuego
    public boolean deleteVideoGame(Integer id) {
        Optional<VideoGame> game = videoGameRepository.findById(id);
        if (game.isPresent()) {
            videoGameRepository.delete(game.get());
            return true;
        }
        return false;
    }

    // Verificar si existe un videojuego con el mismo título
    public boolean existsByTitle(String title) {
        return videoGameRepository.existsByTitle(title);
    }

    // Crear un nuevo videojuego con validaciones
    public VideoGame createVideoGame(VideoGameRequest gameRequest) {
        // Validaciones
        if (gameRequest.getTitle() == null || gameRequest.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("El título del videojuego no puede estar vacío");
        }
        if (gameRequest.getPrice() == null || gameRequest.getPrice() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        if (gameRequest.getStock() == null || gameRequest.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        if (videoGameRepository.existsByTitle(gameRequest.getTitle())) {
            throw new IllegalArgumentException("Ya existe un videojuego con ese título");
        }

        VideoGame newGame = new VideoGame();
        newGame.setTitle(gameRequest.getTitle());
        newGame.setPrice(gameRequest.getPrice());
        newGame.setStock(gameRequest.getStock());
        newGame.setDeveloper(gameRequest.getDeveloper());
        newGame.setGenre(GameGenre.fromString(gameRequest.getGenre()));
        newGame.setPlatform(gameRequest.getPlatform());
        newGame.setReleaseDate(gameRequest.getReleaseDate());
        newGame.setRating(gameRequest.getRating());
        newGame.setDescription(gameRequest.getDescription());

        return videoGameRepository.save(newGame);
    }

    public List<?> getAllVideoGames(String role) {
        ERole userRole = ERole.valueOf(role.toUpperCase());
        return videoGameRepository.findAll()
                .stream()
                .map(game -> userRole.equals(ERole.ADMIN) || userRole.equals(ERole.EMPLOYEE)
                        ? new VideoGameAdminResponse(game)
                        : new VideoGameResponse(game))
                .collect(Collectors.toList());
    }


    private String getStockStatus(int stock) {
        return stock > 0 ? (stock > 10 ? "In Stock" : "Low Stock") : "Out of Stock";
    }

    // Buscar videojuego por título exacto
    public Optional<VideoGame> findByTitle(String title) {
        return videoGameRepository.findByTitleIgnoreCase(title);
    }

    // Métodos adicionales recomendados
    public List<VideoGame> findByGenre(String genre) {
        return videoGameRepository.findByGenre(genre);
    }

    public List<VideoGame> findByPlatform(String platform) {
        return videoGameRepository.findByPlatformIgnoreCase(platform);
    }

    public Optional<VideoGame> findByName(String name) {
        return videoGameRepository.findBytitle(name);
    }
}
