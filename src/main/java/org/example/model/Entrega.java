package org.example.model;

import java.time.LocalDate;

public class Entrega {
    private int id;
    private int pedido_id;
    private int motorista_id;
    private LocalDate data_saida;
    private LocalDate data_entrega;
    private StatusEntrega statusEntrega;

    public Entrega(int id, int pedido_id, int motorista_id, LocalDate data_saida, LocalDate data_entrega, StatusEntrega statusEntrega) {
        this.id = id;
        this.pedido_id = pedido_id;
        this.motorista_id = motorista_id;
        this.data_saida = data_saida;
        this.data_entrega = data_entrega;
        this.statusEntrega = statusEntrega;
    }

    public Entrega(int pedido_id, int motorista_id, LocalDate data_saida, StatusEntrega statusEntrega) {
        this.pedido_id = pedido_id;
        this.motorista_id = motorista_id;
        this.data_saida = data_saida;
        this.statusEntrega = statusEntrega;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPedido_id() {
        return pedido_id;
    }

    public void setPedido_id(int pedido_id) {
        this.pedido_id = pedido_id;
    }

    public int getMotorista_id() {
        return motorista_id;
    }

    public void setMotorista_id(int motorista_id) {
        this.motorista_id = motorista_id;
    }

    public LocalDate getData_saida() {
        return data_saida;
    }

    public void setData_saida(LocalDate data_saida) {
        this.data_saida = data_saida;
    }

    public LocalDate getData_entrega() {
        return data_entrega;
    }

    public void setData_entrega(LocalDate data_entrega) {
        this.data_entrega = data_entrega;
    }

    public StatusEntrega getStatusEntrega() {
        return statusEntrega;
    }

    public void setStatusEntrega(StatusEntrega statusEntrega) {
        this.statusEntrega = statusEntrega;
    }

    @Override
    public String toString() {
        return "\nID: " + id +
                "\nID do Pedido: " + pedido_id +
                "\nID do Motorista" + motorista_id +
                "\nData da saída: " + data_saida +
                "\nData da entrega: " + data_entrega +
                "\nStatus da entrega: " + statusEntrega +
                '\n';
    }
}
