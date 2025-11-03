package com.example.demo.service;

import com.example.demo.dto.SuggestionDTO;
import com.example.demo.model.Suggestion;
import org.mapstruct.Mapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SuggestionMapper {
    List<SuggestionDTO> recipesToDto(List<Suggestion> recipes);
    Suggestion recipeDTOtoRecipe(SuggestionDTO d);
default SuggestionDTO suggestionDto(Suggestion s) throws IOException {
    SuggestionDTO suggestionDTO=new SuggestionDTO();
    suggestionDTO.setId(s.getId());
    suggestionDTO.setContent(s.getContent());
    suggestionDTO.setExercise(s.getExercise());
    suggestionDTO.setPage(s.getPage());
    suggestionDTO.setSubSection(s.getSubSection());
    suggestionDTO.setUploadDate(s.getUploadDate());
   suggestionDTO.setImage(ImageUtils.getImage(s.getImagePath()));
    return suggestionDTO;

}
}
