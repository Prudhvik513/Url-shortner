package com.company.aiengineering.service;

import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;

public interface RetrievalService {

    RetrievalResponse retrieve(RetrievalRequest request);

}