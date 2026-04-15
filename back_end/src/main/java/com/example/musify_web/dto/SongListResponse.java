package com.example.musify_web.dto;
import java.util.List;

import com.example.musify_web.document.Song;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SongListResponse {
    
    private Boolean success;
    private List<Song> songs;
}
