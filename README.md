# Unidade Semi-Intensiva — Monitoramento de Sinais Vitais, Ventilação Mecânica & Balanço Hídrico

Aplicação web full-stack desenvolvida para apoio clínico à equipe de enfermagem em **Unidades de Terapia Semi-Intensiva e Emergência**, integrando registro multiparamétrico de sinais vitais, parâmetros de ventilação mecânica, cálculo automatizado de balanço hídrico por turnos e evolução de enfermagem.

---

## Funcionalidades Clínicas

* **Gestão de Pacientes:** Cadastro e edição completa de pacientes (nome, leito, prontuário, idade e diagnóstico clínico).
* **Sinais Vitais & Alertas Automatizados:**
    * Registro de PAS, PAD, FC, FR, Temperatura Axilar ($^\circ\text{C}$), $\text{SpO}_2$ (%) e HGT ($\text{mg/dL}$).
    * Cálculo automático da **Pressão Arterial Média (PAM)**: $\text{PAM} = \frac{\text{PAS} + (2 \times \text{PAD})}{3}$.
    * Geração automática de alertas clínicos para parâmetros fora da faixa fisiológica (hipotensão/PAM baixa, hipoxemia, febre, taquicardia/bradicardia e disfunções glicêmicas).
* **Ventilação Mecânica (VM):**
    * Monitoramento específico para pacientes intubados ou traqueostomizados: **Modo Ventilatório** (`VCV`, `PCV`, `PSV`, `SIMV`, `VNI`), **PEEP** ($\text{cmH}_2\text{O}$), **$\text{FiO}_2$** (%), **VAC** ($\text{mL}$) e **Pressão sobre PEEP** ($\text{cmH}_2\text{O}$).
    * Cálculo automático da pressão inspiratória total e emissão de alertas de proteção pulmonar (ex.: pressão acima de $30\text{ cmH}_2\text{O}$).
* **Balanço Hídrico de Plantão (Ciclo 24h a partir das 07:00):**
    * Contabilização de **Entradas** (Dieta Enteral/Oral e Infusão Endovenosa) e **Saídas** (Diurese, Drenagens e Outras Perdas).
    * Consolidação parcial em 4 turnos de 6 horas (**Manhã** 07:00–13:00, **Tarde** 13:00–19:00, **Noite** 19:00–01:00 e **Madrugada** 01:00–07:00) e saldo total acumulado de 24 horas.
* **Evolução de Enfermagem:** Registro e edição cronológica de anotações clínicas e condutas separadas dos controles numéricos.

---

## Tecnologias Utilizadas

* **Back-end:** Java 22, Spring Boot, Spring Web (API REST), Spring Data JPA / Hibernate
* **Banco de Dados:** H2 Database (em memória com console integrado)
* **Front-end:** HTML5, CSS3 (Grid/Flexbox responsivo) e JavaScript Vanilla (Fetch API)
* **Build & Ferramentas:** Maven, IntelliJ IDEA

---

## Como Executar Localmente

1. **Clonar o repositório:**
   ```bash
   git clone [https://github.com/Panassal/sinaisvitais.git](https://github.com/Panassal/sinaisvitais.git)
   cd sinaisvitais