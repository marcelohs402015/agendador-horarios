package com.mstech.agendador_horarios.service;

import com.mstech.agendador_horarios.infraestructure.entity.Agendamento;
import com.mstech.agendador_horarios.infraestructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public Agendamento salvarAgendamento (Agendamento agendamento){

        LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);

        Agendamento agendados = agendamentoRepository.findByServicoAndDataHoraAgendamentoBetween(agendamento.getServico(), horaAgendamento, horaFim);

        if (Objects.nonNull(agendados)){
            throw new RuntimeException("Horário já esta preenchido!");
        }
        return agendamentoRepository.save(agendamento);

    }


    public void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente){

        agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

    }

    public Agendamento buscarAgendamentosDia(LocalDate data){
        LocalDateTime primareiraHoraDia = data.atStartOfDay();
        LocalDateTime horaFinalDia = data.atTime(23,59,00);

        return agendamentoRepository.findByDataHoraAgendamentoBetween(primareiraHoraDia, horaFinalDia);

    }

    public Agendamento alterarAgendamento(Agendamento agendamento, String cliente, LocalDateTime dataHoraAgendamento){

        Agendamento agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if (Objects.isNull(agendamento)){
            throw new RuntimeException("Horario não esta preenchido!");
        }

        agendamento.setId(agenda.getId());
        return agendamentoRepository.save(agendamento);

    }


}
