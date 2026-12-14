package com.devsuperior.azdesafioclient.dto;

import com.devsuperior.azdesafioclient.entities.Clients;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.time.LocalDate;

//Classe para TRANFERIR os Dados Necessarios para Consulta
public class ClientsDTO {

    private Long id;
    @Size(min = 3, max = 80, message = "Nome precisa ter de 3 a 80 caracteres!")
    @NotBlank(message = "Campo Nome Requerido!")
    private String name;
    @Size(min = 10, message = "CPF precisa ter no mínimo 10 caracteres!")
    @NotBlank(message = "Campo CPF Requerido!")
    private String cpf;
    @Positive(message = "O preço deve ser positivo")
    private Double income;
    @PastOrPresent (message = "A data de Nascimento não pode ser Futura")
    private LocalDate birthDate;
    private Integer children;


    public ClientsDTO() {
    }

    public ClientsDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }
    // CLASSE DTO
    public ClientsDTO(Clients entity) {
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate () {
        return birthDate;
    }

    public Integer getChildren() { return children;
    }
}




