package com.clinica.sinaisvitais.dto;

public class BalancoHidricoDTO {
    private double parcialManha07as13;
    private double parcialTarde13as19;
    private double parcialNoite19as01;
    private double parcialMadrugada01as07;
    private double totalEntradas24h;
    private double totalSaidas24h;
    private double balancoTotal24h;

    public double getParcialManha07as13() { return parcialManha07as13; }
    public void setParcialManha07as13(double parcialManha07as13) { this.parcialManha07as13 = parcialManha07as13; }

    public double getParcialTarde13as19() { return parcialTarde13as19; }
    public void setParcialTarde13as19(double parcialTarde13as19) { this.parcialTarde13as19 = parcialTarde13as19; }

    public double getParcialNoite19as01() { return parcialNoite19as01; }
    public void setParcialNoite19as01(double parcialNoite19as01) { this.parcialNoite19as01 = parcialNoite19as01; }

    public double getParcialMadrugada01as07() { return parcialMadrugada01as07; }
    public void setParcialMadrugada01as07(double parcialMadrugada01as07) { this.parcialMadrugada01as07 = parcialMadrugada01as07; }

    public double getTotalEntradas24h() { return totalEntradas24h; }
    public void setTotalEntradas24h(double totalEntradas24h) { this.totalEntradas24h = totalEntradas24h; }

    public double getTotalSaidas24h() { return totalSaidas24h; }
    public void setTotalSaidas24h(double totalSaidas24h) { this.totalSaidas24h = totalSaidas24h; }

    public double getBalancoTotal24h() { return balancoTotal24h; }
    public void setBalancoTotal24h(double balancoTotal24h) { this.balancoTotal24h = balancoTotal24h; }
}