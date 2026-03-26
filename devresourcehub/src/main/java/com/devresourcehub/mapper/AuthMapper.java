// OWNED BY TEAM MEMBER A – DO NOT MODIFY
package com.devresourcehub.mapper;

import com.devresourcehub.dto.RegisterRequest;
import com.devresourcehub.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(RegisterRequest request);
}
