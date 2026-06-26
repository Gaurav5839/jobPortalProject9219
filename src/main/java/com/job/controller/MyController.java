package com.job.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


import com.job.entity.User;
import com.job.repository.UserRepository;
import com.job.service.UserServiceImp;

@Controller
public class MyController 
{
	@Autowired
	private UserServiceImp service;
	
	@Autowired	
    private UserRepository repo ;  
	
	
	@GetMapping("/registerPage")
	public String openRegisterPage(Model model)
	{
		model.addAttribute("user" ,new User());
		return "register";
	}
	
	@PostMapping("/registerForm")
	public String submitForm(@ModelAttribute("user") User user,Model model)
	{ 
		boolean status =service.registerMethod(user);
		if(status)
		{
		   model.addAttribute("sucsesMsg","Form submited sucssesfully");
		}
		
		else
		{
			 model.addAttribute("errorMsg","Email already exist");

		}
		return"register";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage(Model model)
	{
		model.addAttribute("user",new User());
		return "login";
	}
	
	@PostMapping("/loginForm")
	public String submitLoginPage(@ModelAttribute("user") User user ,Model model)
	{
		boolean status=service.loginMethod(user.getEmail(),user.getPassword());
		if(status)
		{
		      model.addAttribute("sucsesMsg","user login  sucssesfully");
		}
		
		else
		{
			  model.addAttribute("errorMsg","User Not Login Succesfully");
		}
		 return"login";
	}
	
	
	
	
	@GetMapping("/uploadPage")
    public String uploadPage() 
	{
        return "resume_upload";
    }

    @PostMapping("/uploadResume")
    public String uploadResume(@RequestParam("resume") MultipartFile resume, @RequestParam("email") String email,
                               RedirectAttributes redirectAttributes)
    {

        try {
            // 1. Find user by email
            User user = repo.findByEmail(email);

            if (user == null)
            {
                redirectAttributes.addFlashAttribute("error", "User not found!");
                return "redirect:/uploadPage";
            }

            // 2. Create upload folder
            String folder = "uploads/";
            File dir = new File(folder);
            if (!dir.exists()) 
            {
                dir.mkdir();
            }

            // 3. Create unique file name
            String fileName = System.currentTimeMillis() + "_" + resume.getOriginalFilename();
            Path path = Paths.get(folder + fileName);

            // 4. Save file to server
            Files.write(path, resume.getBytes());

            // 5. Save file path inside database
            user.setResumePath("/uploads/" + fileName);
            repo.save(user);

            // 6. Show success message
            redirectAttributes.addFlashAttribute("success", "Resume Upload Successful!");

            return "redirect:/uploadPage";

        } 
        catch (Exception e) 
        {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Upload Failed!");
            return "redirect:/uploadPage";
        }
    }
    
}
	
	
