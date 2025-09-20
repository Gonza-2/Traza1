package org.example;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
@ToString(exclude = "sucursales") // Excluimos sucursales del toString para evitar recursividad
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Integer cuil;
    @Builder.Default
    private Set<Sucursal> sucursales = new HashSet<>();


    public void addSucursal(Sucursal sucursal) {
        this.sucursales.add(sucursal);
    }

    public void actualizarDatos(Long nuevoId, String nuevoNombre, String nuevaRazonSocial, Integer nuevoCuil) {
        if (nuevoId != null) {
            this.id = nuevoId;
        }
        if (nuevoNombre != null) {
            this.nombre = nuevoNombre;
        }
        if (nuevaRazonSocial != null) {
            this.razonSocial = nuevaRazonSocial;
        }
        if (nuevoCuil != null) {
            this.cuil = nuevoCuil;
        }
    }
}
