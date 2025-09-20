package org.example;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Provincia {
    private Long id;
    private String nombre;
    private Pais pais;
    @Builder.Default
    @Setter(AccessLevel.NONE)
    private Set<Localidad> localidades = new HashSet<>();


    public void addLocalidad(Localidad localidad){
        localidades.add(localidad);
        localidad.setProvincia(this);
    }
}
