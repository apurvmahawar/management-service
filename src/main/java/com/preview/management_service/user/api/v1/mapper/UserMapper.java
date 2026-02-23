package com.preview.management_service.user.api.v1.mapper;

import com.preview.management_service.common.MappingExpression;
import com.preview.management_service.config.MapperConfig;
import com.preview.management_service.user.User;
import com.preview.management_service.user.api.v1.dtos.UserCreateRequestDto;
import com.preview.management_service.user.api.v1.dtos.UserDto;
import com.preview.management_service.user.api.v1.dtos.UserUpdateRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(config = MapperConfig.class)
public interface UserMapper {

    @Mapping(target = "id", expression = MappingExpression.RANDOM_UUID)
    User toUser(UserCreateRequestDto createRequestDto);

    @Mapping(target = "id", source = "userId")
    User toUser(UUID userId, UserUpdateRequestDto createRequestDto);

    UserDto toUserDto(User user);

}
