package com.rubio.ifix.buys.provider.repositories;

import com.rubio.ifix.buys.provider.entities.Provider;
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
public interface ProviderRepository extends JpaRepository<Provider, Long> {

    List<Provider> findAllByDeletedAtIsNullOrderByName();

    Optional<Provider> findByIdAndDeletedAtIsNull(Long id);

    Optional<Provider> findByNameIgnoreCaseAndDeletedAtIsNull(String name);

    Optional<Provider> findByNameIgnoreCase(String name);

    List<Provider> findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(String name);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Provider p SET p.deletedAt = :deletedAt WHERE p.id = :id")
    void softDeleteById(
            @Param("deletedAt") LocalDateTime deletedAt,
            @Param("id") Long id
    );

}
