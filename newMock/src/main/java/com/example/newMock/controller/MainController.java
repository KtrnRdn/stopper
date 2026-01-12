package com.example.newMock.controller;

import com.example.newMock.model.RequestDTO;
import com.example.newMock.model.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);

    private ObjectMapper mapper = new ObjectMapper();

    private final Random random = new Random();

    @PostMapping(
        value = "/info/postBalances",
        produces = MediaType.APPLICATION_JSON_VALUE,
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Object postBalances(@RequestBody RequestDTO requestDTO) {

        try {

            int delay = ThreadLocalRandom.current().nextInt(1000, 2001);
            Thread.sleep(delay);

            String clientId = requestDTO.getClientId();
            char firstDigit = clientId.charAt(0);
            String currency;
            BigDecimal maxLimit;
            String RqUID = requestDTO.getRqUID();

            if (firstDigit == '8') {
                currency = "US";
                maxLimit = new BigDecimal(2000);
            } else if (firstDigit == '9') {
                currency = "EU";
                maxLimit = new BigDecimal(1000);
            } else {
                currency = "RUB";
                maxLimit = new BigDecimal(10000);
            }

            BigDecimal balance = BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(0, maxLimit.doubleValue())).setScale(2, RoundingMode.HALF_UP);

            ResponseDTO responseDTO = new ResponseDTO();

            responseDTO.setRqUID(RqUID);
            responseDTO.setClientId(clientId);
            responseDTO.setAccount(requestDTO.getAccount());
            responseDTO.setCurrency(currency);
            responseDTO.setBalance(balance);
            responseDTO.setMaxLimit(maxLimit);

//            ResponseDTO responseDTO1 = new ResponseDTO(
//                    RqUID,
//                    clientId,
//                    requestDTO.getAccount(),
//                    "US",
//                    new BigDecimal(777),
//                    maxLimit
//            );
            log.info("********** Запрос в заглушку RequestDTO **********"+ mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.info("********** Ответ заглушки Response DTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

            return responseDTO;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}