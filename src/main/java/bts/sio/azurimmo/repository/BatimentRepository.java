package bts.sio.azurimmo.repository;

import org.springframework.stereotype.Repository;
import bts.sio.azurimmo.model.Batiment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface BatimentRepository extends JpaRepository<Batiment, Long> {
	
	List<Batiment> findByVille(String ville);
	
	Optional<Batiment> findByUuid(UUID uuid);
	
	
}
