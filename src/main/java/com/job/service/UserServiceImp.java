package com.job.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.entity.User;
import com.job.repository.UserRepository;
 
@Service
public class UserServiceImp implements UserService 
{

	@Autowired	
    private UserRepository repo ;  
	
	@Override
	public boolean registerMethod(User user) 
	{
	   try
	   {
	     if(repo.existsByEmail(user.getEmail()))
	    {
	 	  System.out.println("Email already exists ") ;
		  return false;
	    }
	   
	     repo.save(user);
		 return true;
	   }
		catch(Exception i) 
	   {
			System.out.println(i);
			return false;
	   }
	}

	@Override
	public boolean loginMethod(String email, String password) 
	{
		  User validEmail=repo.findByEmail(email);
		 if(validEmail!=null && validEmail.getPassword().equals(password))
		 {
			return true;
		 }
		 
		 else
		 {
		   return false;
		 } 
	}
	
}
