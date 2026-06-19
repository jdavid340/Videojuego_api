package com.videojuego.backend.repository;

import com.videojuego.backend.model.VideoGame;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VideoGameRepository extends JpaRepository<VideoGame,Integer> {

    List<VideoGame> findByTitleContainingIgnoreCase(String title);

    boolean existsByTitle(String title);

    Optional<VideoGame> findByTitleIgnoreCase(String title);

    List<VideoGame> findByGenre(String genre);

    List<VideoGame> findByPlatformIgnoreCase(String platform);

    Optional<VideoGame> findBytitle(String name);
}
