package com.clinica.sinaisvitais.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class RegistroClinico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    // Sinais Vitais
    private Integer pas;
    private Integer pad;
    private Integer fc;
    private Integer fr;
    private Double temperatura;
    private Integer spo2;
    private Integer hgt;

    // Ventilação Mecânica (5 parâmetros principais)
    private Boolean emVentilacaoMecanica = false;
    private String modoVentilatorio;   // VCV, PCV, PSV, SIMV, VNI
    private Integer peep;              // cmH2O
    private Integer fio2;              // % (21 a 100)
    private Integer vac;               // Volume Assistido/Controlado ou Corrente (mL)
    private Integer pressaoSobrePeep;  // cmH2O (ΔP / PS / PC acima da PEEP)

    // Entradas (mL)
    private Double dietaEnteralOral = 0.0;
    private Double infusaoEndovenosa = 0.0;

    // Saídas (mL)
    private Double diurese = 0.0;
    private Double drenagens = 0.0;
    private Double outrasPerdas = 0.0;

    @Column(length = 1000)
    private String observacoes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    @JsonIgnore
    private Paciente paciente;

    @Transient
    public Integer getPam() {
        if (pas != null && pad != null) {
            return Math.round((pas + (2.0f * pad)) / 3.0f);
        }
        return null;
    }

    @Transient
    public Integer getPressaoTotalInspiratoria() {
        if (peep != null && pressaoSobrePeep != null) {
            return peep + pressaoSobrePeep;
        }
        return null;
    }

    @Transient
    public Double getTotalEntradas() {
        return (dietaEnteralOral != null ? dietaEnteralOral : 0.0)
                + (infusaoEndovenosa != null ? infusaoEndovenosa : 0.0);
    }

    @Transient
    public Double getTotalSaidas() {
        return (diurese != null ? diurese : 0.0)
                + (drenagens != null ? drenagens : 0.0)
                + (outrasPerdas != null ? outrasPerdas : 0.0);
    }

    @Transient
    public Double getBalancoParcial() {
        return getTotalEntradas() - getTotalSaidas();
    }

    @Transient
    public List<String> getAlertasClinicos() {
        List<String> alertas = new ArrayList<>();
        Integer pam = getPam();
        if (pam != null && pam < 65) alertas.add("Hipotensão: PAM < 65 mmHg (" + pam + " mmHg)");
        if (fc != null && (fc < 50 || fc > 120)) alertas.add("Frequência cardíaca alterada (" + fc + " bpm)");
        if (spo2 != null && spo2 < 92) alertas.add("Dessaturação: SpO2 < 92% (" + spo2 + "%)");
        if (temperatura != null && temperatura >= 37.8) alertas.add("Hipertermia (" + temperatura + " °C)");
        if (hgt != null && (hgt < 70 || hgt > 180)) alertas.add("Glicemia capilar (HGT) fora da faixa (" + hgt + " mg/dL)");

        if (Boolean.TRUE.equals(emVentilacaoMecanica)) {
            if (pressaoSobrePeep != null && pressaoSobrePeep >= 15) {
                alertas.add("VM: Pressão sobre PEEP elevada (" + pressaoSobrePeep + " cmH2O — atenção a ΔP ≥ 15)");
            }
            if (fio2 != null && fio2 > 60) {
                alertas.add("VM: FiO2 elevada (" + fio2 + "%)");
            }
        }
        return alertas;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public Integer getPas() { return pas; }
    public void setPas(Integer pas) { this.pas = pas; }
    public Integer getPad() { return pad; }
    public void setPad(Integer pad) { this.pad = pad; }
    public Integer getFc() { return fc; }
    public void setFc(Integer fc) { this.fc = fc; }
    public Integer getFr() { return fr; }
    public void setFr(Integer fr) { this.fr = fr; }
    public Double getTemperatura() { return temperatura; }
    public void setTemperatura(Double temperatura) { this.temperatura = temperatura; }
    public Integer getSpo2() { return spo2; }
    public void setSpo2(Integer spo2) { this.spo2 = spo2; }
    public Integer getHgt() { return hgt; }
    public void setHgt(Integer hgt) { this.hgt = hgt; }

    public Boolean getEmVentilacaoMecanica() { return emVentilacaoMecanica; }
    public void setEmVentilacaoMecanica(Boolean emVentilacaoMecanica) { this.emVentilacaoMecanica = emVentilacaoMecanica; }
    public String getModoVentilatorio() { return modoVentilatorio; }
    public void setModoVentilatorio(String modoVentilatorio) { this.modoVentilatorio = modoVentilatorio; }
    public Integer getPeep() { return peep; }
    public void setPeep(Integer peep) { this.peep = peep; }
    public Integer getFio2() { return fio2; }
    public void setFio2(Integer fio2) { this.fio2 = fio2; }
    public Integer getVac() { return vac; }
    public void setVac(Integer vac) { this.vac = vac; }
    public Integer getPressaoSobrePeep() { return pressaoSobrePeep; }
    public void setPressaoSobrePeep(Integer pressaoSobrePeep) { this.pressaoSobrePeep = pressaoSobrePeep; }

    public Double getDietaEnteralOral() { return dietaEnteralOral; }
    public void setDietaEnteralOral(Double dietaEnteralOral) { this.dietaEnteralOral = dietaEnteralOral; }
    public Double getInfusaoEndovenosa() { return infusaoEndovenosa; }
    public void setInfusaoEndovenosa(Double infusaoEndovenosa) { this.infusaoEndovenosa = infusaoEndovenosa; }
    public Double getDiurese() { return diurese; }
    public void setDiurese(Double diurese) { this.diurese = diurese; }
    public Double getDrenagens() { return drenagens; }
    public void setDrenagens(Double drenagens) { this.drenagens = drenagens; }
    public Double getOutrasPerdas() { return outrasPerdas; }
    public void setOutrasPerdas(Double outrasPerdas) { this.outrasPerdas = outrasPerdas; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}