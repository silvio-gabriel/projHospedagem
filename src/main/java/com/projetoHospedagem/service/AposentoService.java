package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Aposento;
import com.projetoHospedagem.repository.AposentoRepository;

@Service
public class AposentoService {

	@Autowired
	private AposentoRepository aposentoRepository;

	public List<Aposento> ListarTodos() {
		return aposentoRepository.findAll();
	}

	public Optional<Aposento> buscarId(Long id) {
		return aposentoRepository.findById(id);
	}

	public Aposento salvar(Aposento aposento) {
		return aposentoRepository.save(aposento);
	}

	public void deletar(Long id) {
		aposentoRepository.deleteById(id);
	}
}
