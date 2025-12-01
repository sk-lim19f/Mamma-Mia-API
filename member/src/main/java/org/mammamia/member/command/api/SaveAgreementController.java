package org.mammamia.member.command.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.api.dto.SaveAgreementRequest;
import org.mammamia.member.command.api.dto.SaveAgreementResponse;
import org.mammamia.member.command.executor.SaveAgreementExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class SaveAgreementController {

    private final SaveAgreementExecutor saveAgreementExecutor;

    @PostMapping("/agreements")
    public ResponseEntity<SaveAgreementResponse> save(@RequestBody SaveAgreementRequest request) {
        SaveAgreementResponse response = saveAgreementExecutor.execute(request);
        return ResponseEntity.ok(response);
    }
}
