package gr.hua.dit.mycitygov.web.rest.model;

import gr.hua.dit.mycitygov.web.rest.ClientAuthResource;

/**
 * @see ClientAuthResource
 */
public record ClientTokenResponse(
    String accessToken,
    String tokenType,
    long expiresIn
) {}
