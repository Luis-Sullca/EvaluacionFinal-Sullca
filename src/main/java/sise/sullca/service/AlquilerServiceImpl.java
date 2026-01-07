package sise.sullca.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sise.sullca.entity.Alquiler;
import sise.sullca.repository.AlquilerRepository;

@Service
public class AlquilerServiceImpl implements AlquilerService 
{
	
	@Autowired
	private AlquilerRepository repository;

	public AlquilerServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	@Transactional
	public void insert(Alquiler alquiler) {
		// TODO Auto-generated method stub
		repository.save(alquiler);
	}

	@Override
	@Transactional
	public void updete(Alquiler alquiler) {
		// TODO Auto-generated method stub
		repository.save(alquiler);
	}

	@Override
	@Transactional
	public void delete(Integer alquiler_id) {
		// TODO Auto-generated method stub
		repository.deleteById(alquiler_id);
	}

	@Override
	@Transactional(readOnly = true)
	public Alquiler findById(Integer alquiler_id) {
		// TODO Auto-generated method stub
		return repository.findById(alquiler_id).orElse(null);
	}

	@Override
	@Transactional(readOnly =  true)
	public Collection<Alquiler> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

}
