package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public List<ServicioTuristico> crearServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica("Sabores de Puerto Varas", 2.5, 25000, 3));
        servicios.add(new RutaGastronomica("Dulces de Frutillar", 3, 30000, 5));
        servicios.add(new PaseoLacustre("Lago Todos los Santos", 4, 45000, "Catamarán"));
        servicios.add(new PaseoLacustre("Navegación Llanquihue", 2, 35000, "Lancha"));
        servicios.add(new ExcursionCultural("Historia de Frutillar", 3, 15000, "Museo Colonial Alemán"));
        servicios.add(new ExcursionCultural("Patrimonio de Puerto Varas", 2, 12000, "Iglesia del Sagrado Corazón"));
        return servicios;
    }
}