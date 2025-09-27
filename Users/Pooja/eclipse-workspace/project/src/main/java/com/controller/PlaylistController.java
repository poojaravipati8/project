package com.controller;

import com.model.Playlist;
import com.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@CrossOrigin(origins = "http://localhost:3000")
public class PlaylistController {

    @Autowired
    private PlaylistRepository playlistRepo;

    @GetMapping
    public List<Playlist> getAllPlaylists() {
        return playlistRepo.findAll();
    }

    @PostMapping
    public Playlist createPlaylist(@RequestBody Playlist playlist) {
        return playlistRepo.save(playlist);
    }
}
