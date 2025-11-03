package com.example.demo.dto;

import com.example.demo.model.Comments;
import jakarta.persistence.OneToMany;

import java.util.List;

public class SolutionsDTO extends SuggestionDTO {
    private double avg;

    public double getAvg() {
        return avg;
    }

    public void setAvg(double avg) {
        this.avg = avg;
    }
}
