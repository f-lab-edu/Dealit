package flab.dealit.domain.user.mapper;

import flab.dealit.domain.user.dto.data.UserDto;
import flab.dealit.domain.user.dto.request.UserCreateRequest;
import flab.dealit.domain.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "locked", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toEntity(UserCreateRequest request);

    UserDto toDto(User user);
}
