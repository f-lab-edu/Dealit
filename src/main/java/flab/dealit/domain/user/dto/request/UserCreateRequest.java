package flab.dealit.domain.user.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record UserCreateRequest(

        @NotBlank(message = "사용자 이름은 필수입니다.")
        @Length(min = 1, max = 50, message = "이름의 길이는 1자 이상 50자 이하여야 합니다.")
        String name,

        @Length(min = 2, max = 20, message = "닉네임은 2자 이상 20자 이하로 입력해주세요.")
        String nickname,

        @NotBlank(message = "이메일은 필수입니다")
        @Email(message = "이메일 형식이 올바르지 않음")
        @Length(min = 1, max = 300, message = "이메일 길이는 1자 이상 300자 이하여야 합니다.")
        String email,

        @NotBlank(message = "비밀번호는 필수입니다")
        @Length(min = 8, max = 20 ,message = "비밀번호는 8자 이상 20자 이하여야 합니다.")
        String password
) {
        public UserCreateRequest {
                if (nickname != null && nickname.isBlank()) {
                        nickname = null;
                }
        }
}
