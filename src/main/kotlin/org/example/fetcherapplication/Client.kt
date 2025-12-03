package org.example.fetcherapplication

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(name = "hhClient", url = "https://api.hh.ru")
interface HhClient {

    @GetMapping("/vacancies")
    fun searchVacancies(
        @RequestParam("text") keyword: String,
        @RequestParam("page") page: Int = 0,
        @RequestParam("per_page") perPage: Int = 50
    ): HhVacancyResponse
}
