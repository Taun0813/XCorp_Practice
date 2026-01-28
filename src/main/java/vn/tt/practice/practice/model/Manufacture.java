package vn.tt.practice.practice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "manufactures")
public class Manufacture {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String address;

    @OneToMany(mappedBy = "manufacture", fetch = FetchType.LAZY)
    private List<Car> cars = new ArrayList<>();

    @Version
    private Long version;
}
