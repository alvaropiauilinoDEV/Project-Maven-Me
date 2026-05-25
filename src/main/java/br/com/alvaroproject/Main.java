package br.com.alvaroproject;

import br.com.alvaroproject.dto.UserDTO;
import br.com.alvaroproject.mapper.UserMapper;
import br.com.alvaroproject.model.UserModel;

import java.time.LocalDate;

import org.mapstruct.factory.Mappers;

public class Main {
    private static UserMapper mapper = Mappers.getMapper(UserMapper.class);
    
    public static void main(String[] args) {
        var model = new UserModel();
        model.setCode(1);
        model.setUserName("Anchieta");
        model.setBirthday(LocalDate.now().minusYears(20));
        System.out.println(mapper.toDTO(model));


        var dto = new UserDTO();
        dto.setId(2);
        dto.setName("Alvaro");
        dto.setBirthday(LocalDate.now().minusYears(30));
        System.out.println(mapper.toModel(dto));
        
        
    }
  


    
} 