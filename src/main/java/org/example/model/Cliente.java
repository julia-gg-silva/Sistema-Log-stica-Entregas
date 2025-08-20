package org.example.model;

public class Cliente {
    private int id;
    private String nome;
    private String cf_cnpj;
    private String endereco;
    private String cidade;
    private String estado;

    public Cliente(int id, String nome, String cf_cnpj, String endereco, String cidade, String estado) {
        this.id = id;
        this.nome = nome;
        this.cf_cnpj = cf_cnpj;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
    }

    public Cliente(String nome, String cf_cnpj, String endereco, String cidade, String estado) {
        this.nome = nome;
        this.cf_cnpj = cf_cnpj;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCf_cnpj() {
        return cf_cnpj;
    }

    public void setCf_cnpj(String cf_cnpj) {
        this.cf_cnpj = cf_cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "\nID: " + id +
                "\nNome: " + nome  +
                "\nCPF/CNPJ: " + cf_cnpj  +
                "\nEndereço: " + endereco  +
                "\nCidade: " + cidade  +
                "\nEstado: " + estado + +
                '\n';
    }
}
