package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Hospede;
import com.projetoHospedagem.repository.HospedeRepository;

@Service
public class HospedeService {
	@Autowired
	private HospedeRepository hospedeRepository;

	public List<Hospede> listarTodos() {
		return hospedeRepository.findAll();
	}

	public Optional<Hospede> buscarId(Long id) {
		return hospedeRepository.findById(id);
	}

	public Hospede salvar(Hospede hospede) {
		return hospedeRepository.save(hospede);
	}

	public void deletar(Long id) {
		hospedeRepository.deleteById(id);
	}

}
