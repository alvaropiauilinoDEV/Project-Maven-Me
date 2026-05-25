package br.com.alvaroproject.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.com.alvaroproject.dto.UserDTO;
import br.com.alvaroproject.model.UserModel;

@Mapper
public interface UserMapper {

    @Mapping(source = "id", target = "code")
    @Mapping(source = "name", target = "userName")
    UserModel toModel(final UserDTO dto);

    @Mapping(source = "code", target = "id")
    @Mapping(source = "userName", target = "name")
    UserDTO toDTO(final UserModel model);

}