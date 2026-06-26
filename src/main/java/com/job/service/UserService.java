package com.job.service;

import com.job.entity.User;

public interface UserService 
{

   boolean registerMethod(User user);
   boolean loginMethod(String email,String password);
   
}
