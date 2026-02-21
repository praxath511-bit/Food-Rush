package com.tap.DAO;

import java.util.List;

import com.tapModel.Menu;

public interface Menu_DAO {
	
	Menu getMenu(int menuId);
	void addMenu(Menu m);
	void updateMenu(Menu m);
	void deletMenu(int  muneId);
	List<Menu> getMenuByRestaurnt(int restaurantId);
	
 
	

}
