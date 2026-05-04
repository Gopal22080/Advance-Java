package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.userDTO;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {


		@Autowired
		RoleService roleService;
		
		@Autowired
		UserService service;
		
		//1 GET /product/user/1
		//User id = 1 ke products chahiye ohk fir /URL se 1 aaya/ @PathVariable usko userId me store karega  /userId = 1
		//
		
		@GetMapping("/role/{roleId}")
		public ResponseEntity<List<userDTO>> getUserByRole(@PathVariable Long roleId) {
		 List<userDTO> users =service.findByRole(roleId);  	
			return new ResponseEntity<>(users, HttpStatus.OK);
		}
		//2 Fir controller service ko call karega /service.findByUsers(1)
		//3 service layer me gaya /userServiceIMPL
		
		
		@PostMapping("/")
		public ResponseEntity<userDTO> create(@RequestBody userDTO dto,@RequestParam("role") Long rid)
		{
	        dto.setRole(roleService.retrive(rid));
			userDTO createUser =  service.create(dto);
			System.out.println(createUser.getId());
			return new ResponseEntity<>(createUser,HttpStatus.CREATED);			
		}
		@GetMapping("/")
		public ResponseEntity<List<userDTO>> list()
		{
			List<userDTO> all = service.list();
			return new ResponseEntity<>(all,HttpStatus.OK);
		}
		
		@GetMapping("/{id}")
		public ResponseEntity<userDTO> retrive(@PathVariable("id") Long id) {
			userDTO udto = service.retrive(id);
			return new ResponseEntity<>(udto,HttpStatus.OK);
		}
		
		@PutMapping("/{id}")
		public ResponseEntity<userDTO> update(@RequestBody userDTO user,@PathVariable("id") Long id,@RequestParam("role") Long rid)
		{
			user.setRole(roleService.retrive(rid));
			userDTO updated = service.update(user, id);
			return new ResponseEntity<>(updated,HttpStatus.CREATED);
			
		}
		
		@DeleteMapping("/{id}")
		public ResponseEntity<String> delete(@PathVariable("id") Long id) {
			service.delete(id);
			return new ResponseEntity<>("User Deleted Success Fully", HttpStatus.OK);
		}
		

}