package org.example;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode (of = "id")

public class Sucursal {
    private Long id;
    private String nombre;
    private String horarioApertura;
    private String horarioCierre;
    private Domicilio domicilio;
}
