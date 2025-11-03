package com.example.demo.service;

import com.example.demo.dto.SolutionsDTO;
import com.example.demo.dto.SuggestionDTO;
import com.example.demo.model.Solutions;
import com.example.demo.model.Suggestion;
import org.mapstruct.Mapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SolutionsMapper {
    List<SolutionsDTO> recipesToDto(List<Solutions> recipes);
    Solutions recipeDTOtoRecipe(SolutionsDTO d);
    default SolutionsDTO solutionsDTO(Solutions s)throws IOException {
       SolutionsDTO solutionsDTO=new SolutionsDTO();
        solutionsDTO.setId(s.getId());
        solutionsDTO.setContent(s.getContent());
        solutionsDTO.setExercise(s.getExercise());
        solutionsDTO.setPage(s.getPage());
        solutionsDTO.setSubSection(s.getSubSection());
        solutionsDTO.setUploadDate(s.getUploadDate());
        solutionsDTO.setAvg(s.getAvg());
        solutionsDTO.setImage(ImageUtils.getImage(s.getImagePath()));
        return solutionsDTO;
    }
}
