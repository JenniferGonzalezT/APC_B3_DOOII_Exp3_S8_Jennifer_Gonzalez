package com.cinesmagenta.dao;

import com.cinesmagenta.modelo.Cartelera;
import com.cinesmagenta.modelo.Genero;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarteleraDAO {

    public boolean insertar(Cartelera cartelera) throws SQLException {
        String sql = "INSERT INTO CARTELERA (titulo, director, anio, duracion, genero) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, cartelera.getTitulo());
            ps.setString(2, cartelera.getDirector());
            ps.setInt(3, cartelera.getAnio());
            ps.setInt(4, cartelera.getDuracion());
            ps.setString(5, cartelera.getGenero().getNombre());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    public List<Cartelera> listar() throws SQLException {
        List<Cartelera> peliculas = new ArrayList<>();
        String sql = "SELECT * FROM CARTELERA ORDER BY id";

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                peliculas.add(mapearResultSet(rs));
            }

        }

        return peliculas;
    }

    public boolean actualizar(Cartelera cartelera) throws SQLException {
        String sql = "UPDATE CARTELERA SET titulo = ?, director = ?, anio = ?, duracion = ?, genero = ? WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, cartelera.getTitulo());
            ps.setString(2, cartelera.getDirector());
            ps.setInt(3, cartelera.getAnio());
            ps.setInt(4, cartelera.getDuracion());
            ps.setString(5, cartelera.getGenero().getNombre());
            ps.setInt(6, cartelera.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM CARTELERA WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    public List<Cartelera> buscarPorTitulo(String texto) throws SQLException {
        List<Cartelera> peliculas = new ArrayList<>();
        String sql = "SELECT * FROM CARTELERA WHERE titulo LIKE ? ORDER BY titulo";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    peliculas.add(mapearResultSet(rs));
                }
            }

        }

        return peliculas;
    }

    public List<Cartelera> buscarPorGenero(String texto)  throws SQLException {
        List<Cartelera> peliculas = new ArrayList<>();
        String sql = "SELECT * FROM CARTELERA WHERE genero LIKE ? ORDER BY id";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    peliculas.add(mapearResultSet(rs));
                }
            }

        }

        return peliculas;
    }

    public List<Cartelera> buscarPorRangoAnio(int anio1, int anio2)  throws SQLException {
        List<Cartelera> peliculas = new ArrayList<>();
        String sql = "SELECT * FROM CARTELERA WHERE anio BETWEEN ? AND ? ORDER BY anio";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, anio1);
            ps.setInt(2, anio2);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    peliculas.add(mapearResultSet(rs));
                }
            }

        }

        return peliculas;
    }

    private Cartelera mapearResultSet(ResultSet rs) throws SQLException {
        Cartelera cartelera = new Cartelera();
        cartelera.setId(rs.getInt("id"));
        cartelera.setTitulo(rs.getString("titulo"));
        cartelera.setDirector(rs.getString("director"));
        cartelera.setAnio(rs.getInt("anio"));
        cartelera.setDuracion(rs.getInt("duracion"));
        cartelera.setGenero(Genero.fromString(rs.getString("genero")));
        return cartelera;
    }
}
