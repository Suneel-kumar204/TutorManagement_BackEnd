
package com.tutor.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "Tutor_Project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tutor {

    @Id
    @SequenceGenerator(
        name = "tutor_seq_data",
        sequenceName = "tutor_seq_data",
        initialValue = 10001,
        allocationSize = 1
    )
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "tutor_seq_data"
    )
    @Column(name = "tutor_id")
    private long tutor_id;

    @Column(name = "Name", nullable = false, length = 50)
    private String name;

    @Column(name = "phoneNumber", nullable = false, length = 10)
    private String phonenumber;

    @Column(name = "Course", nullable = false, length = 100)
    private String course;
}
