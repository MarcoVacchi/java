package org.lessons.java.project_final_auto_java.dto;

import java.math.BigDecimal;
import java.util.List;

public class AutoResponseDTO {
    private Integer id;
    private String modello;
    private String marca;
    private BigDecimal prezzo;
    private Integer annoProduzione;
    private String carburante;
    private String trasmissione;
    private String immagineUrl;
    private String descrizione;
    private List<OptionalAutoDTO> optionals;
    private List<RecensioneAutoDTO> recensioni;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getModello() {
        return this.modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public BigDecimal getPrezzo() {
        return this.prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public Integer getAnnoProduzione() {
        return this.annoProduzione;
    }

    public void setAnnoProduzione(Integer annoProduzione) {
        this.annoProduzione = annoProduzione;
    }

    public String getCarburante() {
        return this.carburante;
    }

    public void setCarburante(String carburante) {
        this.carburante = carburante;
    }

    public String getTrasmissione() {
        return this.trasmissione;
    }

    public void setTrasmissione(String trasmissione) {
        this.trasmissione = trasmissione;
    }

    public String getImmagineUrl() {
        return this.immagineUrl;
    }

    public void setImmagineUrl(String immagineUrl) {
        this.immagineUrl = immagineUrl;
    }

    public String getDescrizione() {
        return this.descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public List<OptionalAutoDTO> getOptionals() {
        return this.optionals;
    }

    public void setOptionals(List<OptionalAutoDTO> optionals) {
        this.optionals = optionals;
    }

    public List<RecensioneAutoDTO> getRecensioni() {
        return this.recensioni;
    }

    public void setRecensioni(List<RecensioneAutoDTO> recensioni) {
        this.recensioni = recensioni;
    }

}
