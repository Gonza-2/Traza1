package org.example;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode (of = "id")

public class Pais {
    private Long id;
    private String nombre;
    @Builder.Default
    @Setter(AccessLevel.NONE)
    private Set<Provincia> provincias = new HashSet<>();


    public void addProvincia(Provincia provincia){
        provincias.add(provincia);
        provincia.setPais(this);
    }
}
