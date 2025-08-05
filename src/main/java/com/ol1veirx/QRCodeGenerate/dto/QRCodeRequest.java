package com.ol1veirx.QRCodeGenerate.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class QRCodeRequest {

    @NotBlank(message = "O texto não pode estar vazio")
    @Size(max = 2000, message = "O texto deve ter no máximo 2000 caracteres")
    private String text;

    @Size(max = 50, message = "O texto deve ter no máximo 50 caracteres.")
    private String titleQrCode;

    @Min(value = 100, message = "Largura mínima é 100px")
    @Max(value = 1000, message = "Largura máxima é 1000px")
    private Integer width = 300;

    @Min(value = 100, message = "Altura mínima é 100px")
    @Max(value = 1000, message = "Altura máxima é 1000px")
    private Integer height = 300;

    private String format = "PNG";
}
