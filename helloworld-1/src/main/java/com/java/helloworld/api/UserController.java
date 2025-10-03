package com.java.helloworld.api;

import com.java.helloworld.dto.UserDTO;
import com.java.helloworld.service.UserEntityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api/v1")
@RequiredArgsConstructor
public class UserController {

	private final UserEntityService userEntityService;
	
	@PostMapping(path = "/add")
	public ResponseEntity<String> addUserToDatabase(@RequestBody UserDTO user) {
		
		String response = userEntityService.addUser(user);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(response);
	}
}
