package dao;

import conexion.ConexionBD;
import modelo.Carro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarroDAO {

    public void insertar(Carro c) {
        String sql = "INSERT INTO carro (placa, marca, modelo) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getPlaca());
            ps.setString(2, c.getMarca());
            ps.setString(3, c.getModelo());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Carro> listar() {
        List<Carro> lista = new ArrayList<>();

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM carro")) {

            while (rs.next()) {
                Carro c = new Carro();
                c.setPlaca(rs.getString("placa"));
                c.setMarca(rs.getString("marca"));
                c.setModelo(rs.getString("modelo"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
