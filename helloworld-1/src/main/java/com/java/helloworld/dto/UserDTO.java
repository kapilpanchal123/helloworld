package com.java.helloworld.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String username;
	private String email;
	private String firstname;
	private String lastname;
	private Integer age;
	private List<String> listOfStrings;
	private Map<String, Integer> mapOfValues;
	private List<UserDTO> userDTO;
	private Map<String, UserDTO> mapOfObjects;
}
