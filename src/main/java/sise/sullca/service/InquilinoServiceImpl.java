package sise.sullca.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sise.sullca.entity.Inquilino;
import sise.sullca.repository.InquilinoRepository;

@Service
public class InquilinoServiceImpl implements InquilinoService 
{
	@Autowired
	private InquilinoRepository repository;

	public InquilinoServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	@Transactional
	public void insert(Inquilino inquilino) {
		// TODO Auto-generated method stub
		repository.save(inquilino);
	}

	@Override
	@Transactional
	public void update(Inquilino inquilino) {
		// TODO Auto-generated method stub
		repository.save(inquilino);
	}

	@Override
	@Transactional
	public void delete(Integer inquilino_id) {
		// TODO Auto-generated method stub
		repository.deleteById(inquilino_id);
	}

	@Override
	@Transactional(readOnly = true)
	public Inquilino findById(Integer inquilino_id) {
		// TODO Auto-generated method stub
		return repository.findById(inquilino_id).orElse(null);
	}

	@Override
	@Transactional(readOnly = true)
	public Collection<Inquilino> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

}
