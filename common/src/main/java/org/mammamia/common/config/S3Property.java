package org.mammamia.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "s3")
public record S3Property(
    String cloudFrontBaseUrl,
    String profileImageBucket,
    String storeImageBucket,
    String menuImageBucket
) {
}
