package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Piloto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
/**
 *
 * @author Zihao He
 */
public interface IPilotoJPA extends JpaRepository<Piloto, Long> {

    public Piloto findByDorsal(String dorsal);

    Optional<Piloto> findByIdAndEquipo_IdEquipo(Long id, Integer equipoId);
    
}
