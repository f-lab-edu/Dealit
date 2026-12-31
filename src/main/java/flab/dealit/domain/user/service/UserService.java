package flab.dealit.domain.user.service;

import flab.dealit.domain.user.dto.data.UserDto;
import flab.dealit.domain.user.dto.request.UserCreateRequest;

public interface UserService {

    //사용자 저장
    UserDto registerUser(UserCreateRequest request);

}
