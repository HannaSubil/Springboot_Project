package com.example.healthcare.repository;

import com.example.healthcare.model.Procedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProcedureRepository extends JpaRepository<Procedure, Long> {

    @Query("SELECT p FROM Procedure p WHERE " +
            "(:q IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%'))) AND " +
            "(:location IS NULL OR LOWER(p.location) = LOWER(:location)) AND " +
            "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
            "(:minRating IS NULL OR p.rating >= :minRating)")
    List<Procedure> searchProcedures(
            @Param("q") String q,
            @Param("location") String location,
            @Param("maxPrice") Double maxPrice,
            @Param("minRating") Double minRating
    );
}
