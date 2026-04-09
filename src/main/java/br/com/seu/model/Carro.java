package br.com.seu.model;

public class Carro {
    private Integer id;
    private String marca;
    private String modelo;
    private Integer ano;
    private String cor;
    private Double preco;
    private String placa;

    public Carro() {}

    public Carro(Integer id, String marca, String modelo, Integer ano, String cor, Double preco, String placa) {
        this.id = id; this.marca = marca; this.modelo = modelo; this.ano = ano;
        this.cor = cor; this.preco = preco; this.placa = placa;
    }

    public Carro(String marca, String modelo, Integer ano, String cor, Double preco, String placa) {
        this(null, marca, modelo, ano, cor, preco, placa);
    }

    // getters e setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    @Override
    public String toString() {
        return "Carro{" + "id=" + id + ", marca='" + marca + '\'' +
               ", modelo='" + modelo + '\'' + ", ano=" + ano + ", cor='" + cor + '\'' +
               ", preco=" + preco + ", placa='" + placa + '\'' + '}';
    }
}
