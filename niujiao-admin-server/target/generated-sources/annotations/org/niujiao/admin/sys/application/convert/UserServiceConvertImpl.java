package org.niujiao.admin.sys.application.convert;

import javax.annotation.processing.Generated;
import org.niujiao.admin.sys.application.dto.UserCreateDTO;
import org.niujiao.admin.sys.domain.User;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-03T14:16:08+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Homebrew)"
)
@Component
public class UserServiceConvertImpl implements UserServiceConvert {

    @Override
    public User convert(UserCreateDTO userCreateDTO) {
        if ( userCreateDTO == null ) {
            return null;
        }

        User user = new User();

        user.setUserName( userCreateDTO.getUserName() );
        user.setNickName( userCreateDTO.getNickName() );
        user.setPhone( userCreateDTO.getPhone() );
        user.setPassword( userCreateDTO.getPassword() );

        return user;
    }
}
