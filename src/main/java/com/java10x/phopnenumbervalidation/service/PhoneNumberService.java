package com.java10x.phopnenumbervalidation.service;

import com.google.gson.Gson;
import com.java10x.phopnenumbervalidation.exceptions.NumeroInvalidoException;
import com.java10x.phopnenumbervalidation.dto.PhoneNumberDTO;
import com.java10x.phopnenumbervalidation.model.PhoneNumber;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class PhoneNumberService {

    public PhoneNumber validar(String number) throws IOException, InterruptedException {

        String api = "[YOUR API]";
        //GET YOUR FREE API HERE https://docs.apilayer.com/numverify/docs/quickstart-guide
        String chave = "http://apilayer.net/api/validate?access_key=" + api + "&number=" + number;


            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(chave))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro na API externa.");
        }

            Gson gson = new Gson();

            PhoneNumberDTO phoneNumberDTO = gson.fromJson(response.body(), PhoneNumberDTO.class);

            if(!phoneNumberDTO.valid()) throw new NumeroInvalidoException("Numero invalido");

            return new PhoneNumber(phoneNumberDTO);
    }

}
