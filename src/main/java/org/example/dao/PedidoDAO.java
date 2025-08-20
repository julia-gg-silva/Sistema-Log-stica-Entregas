package org.example.dao;

import org.example.model.Motorista;
import org.example.model.Pedido;
import org.example.model.StatusPedido;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public void criarPedido(Pedido pedido){
        String sql = "INSERT INTO pedido (cliente_id, data_pedido, volume_m3, peso_kg, statusPedido) VALUES (?,?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, pedido.getCliente_id());
            stmt.setDate(2, Date.valueOf(pedido.getData_pedido()));
            stmt.setInt(3, pedido.getVolume_m3());
            stmt.setDouble(4, pedido.getPeso_kg());
            stmt.setString(5, (pedido.getStatusPedido()).name());

            stmt.executeUpdate();

            System.out.println("\nPedido criado com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Pedido> listarPedidos(){
        String sql = "SELECT id, cliente_id, data_pedido, volume_m3, peso_kg, statusPedido FROM pedido";
        List<Pedido> pedidos = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                int cliente_id = rs.getInt("cliente_id");
                LocalDate data_Pedido = rs.getDate("data_pedido").toLocalDate();
                int volume_m3 = rs.getInt("volume_m3");
                double peso_kg = rs.getDouble("peso_kg");
                StatusPedido statusPedido = StatusPedido.valueOf(rs.getString("statusPedido"));

                Pedido pedido = new Pedido(id,cliente_id,data_Pedido,volume_m3,peso_kg,statusPedido);

                pedidos.add(pedido);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }
}
