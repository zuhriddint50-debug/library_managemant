package uz.pdp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kitob nomi kiritilishi shart")
    private String title;

    @NotBlank(message = "ISBN kiritilishi shart")
    @Column(unique = true)
    private String isbn;

    @NotNull(message = "Nashr yili kiritilishi shart")
    @Min(value = 1000, message = "Nashr yili noto'g'ri")
    private Integer publishYear;

    @NotNull(message = "Kitob nusxalari soni kiritilishi shart")
    @Min(value = 0, message = "Kitob nusxasi manfiy bo'lishi mumkin emas")
    private Integer availableCopies;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
}
