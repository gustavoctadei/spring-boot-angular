package com.github.gustavoctadei.rest;

import com.github.gustavoctadei.model.entity.Cliente;
import com.github.gustavoctadei.model.entity.ServicoPrestado;
import com.github.gustavoctadei.model.repository.ClienteRepository;
import com.github.gustavoctadei.model.repository.ServicoPrestadoRepository;
import com.github.gustavoctadei.rest.dto.ServicoPrestadoDTO;
import com.github.gustavoctadei.util.BigDecimalConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/servicos-prestados")
public class ServicoPrestadoController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ServicoPrestadoRepository servicoPrestadoRepository;

    @Autowired
    private BigDecimalConverter bigDecimalConverter;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoPrestado salvar(@RequestBody @Valid ServicoPrestadoDTO servicoPrestadoDTO) {
        LocalDate data = LocalDate.parse(servicoPrestadoDTO.getData(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        Integer idCliente = servicoPrestadoDTO.getIdCliente();
        Cliente cliente = clienteRepository
                .findById(idCliente)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.BAD_REQUEST, "Cliente inexistente." ));

        ServicoPrestado servicoPrestado = new ServicoPrestado();
        servicoPrestado.setDescricao(servicoPrestadoDTO.getDescricao());
        servicoPrestado.setData(data);
        servicoPrestado.setCliente(cliente);
        servicoPrestado.setValor( bigDecimalConverter.converter(servicoPrestadoDTO.getPreco()) );

        return servicoPrestadoRepository.save(servicoPrestado);
    }

    @GetMapping
    public List<ServicoPrestado> pesquisar(
            @RequestParam(value = "nome", required = false, defaultValue = " ") String nome,
            @RequestParam(value = "mes", required = false) Integer mes) {

        nome = "%" + nome + "%";

        return servicoPrestadoRepository.findByNomeClienteAndMes(nome, mes);
    }

}
