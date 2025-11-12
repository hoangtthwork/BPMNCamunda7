package com.example.workflow.controller;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/contract")
@RequiredArgsConstructor
public class ContractController {

    private final RuntimeService runtimeService;


    @PostMapping(value = "create-contract")
    public Map<String,Object> start(@RequestBody StartReq req){
        var vars = new java.util.HashMap<String,Object>();
        vars.put("customerId", req.customerId());
        vars.put("riskLevel", req.riskLevel());
        vars.put("IsCreateInsurance", false);
        var piw = runtimeService.createProcessInstanceByKey("LOS_Create_Contract")
                .businessKey(req.businessKey())
                .setVariables(vars)
                .executeWithVariablesInReturn();   // chạy đồng bộ tới wait state đầu tiên

        var out = piw.getVariables();
        return out;
    }

    public record StartReq(String businessKey, String customerId, Integer riskLevel) {}

}
