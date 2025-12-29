package com.rubio.ifix.buys.buy.repositories;

import com.rubio.ifix.buys.buy.entities.Buy;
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

    @Query("""
            SELECT b FROM Buy b
            INNER JOIN FETCH b.provider
            WHERE b.deletedAt IS NULL
            ORDER BY b.createdAt DESC
            """

    )
    List<Buy> findAllBuy();

    @Query("""
            SELECT b FROM Buy b
            INNER JOIN FETCH b.provider
            WHERE b.deletedAt IS NULL
            AND b.createdAt BETWEEN :dateStart and :dateEnd
            ORDER BY b.createdAt DESC
            """)
    List<Buy> findAllBuyByDate(
            LocalDateTime dateStart,
            LocalDateTime dateEnd
    );

    @Query("""
            SELECT b FROM Buy b
            INNER JOIN FETCH b.provider
            WHERE b.deletedAt IS NOT NULL
            ORDER BY b.deletedAt DESC
            """)
    List<Buy> findAllBuyDeleted();

    @Query("""
            SELECT DISTINCT b FROM Buy b
            INNER JOIN FETCH b.provider
            INNER JOIN FETCH b.buyDetailList d
            LEFT JOIN FETCH d.product
            WHERE b.id = :id AND b.deletedAt IS NULL
            """)
    Optional<Buy> findBuyByIdWithDetails(Long id);

    @Query("""
            SELECT DISTINCT b FROM Buy b
            INNER JOIN FETCH b.provider
            INNER JOIN FETCH b.buyDetailList d
            LEFT JOIN FETCH d.product
            WHERE b.id = :id AND b.deletedAt IS NOT NULL
            """)
    Optional<Buy> findBuyDeletedByIdWithDetails(Long id);

    @Modifying
    @Query(value = "UPDATE Buy b SET b.deletedAt = :deletedAt WHERE b.id = :id")
    void softDeleteById(
            @Param("deletedAt") LocalDateTime deletedAt,
            @Param("id") Long id
    );
}
