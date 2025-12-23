package com.rubio.ifix.buys.buy.repositories;

import com.rubio.ifix.buys.buy.models.Buy;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BuyRepository extends JpaRepository<Buy, Long> {

    List<Buy> findAllByDeletedAtIsNullOrderByCreatedAtDesc();

    List<Buy> findAllByCreatedAtBetweenAndDeletedAtIsNullOrderByCreatedAtDesc(
            LocalDateTime dateStart,
            LocalDateTime dateEnd
    );

    List<Buy> findAllByDeletedAtIsNotNullOrderByDeletedAtDesc();

    Optional<Buy> findByIdAndDeletedAtIsNull(Long id);

    @Modifying
    @Query(value = "UPDATE Buy b SET b.deleteAt = :deleteAt WHERE b.id = :id")
    void softDeleteById(
            @Param("deleteAt") LocalDateTime deleteAt,
            @Param("id") Long id
    );
}
