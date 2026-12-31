package flab.dealit.domain.user.controller;

import flab.dealit.domain.user.dto.data.UserDto;
import flab.dealit.domain.user.dto.request.UserCreateRequest;
import flab.dealit.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //회원 가입
    @PostMapping
    public ResponseEntity<UserDto> register(@RequestBody UserCreateRequest userCreateRequest) {
        UserDto userDto = userService.registerUser(userCreateRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    }

    //로그인

    //사용자 조회

    //비밀번호 변경

    //비밀번호 초기화

}
