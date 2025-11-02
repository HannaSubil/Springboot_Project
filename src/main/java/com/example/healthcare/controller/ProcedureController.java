package com.example.healthcare.controller;

import com.example.healthcare.model.Procedure;
import com.example.healthcare.repository.ProcedureRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/procedures")
public class ProcedureController {

    private final ProcedureRepository procedureRepository;

    public ProcedureController(ProcedureRepository procedureRepository) {
        this.procedureRepository = procedureRepository;
    }

    @GetMapping("/search")
    public List<Procedure> searchProcedures(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String location,
            @RequestParam(required = false, name = "max_price") Double maxPrice,
            @RequestParam(required = false, name = "min_rating") Double minRating
    ) {
        return procedureRepository.searchProcedures(q, location, maxPrice, minRating);
    }
}
