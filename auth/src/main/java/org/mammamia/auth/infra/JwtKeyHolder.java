package org.mammamia.auth.infra;

import javax.crypto.SecretKey;

public record JwtKeyHolder(SecretKey key) {
}
