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

    @JsonInclude(JsonInclude.Include.NON_EMPTY)   // 비어 있으면 응답에서 생략
    private Map<String, Object> details = new HashMap<>();

    public ErrorResponse(Exception exception) {
        this.exceptionName = exception.getClass().getSimpleName();
        this.message = exception.getMessage();
        this.details = new HashMap<>();
    }
}
