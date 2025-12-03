package org.example.fetcherapplication

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/vacancies")
class VacancyController(
    private val vacancyService: VacancyService
) {

    @PostMapping("/fetch")
    fun fetchAndSave(@RequestParam keyword: String): ResponseEntity<String> {
        vacancyService.fetchAndSave(keyword)
        return ResponseEntity.ok("Vacancies fetched and saved successfully")
    }
}
