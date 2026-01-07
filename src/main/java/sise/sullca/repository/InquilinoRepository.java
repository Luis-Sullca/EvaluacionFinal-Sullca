package sise.sullca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sise.sullca.entity.Inquilino;

@Repository
public interface InquilinoRepository extends JpaRepository<Inquilino, Integer> 
{

}
