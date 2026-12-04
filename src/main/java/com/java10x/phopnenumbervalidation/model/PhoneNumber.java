package com.java10x.phopnenumbervalidation.model;


import com.java10x.phopnenumbervalidation.dto.PhoneNumberDTO;
import lombok.Getter;
import lombok.ToString;

@ToString
@Getter
public class PhoneNumber {
    String numero;
    String pais;
    String codigo_nacional;
    String estado;
    String tipo_de_linha;
    String operadora;

   // @Override
   // public String toString() {
     //   return "number: " + number +
      //            "\ncountry: " + country +
     //           "\n countryCode: " + countryCode +
      //          "\n location: " + location +
      //          "\n linetype: " + linetype +
     //           "\n operadora: " + operadora;
   // }

    public PhoneNumber(PhoneNumberDTO phoneNumber) {
        this.numero = phoneNumber.number();
        this.pais = phoneNumber.country();
        this.codigo_nacional = phoneNumber.country_prefix();
        this.estado = phoneNumber.location();
        this.tipo_de_linha = phoneNumber.line_type();
        this.operadora = phoneNumber.operadora();
    }



}
