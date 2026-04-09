package br.com.seu.dao;

import br.com.seu.db.DBConnection;
import br.com.seu.model.Carro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarroDAO {

    public Carro insert(Carro c) throws SQLException {
        String sql = "INSERT INTO carro (marca, modelo, ano, cor, preco, placa) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getMarca());
            ps.setString(2, c.getModelo());
            if (c.getAno() == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, c.getAno());
            ps.setString(4, c.getCor());
            if (c.getPreco() == null) ps.setNull(5, Types.NUMERIC); else ps.setDouble(5, c.getPreco());
            ps.setString(6, c.getPlaca());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        }
        return c;
    }

    public List<Carro> findAll() throws SQLException {
        List<Carro> lista = new ArrayList<>();
        String sql = "SELECT id, marca, modelo, ano, cor, preco, placa FROM carro ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carro c = new Carro(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getObject("ano") == null ? null : rs.getInt("ano"),
                        rs.getString("cor"),
                        rs.getObject("preco") == null ? null : rs.getDouble("preco"),
                        rs.getString("placa")
                );
                lista.add(c);
            }
        }
        return lista;
    }

    public Carro findById(int id) throws SQLException {
        String sql = "SELECT id, marca, modelo, ano, cor, preco, placa FROM carro WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Carro(
                            rs.getInt("id"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getObject("ano") == null ? null : rs.getInt("ano"),
                            rs.getString("cor"),
                            rs.getObject("preco") == null ? null : rs.getDouble("preco"),
                            rs.getString("placa")
                    );
                }
            }
        }
        return null;
    }

    public boolean update(Carro c) throws SQLException {
        String sql = "UPDATE carro SET marca=?, modelo=?, ano=?, cor=?, preco=?, placa=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getMarca());
            ps.setString(2, c.getModelo());
            if (c.getAno() == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, c.getAno());
            ps.setString(4, c.getCor());
            if (c.getPreco() == null) ps.setNull(5, Types.NUMERIC); else ps.setDouble(5, c.getPreco());
            ps.setString(6, c.getPlaca());
            ps.setInt(7, c.getId());
            int changed = ps.executeUpdate();
            return changed > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM carro WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int changed = ps.executeUpdate();
            return changed > 0;
        }
    }
}
