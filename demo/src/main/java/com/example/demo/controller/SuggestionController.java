package com.example.demo.controller;

import com.example.demo.dto.SuggestionDTO;
import com.example.demo.model.Suggestion;
import com.example.demo.service.ImageUtils;
import com.example.demo.service.SuggestionMapper;
import com.example.demo.service.SuggestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/suggestion")
@CrossOrigin
public class SuggestionController {

   SuggestionMapper suggestionMapper;
    SuggestionRepository suggestionRepository;

    private static  String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "\\images\\";

    @Autowired
    public SuggestionController(SuggestionRepository suggestionRepository, SuggestionMapper suggestionMapper) {
        this.suggestionRepository = suggestionRepository;
        this.suggestionMapper = suggestionMapper;
    }

    @GetMapping("/getSuggestion/{id}")
    public ResponseEntity<SuggestionDTO> get(@PathVariable long id) throws IOException {
        Suggestion s = suggestionRepository.findById(id).orElse(null);
        if(s!=null)
            return new ResponseEntity<>(suggestionMapper.suggestionDto(s), HttpStatus.OK);
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/uploadSuggestion")
    public ResponseEntity<Suggestion> uploadSuggestionWithImage(
            @RequestPart("image") MultipartFile file,
            @RequestPart("suggestion") Suggestion s) {
        try {
            ImageUtils.uploadImage(file);
            s.setImagePath(file.getOriginalFilename());
            Suggestion suggestion = suggestionRepository.save(s);
            return new ResponseEntity<>(suggestion, HttpStatus.CREATED);
        } catch (IOException e) {
            System.out.println(e);
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
