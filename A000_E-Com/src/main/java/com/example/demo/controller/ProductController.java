package com.example.demo.controller;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.ProductDTO;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ImageService;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	ProductService service;

	@Autowired
	CategoryService cservice;
	
	@Autowired
	ImageService imageService;
//	
	@Value("${project.image}")
	String path;
	
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/")
	public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO dto, @RequestParam("category_id") Long cid) {
		dto.setCategory(cservice.retrive(cid));
		ProductDTO created = service.create(dto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/")
	public ResponseEntity<List<ProductDTO>> list() {
		

		List<ProductDTO> dtos = service.list();
		dtos.stream().map(p->{
			p.setImage("localhost:8080/products/image/"+p.getImage());
			return p;
		}).collect(Collectors.toList());
		
		return new ResponseEntity<>(dtos, HttpStatus.OK);
		
	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<ProductDTO> retrive(@PathVariable Long id) {
		ProductDTO product = service.retrive(id);
		return ResponseEntity.ok(product);
	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<ProductDTO> update(@RequestBody ProductDTO dto, @PathVariable Long id) {
		ProductDTO updated = service.update(dto, id);
		return ResponseEntity.ok(updated);
	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.ok("Product Deleted Successfully");
	}

//	@GetMapping("category/{categoryId}")
//	public ResponseEntity<List<ProductDTO>> getProductByCategory(@PathVariable Long categoryId){
//		List<ProductDTO> products= service.findByCategory(categoryId);
//		return new ResponseEntity<>(products, HttpStatus.OK);
//		
//	}

	
						// pid=productId kis product k Liye Image upload karnii he
	@PostMapping("/image/{pid}")													// MultipartFile = matlab Front end see aane valii file 
	public ResponseEntity<ProductDTO> uploadImage(@PathVariable("pid") Long pid ,@RequestParam("file") MultipartFile file){
		
		//System.out.println(file.getOriginalFilename());
		System.out.println(path);
		ProductDTO dto = service.retrive(pid);
		String filename = imageService.uploadImage(path, file);
		dto.setImage(filename);
	
	ProductDTO updated = service.update(dto, pid);
		return new ResponseEntity<>(updated,HttpStatus.CREATED);
	} //yaha pe hum API callkarenge tooh ooh path 
	
	@GetMapping("/image/{imageName}")
	public ResponseEntity<byte[]> getImage(@PathVariable String imageName) throws IOException {

	    String fullPath = path + File.separator + imageName;

	    byte[] image = Files.readAllBytes(Paths.get(fullPath));

	    // detect file type
	    String contentType = Files.probeContentType(Paths.get(fullPath));

	    return ResponseEntity
	            .ok()
	            .contentType(MediaType.parseMediaType(contentType))
	            .body(image);
	    
	    
	}
	
	

}







