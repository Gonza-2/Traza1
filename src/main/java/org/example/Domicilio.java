package org.example;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Domicilio {
    private Long id;
    private String calle;
    private Integer numero;
    private Integer cp; //codigo postal
    private Localidad localidad;
}
