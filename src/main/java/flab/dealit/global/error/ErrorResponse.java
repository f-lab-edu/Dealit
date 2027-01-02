package flab.dealit.global.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ErrorResponse {

    private String exceptionName;
    private String message;
    private Map<String, Object> details = new HashMap<>();

    public ErrorResponse(BusinessException exception) {
        this.exceptionName = exception.getClass().getSimpleName();
        this.message = exception.getMessage();
        this.details = exception.getDetails();
    }

    public ErrorResponse(Exception exception) {
        this.exceptionName = exception.getClass().getSimpleName();
        this.message = BaseErrorCode.INTERNAL_SERVER_ERROR.getMessage();
        this.details = new HashMap<>();
    }
}
