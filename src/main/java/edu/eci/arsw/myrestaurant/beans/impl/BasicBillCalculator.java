package edu.eci.arsw.myrestaurant.beans.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import edu.eci.arsw.myrestaurant.beans.BillCalculator;
import edu.eci.arsw.myrestaurant.model.Order;
import edu.eci.arsw.myrestaurant.model.RestaurantProduct;

@Service
public class BasicBillCalculator implements BillCalculator {

	@Override
	public int calculateBill(Order o,Map<String,RestaurantProduct> productsMap) {
		int total=0;
		for (String p:o.getOrderedDishes()){
                    RestaurantProduct rp=productsMap.get(p);
                    total+=o.getDishOrderedAmount(p)*rp.getPrice();                    
		}
		return total;
	}

}
