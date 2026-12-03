package com.clinica.sinaisvitais.controller;

import com.clinica.sinaisvitais.dto.BalancoHidricoDTO;
import com.clinica.sinaisvitais.model.Paciente;
import com.clinica.sinaisvitais.model.RegistroClinico;
import com.clinica.sinaisvitais.repository.PacienteRepository;
import com.clinica.sinaisvitais.repository.RegistroClinicoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ClinicaSemiIntensivaController {

    private final PacienteRepository pacienteRepo;
    private final RegistroClinicoRepository registroRepo;

    public ClinicaSemiIntensivaController(PacienteRepository pacienteRepo, RegistroClinicoRepository registroRepo) {
        this.pacienteRepo = pacienteRepo;
        this.registroRepo = registroRepo;
    }

    // 1. Listar todos os pacientes
    @GetMapping("/pacientes")
    public List<Paciente> listarPacientes() {
        return pacienteRepo.findAll();
    }

    // 2. Cadastrar novo paciente
    @PostMapping("/pacientes")
    public Paciente criarPaciente(@RequestBody Paciente paciente) {
        return pacienteRepo.save(paciente);
    }

    // 2.1. Editar dados do paciente
    @PutMapping("/pacientes/{id}")
    public ResponseEntity<Paciente> atualizarPaciente(@PathVariable Long id, @RequestBody Paciente dados) {
        return pacienteRepo.findById(id).map(paciente -> {
            paciente.setNome(dados.getNome());
            paciente.setLeito(dados.getLeito());
            paciente.setProntuario(dados.getProntuario());
            paciente.setIdade(dados.getIdade());
            paciente.setDiagnostico(dados.getDiagnostico());
            return ResponseEntity.ok(pacienteRepo.save(paciente));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 3. Listar registros de um paciente (mais recentes primeiro)
    @GetMapping("/pacientes/{id}/registros")
    public ResponseEntity<List<RegistroClinico>> listarRegistros(@PathVariable Long id) {
        return pacienteRepo.findById(id).map(paciente -> {
            List<RegistroClinico> lista = registroRepo.findByPacienteId(id);
            lista.sort(Comparator.comparing(RegistroClinico::getDataHora).reversed());
            return ResponseEntity.ok(lista);
        }).orElse(ResponseEntity.notFound().build());
    }

    // 4. Salvar novo registro clínico (Sinais, VM, Balanço ou Evolução)
    @PostMapping("/pacientes/{id}/registros")
    public ResponseEntity<RegistroClinico> salvarRegistro(@PathVariable Long id, @RequestBody RegistroClinico registro) {
        return pacienteRepo.findById(id).map(paciente -> {
            if (registro.getDataHora() == null) {
                registro.setDataHora(LocalDateTime.now());
            }
            registro.setPaciente(paciente);
            return ResponseEntity.ok(registroRepo.save(registro));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 4.1. Editar/corrigir um registro clínico existente
    @PutMapping("/registros/{registroId}")
    public ResponseEntity<RegistroClinico> editarRegistro(@PathVariable Long registroId, @RequestBody RegistroClinico dadosAtualizados) {
        return registroRepo.findById(registroId).map(registro -> {
            if (dadosAtualizados.getDataHora() != null) {
                registro.setDataHora(dadosAtualizados.getDataHora());
            }
            registro.setPas(dadosAtualizados.getPas());
            registro.setPad(dadosAtualizados.getPad());
            registro.setFc(dadosAtualizados.getFc());
            registro.setFr(dadosAtualizados.getFr());
            registro.setTemperatura(dadosAtualizados.getTemperatura());
            registro.setSpo2(dadosAtualizados.getSpo2());
            registro.setHgt(dadosAtualizados.getHgt());

            registro.setEmVentilacaoMecanica(dadosAtualizados.getEmVentilacaoMecanica());
            registro.setModoVentilatorio(dadosAtualizados.getModoVentilatorio());
            registro.setPeep(dadosAtualizados.getPeep());
            registro.setFio2(dadosAtualizados.getFio2());
            registro.setVac(dadosAtualizados.getVac());
            registro.setPressaoSobrePeep(dadosAtualizados.getPressaoSobrePeep());

            registro.setDietaEnteralOral(dadosAtualizados.getDietaEnteralOral());
            registro.setInfusaoEndovenosa(dadosAtualizados.getInfusaoEndovenosa());
            registro.setDiurese(dadosAtualizados.getDiurese());
            registro.setDrenagens(dadosAtualizados.getDrenagens());
            registro.setOutrasPerdas(dadosAtualizados.getOutrasPerdas());
            registro.setObservacoes(dadosAtualizados.getObservacoes());

            return ResponseEntity.ok(registroRepo.save(registro));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 5. Calcular Balanço Hídrico por turnos de 6h (início às 07:00) e acumulado 24h
    @GetMapping("/pacientes/{id}/balanco")
    public ResponseEntity<BalancoHidricoDTO> calcularBalanco(@PathVariable Long id) {
        if (!pacienteRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime inicioPlantao24h = agora.toLocalDate().atTime(7, 0);
        if (agora.isBefore(inicioPlantao24h)) {
            inicioPlantao24h = inicioPlantao24h.minusDays(1);
        }
        LocalDateTime fimPlantao24h = inicioPlantao24h.plusHours(24);

        List<RegistroClinico> registros = registroRepo.findByPacienteId(id);

        double manha = 0, tarde = 0, noite = 0, madrugada = 0;
        double totalEntradas = 0, totalSaidas = 0;

        for (RegistroClinico r : registros) {
            LocalDateTime dt = r.getDataHora();
            if (dt != null && !dt.isBefore(inicioPlantao24h) && dt.isBefore(fimPlantao24h)) {
                double parcial = r.getBalancoParcial();
                totalEntradas += r.getTotalEntradas();
                totalSaidas += r.getTotalSaidas();

                int hora = dt.getHour();
                if (hora >= 7 && hora < 13) {
                    manha += parcial;
                } else if (hora >= 13 && hora < 19) {
                    tarde += parcial;
                } else if (hora >= 19 || hora < 1) {
                    noite += parcial;
                } else {
                    madrugada += parcial;
                }
            }
        }

        BalancoHidricoDTO dto = new BalancoHidricoDTO();
        dto.setParcialManha07as13(manha);
        dto.setParcialTarde13as19(tarde);
        dto.setParcialNoite19as01(noite);
        dto.setParcialMadrugada01as07(madrugada);
        dto.setTotalEntradas24h(totalEntradas);
        dto.setTotalSaidas24h(totalSaidas);
        dto.setBalancoTotal24h(totalEntradas - totalSaidas);

        return ResponseEntity.ok(dto);
    }
}