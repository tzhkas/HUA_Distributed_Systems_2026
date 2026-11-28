package gr.hua.dit.mycitygov.core.port.dto;

/**
 * SendSmsRequest DTO.
 */
public record SendSmsRequest(String e164, String content) {}
