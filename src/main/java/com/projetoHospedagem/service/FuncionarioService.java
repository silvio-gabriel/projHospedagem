package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Funcionario;
import com.projetoHospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	@Autowired
	private FuncionarioRepository funcionarioRepository;

//	listar
	public List<Funcionario> listarTodos() {
		return funcionarioRepository.findAll();
	}

//	buscar
	public Optional<Funcionario> buscarId(Long id) {
		return funcionarioRepository.findById(id);
	}

//	salvar
	public Funcionario salvar(Funcionario funcinario) {
		return funcionarioRepository.save(funcinario);
	}

//	deletar
	public void deletar(Long id) {
		funcionarioRepository.deleteById(id);
	}

//		atualizar
	public Funcionario atualizar(Long id, Funcionario novoFuncionario) {
		Optional<Funcionario> funcionario = funcionarioRepository.findById(id);

		if (funcionario.isPresent()) {
			novoFuncionario.setId(id);
			return funcionarioRepository.save(novoFuncionario);
		}
		return null;

	}
}
