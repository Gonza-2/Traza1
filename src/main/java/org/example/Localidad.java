package org.example;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Localidad {
    private Long id;
    private String nombre;
    private Provincia provincia;
    @Builder.Default
    @Setter(AccessLevel.NONE) // Evita que Lombok genere un setter para domicilios
    private Set<Domicilio> domicilios = new HashSet<>(); // Inicializamos directamente


    public void addDomicilio(Domicilio domicilio) {
        domicilios.add(domicilio);
        domicilio.setLocalidad(this);
    }
}
