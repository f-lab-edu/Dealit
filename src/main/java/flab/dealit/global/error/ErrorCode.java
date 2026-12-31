package flab.dealit.global.error;

public interface ErrorCode {
    int getStatus();

    String getMessage();

    String getErrorCodeName();
}
