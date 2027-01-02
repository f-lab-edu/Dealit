package flab.dealit.domain.user.exception;

import flab.dealit.global.error.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum UserErrorCode implements ErrorCode {

    EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT.value(), "중복된 이메일로 가입할 수 없습니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND.value(), "사용자 정보가 없습니다.");
    private final int status;
    private final String message;

    @Override
    public String getErrorCodeName() {return name();}
}
