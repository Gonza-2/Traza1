package org.example;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Empresa> empresas = new ArrayList<>();

    public static void main(String[] args) {

        Pais argentina = Pais.builder()
                .id(1L)
                .nombre("Argentina")
                .build();

        Provincia buenosAires = Provincia.builder()
                .id(1L)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();
        argentina.addProvincia(buenosAires);

        Localidad caba = Localidad.builder()
                .id(1L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();
        buenosAires.addLocalidad(caba);

        Domicilio domicilioCaba = Domicilio.builder()
                .id(1L)
                .calle("Azcuenaga")
                .numero(125)
                .cp(5055)
                .localidad(caba)
                .build();

        Localidad laPlata = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();
        buenosAires.addLocalidad(laPlata);

        Domicilio domicilioLaPlata = Domicilio.builder()
                .id(2L)
                .calle("Gutierrez")
                .numero(112)
                .cp(3003)
                .localidad(laPlata)
                .build();

        Provincia cordoba = Provincia.builder()
                .id(2L)
                .nombre("Córdoba")
                .pais(argentina)
                .build();
        argentina.addProvincia(cordoba);

        Localidad cordobaCapital = Localidad.builder()
                .id(1L)
                .nombre("Cordoba Capital")
                .provincia(cordoba)
                .build();
        cordoba.addLocalidad(cordobaCapital);

        Domicilio domicilioCordobaCapital = Domicilio.builder()
                .id(1L)
                .calle("Vargas")
                .numero(312)
                .cp(4014)
                .localidad(cordobaCapital)
                .build();

        Localidad villaCarlosPaz = Localidad.builder()
                .id(2L)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();
        cordoba.addLocalidad(villaCarlosPaz);

        Domicilio domicilioVillaCarlosPaz = Domicilio.builder()
                .id(2L)
                .calle("Balcarce")
                .numero(110)
                .cp(2021)
                .localidad(villaCarlosPaz)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal CABA")
                .horarioApertura("09:00")
                .horarioCierre("20:00")
                .domicilio(domicilioCaba)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal La Plata")
                .horarioApertura("09:00")
                .horarioCierre("20:00")
                .domicilio(domicilioLaPlata)
                .build();

        Sucursal sucursal3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal Córdoba Capital")
                .horarioApertura("09:00")
                .horarioCierre("20:00")
                .domicilio(domicilioCordobaCapital)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal Villa Carlos Paz")
                .horarioApertura("09:00")
                .horarioCierre("20:00")
                .domicilio(domicilioVillaCarlosPaz)
                .build();

        Empresa empresa1 = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1")
                .razonSocial("Razon Social 1")
                .cuil(2046002484)
                .build();

        empresa1.addSucursal(sucursal1);
        empresa1.addSucursal(sucursal2);

        Empresa empresa2 = Empresa.builder()
                .id(2L)
                .nombre("Empresa 2")
                .razonSocial("Razon Social 2")
                .cuil(2027080544)
                .build();

        empresa2.addSucursal(sucursal3);
        empresa2.addSucursal(sucursal4);

        empresas.add(empresa1);
        empresas.add(empresa2);

        System.out.println("Empresas: ");
        for (Empresa empresa : empresas) {
            System.out.println(empresa.getNombre() + " - " + empresa.getRazonSocial());
            for (Sucursal sucursal : empresa.getSucursales()) {
                System.out.println("\t" + sucursal.getNombre() + ", Domicilio: " +
                        sucursal.getDomicilio().getCalle() + " " + sucursal.getDomicilio().getNumero());
            }
        }

        //pruebas

        Empresa empresaEncontrada = buscarEmpresaPorId(2L);
        if (empresaEncontrada != null) {
            System.out.println("empresa encontrada: " + empresaEncontrada);
        }

        Empresa empresaEncontradaxnombre = buscarEmpresaPorNombre("Empresa 1");
        if (empresaEncontradaxnombre != null) {
            System.out.println("empresa encontrada: " + empresaEncontradaxnombre);
        }

        actualizarDatosEmpresa(2L, 10L, null, null, null);

        eliminarEmpresa(1L);
        System.out.println("Empresas restantes: " + empresas);

        //fin pruebas
    }

    //para buscar empresa por id

    public static Empresa buscarEmpresaPorId(Long id) {
        for (Empresa empresa : empresas) {
            if (empresa.getId().equals(id)) {
                return empresa;
            }
        }
        System.out.println("Empresa con ID " + id + " no encontrada.");
        return null;
    }

    //para buscar empresa por nombre

    public static Empresa buscarEmpresaPorNombre(String nombre) {
        for (Empresa empresa : empresas) {
            if (empresa.getNombre().equalsIgnoreCase(nombre)) {
                return empresa;
            }
        }
        System.out.println("Empresa con nombre: " + nombre + " no encontrada.");
        return null;
    }

    //para actualizar datos de empresa

    public static void actualizarDatosEmpresa(Long id, Long nuevoId, String nuevoNombre, String nuevaRazonSocial, Integer nuevoCuil) {
        Empresa empresa = buscarEmpresaPorId(id);
        if (empresa != null) {
            empresa.actualizarDatos(nuevoId, nuevoNombre, nuevaRazonSocial, nuevoCuil);
            System.out.println("Datos actualizados para la empresa: " + empresa.getNombre());
        } else {
            System.out.println("No se encontró la empresa con ID: " + id);
        }
    }

    //para eliminar una empresa

    public static void eliminarEmpresa(Long id) {
        Empresa empresa = buscarEmpresaPorId(id);
        if (empresa != null) {
            empresas.remove(empresa);
        }
    }
}
