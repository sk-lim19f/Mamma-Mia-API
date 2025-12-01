package org.mammamia.auth.query.domain.service.dto;

public record GetOauthMemberInfoOutput(
    String socialId,
    String email
) {
}
