package com.example.service;

import com.example.dto.ModelDTO;
import com.example.dto.QModelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name="python-service-client", url="http://localhost:8000/ask")
public interface APIService {
    @PostMapping
    public ModelDTO getAns(QModelDTO qModelDTO);
}
