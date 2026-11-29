package uz.pdp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDTO {
    private Long id;
    private String title;
    private String isbn;
    private Integer publishYear;
    private Integer availableCopies;
    private String authorName;
}
