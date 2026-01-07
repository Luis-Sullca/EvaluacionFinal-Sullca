package sise.sullca.service;

import java.util.Collection;

import sise.sullca.entity.Alquiler;

public interface AlquilerService 
{
	public abstract void insert(Alquiler alquiler);
	public abstract void updete(Alquiler alquiler);
	public abstract void delete(Integer alquiler_id);
	public abstract Alquiler findById(Integer alquiler_id);
	public abstract Collection<Alquiler> findAll();
}
