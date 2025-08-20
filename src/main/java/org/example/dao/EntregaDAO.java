package org.example.dao;

import org.example.model.Entrega;
import org.example.model.Pedido;
import org.example.model.StatusEntrega;
import org.example.model.StatusPedido;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    public void gerarEntrega(Entrega entrega){

        String sql = "INSERT INTO entrega (pedido_id, motorista_id, data_saida, statusEntrega) VALUES (?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, entrega.getPedido_id());
            stmt.setInt(2, entrega.getMotorista_id());
            stmt.setDate(3, Date.valueOf( entrega.getData_saida()));
            stmt.setString(4,  entrega.getStatusEntrega().name());

            stmt.executeUpdate();

            System.out.println("\nEntrega gerada!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Entrega> listarEntregas(){
        String sql = "SELECT id, pedido_id, motorista_id, data_saida, data_entrega, status FROM entrega";
        List<Entrega> entregas = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                int pedido_id = rs.getInt("pedido_id");
                int motorista_id = rs.getInt("motorista_id");
                LocalDate data_saida = rs.getDate("data_saida").toLocalDate();
                LocalDate data_entrega = rs.getDate("data_entrega").toLocalDate();
                StatusEntrega statusEntrega = StatusEntrega.valueOf(rs.getString("statusEntrega"));

                Entrega entrega = new Entrega(id,pedido_id, motorista_id, data_saida, data_entrega, statusEntrega);

                entregas.add(entrega);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return entregas;
    }

}
