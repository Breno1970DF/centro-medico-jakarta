/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.service;


import br.com.venturadev.centromedico.model.Funcionario;
import br.com.venturadev.centromedico.repositories.FuncionarioRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
public class FuncionarioService {

    @Inject
    private FuncionarioRepository funcionarioRepository;

    @Transactional
    public void salvar(Funcionario f) {
        // Regra: CPF apenas números
        f.setCpf(f.getCpf().replaceAll("[^0-9]", ""));
        funcionarioRepository.salvar(f);
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.listarTodos();
    }

    @Transactional
    public void excluir(Long id) {
        funcionarioRepository.excluir(id);
    }
}
