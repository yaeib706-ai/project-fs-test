package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Solutions extends Suggestion{
    public Solutions(Long id, int page, int exercise, int section, int subSection, String content, LocalDate uploadDate, Users user,Books book, double avg,List<Comments> comments,String imagePath) {
        super(id, page, exercise, section, subSection, content, uploadDate, user,book,imagePath);
        this.avg = avg;
        this.comments = comments;
    }

    public Solutions() {
    }

    public Solutions(double avg) {
        this.avg = avg;
    }

    private double avg;

    @OneToMany(mappedBy = "solution")
    private List<Comments> comments;

    public double getAvg() {
        return avg;
    }

    public void setAvg(double avg) {
        this.avg = avg;
    }

    public List<Comments> getComments() {
        return comments;
    }
    public void setComments(List<Comments> comments) {
        this.comments = comments;
    }
}

