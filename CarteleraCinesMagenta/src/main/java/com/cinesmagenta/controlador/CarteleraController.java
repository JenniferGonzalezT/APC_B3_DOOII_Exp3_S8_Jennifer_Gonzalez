package com.cinesmagenta.controlador;

import com.cinesmagenta.dao.CarteleraDAO;
import com.cinesmagenta.modelo.Cartelera;
import java.sql.SQLException;
import java.util.List;

public class CarteleraController {

    private final CarteleraDAO dao = new CarteleraDAO();

    public boolean insertar(Cartelera cartelera) throws SQLException {
        return dao.insertar(cartelera);
    }

    public List<Cartelera> listar() throws SQLException {
        return dao.listar();
    }

    public boolean actualizar(Cartelera cartelera) throws SQLException {
        return dao.actualizar(cartelera);
    }

    public boolean eliminar(Integer id) throws SQLException {
        return dao.eliminar(id);
    }

    public List<Cartelera> buscarPorTitulo(String texto) throws SQLException {
        if (texto == null || texto.isBlank()) {
            return dao.listar();
        }
        return dao.buscarPorTitulo(texto);
    }

    public List<Cartelera> buscarPorGenero(String texto) throws SQLException {
        if (texto == null || texto.isBlank()) {
            return dao.listar();
        }
        return dao.buscarPorGenero(texto);
    }

    public List<Cartelera> buscarPorRangoAnio(Integer anio1, Integer anio2) throws SQLException {
        return dao.buscarPorRangoAnio(anio1, anio2);
    }
}
