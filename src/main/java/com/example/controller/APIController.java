package com.example.controller;

import com.example.dto.ModelDTO;
import com.example.dto.QModelDTO;
import com.example.service.APIService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ask")
@AllArgsConstructor
public class APIController {
    private final APIService apiService;
    @PostMapping
    public ModelDTO getAns(@RequestBody QModelDTO qModelDTO)
    {
        return apiService.getAns(qModelDTO);
    }
}
