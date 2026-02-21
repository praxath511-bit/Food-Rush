package com.tap.DAO;

import java.util.List;

import com.tapModel.User;

public interface   User_DAO { 
	
	User getUser(int id);
   boolean addUser(User user);
    void updateUser(User user);
    void deletUser(int id);
    List<User> getAllUser();
}
