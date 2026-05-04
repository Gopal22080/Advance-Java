package com.example.demo.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImageServiceImpl implements ImageService{

	@Override
	public String uploadImage(String path, MultipartFile file) {
		// TODO Auto-generated method stub
		
		String filename = file.getOriginalFilename();
		
		try {
			
			
			File f = new File(path); // ek folder ka refrence banaya aagar aslii folder ho ya naa hoo
			
			if(!f.exists()) {//check kar raha hee kya folder already exist he aaagar nahii hee tooh mkdir-
				f.mkdir(); // Jo naya folder Create karta he
				//etle je path aaipu eeh path par file nii hoy tooh new folder create kare
				//mkdir()-iska kam hii new single Folder create karna heee
				//mkdirs()-aagar multiple folder create karna he tooh 
				
			}
			String filePath = path + File.separator+filename;
			Files.copy(file.getInputStream() , Paths.get(filePath));
			
		} catch (IOException e) {
			
			// TODO Auto-generated catch block
			
			
			
			e.printStackTrace();
		}
		
		
		
		return filename;
	}

}
