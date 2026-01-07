package sise.sullca.service;

import java.util.Collection;

import sise.sullca.entity.Inquilino;


public interface InquilinoService 
{
	public abstract void insert(Inquilino inquilino);
	public abstract void update(Inquilino inquilino);
	public abstract void delete(Integer inquilino_id);
	public abstract Inquilino findById(Integer inquilino_id);
	public abstract Collection<Inquilino> findAll();

}
