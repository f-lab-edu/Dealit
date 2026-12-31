package flab.dealit.global.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum BaseErrorCode implements ErrorCode {

    // 400
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST.value(), "잘못된 입력값입니다."),
    INVALID_SORT_DIRECTION(HttpStatus.BAD_REQUEST.value(), "sortDirection은 'ASCENDING' 또는 'DESCENDING'만 가능합니다."),
    INVALID_SORT_BY(HttpStatus.BAD_REQUEST.value(), "유효하지 않은 'sortBy' 값입니다."),
    INVALID_CURSOR(HttpStatus.BAD_REQUEST.value(), "cursor는 'yyyy-MM-ddTHH:mm:ss' 형식이어야 합니다."),

    // 401, 403, 404, 409, 429
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED.value(), "로그인이 필요합니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN.value(), "접근 권한이 없습니다."),
    NOT_FOUND(HttpStatus.NOT_FOUND.value(), "리소스를 찾을 수 없습니다."),
    CONFLICT(HttpStatus.CONFLICT.value(), "이미 존재하거나 현재 상태와 충돌하는 요청입니다."),
    TOO_MANY_REQUESTS(HttpStatus.TOO_MANY_REQUESTS.value(), "요청 한도를 초과했습니다. 잠시 후 다시 시도해주세요."),

    // 500, 503
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR.value(), "서버 내부 오류가 발생했습니다."),
    SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE.value(), "서비스 점검 중입니다.");

    private final int status;
    private final String message;

    @Override
    public String getErrorCodeName() {return name();}
}
