package com.epiccars.models;

import jakarta.persistence.*;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String modelo;
    private Integer ano;
    private String cor;
    private Double preco;

    private String tipo;
    private String motor;
    private Integer potencia;
    private Double aceleracao;

    @Column(length = 2000)
    private String descricao;

    private String imagemUrl;

    public Car() {}

    public Car(String marca, String modelo, Integer ano, String cor, Double preco,
               String tipo, String motor, Integer potencia, Double aceleracao,
               String descricao, String imagemUrl) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.preco = preco;
        this.tipo = tipo;
        this.motor = motor;
        this.potencia = potencia;
        this.aceleracao = aceleracao;
        this.descricao = descricao;
        this.imagemUrl = imagemUrl;
    }

    
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getMarca() {
    return marca;
}

public void setMarca(String marca) {
    this.marca = marca;
}

public String getModelo() {
    return modelo;
}

public void setModelo(String modelo) {
    this.modelo = modelo;
}

public Integer getAno() {
    return ano;
}

public void setAno(Integer ano) {
    this.ano = ano;
}

public String getCor() {
    return cor;
}

public void setCor(String cor) {
    this.cor = cor;
}

public Double getPreco() {
    return preco;
}

public void setPreco(Double preco) {
    this.preco = preco;
}

public String getTipo() {
    return tipo;
}

public void setTipo(String tipo) {
    this.tipo = tipo;
}

public String getMotor() {
    return motor;
}

public void setMotor(String motor) {
    this.motor = motor;
}

public Integer getPotencia() {
    return potencia;
}

public void setPotencia(Integer potencia) {
    this.potencia = potencia;
}

public Double getAceleracao() {
    return aceleracao;
}

public void setAceleracao(Double aceleracao) {
    this.aceleracao = aceleracao;
}

public String getDescricao() {
    return descricao;
}

public void setDescricao(String descricao) {
    this.descricao = descricao;
}

public String getImagemUrl() {
    return imagemUrl;
}

public void setImagemUrl(String imagemUrl) {
    this.imagemUrl = imagemUrl;
}

}
