package flab.dealit.domain.user.exception;

import flab.dealit.global.error.BusinessException;
import flab.dealit.global.error.ErrorCode;

public class UserException extends BusinessException {
    public UserException(ErrorCode errorCode) {
        super(errorCode);
    }
}
