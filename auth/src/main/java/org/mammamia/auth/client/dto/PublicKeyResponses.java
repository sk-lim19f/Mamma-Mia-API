package org.mammamia.auth.client.dto;

import java.util.List;

public record PublicKeyResponses(
    List<PublicKeyResponse> keys
) {
    public record PublicKeyResponse(
        String kid,
        String kty,
        String alg,
        String use,
        String n,
        String e
    ) {
    }
}
