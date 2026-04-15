package com.company.recruitment.mapper;

import com.company.recruitment.dto.UserDto;
import com.company.recruitment.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T20:41:41+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDto toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto.UserDtoBuilder userDto = UserDto.builder();

        userDto.roles( rolesToStringSet( user.getRoles() ) );
        userDto.active( user.isActive() );
        userDto.createdAt( user.getCreatedAt() );
        userDto.email( user.getEmail() );
        userDto.emailVerified( user.isEmailVerified() );
        userDto.firstName( user.getFirstName() );
        userDto.id( user.getId() );
        userDto.lastName( user.getLastName() );
        userDto.phone( user.getPhone() );

        return userDto.build();
    }
}
