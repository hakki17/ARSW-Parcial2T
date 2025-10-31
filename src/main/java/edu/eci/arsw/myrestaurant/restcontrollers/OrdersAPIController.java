/*
 * Copyright (C) 2016 Pivotal Software, Inc.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package edu.eci.arsw.myrestaurant.restcontrollers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.eci.arsw.myrestaurant.services.OrderServicesException;
import edu.eci.arsw.myrestaurant.services.RestaurantOrderServices;

@RestController
@RequestMapping("/orders")
public class OrdersAPIController {

    @Autowired
    private RestaurantOrderServices orderServices;

    @GetMapping
    public ResponseEntity<?> getAllOrders() {
        try {
            List<Map<String, Object>> orders = new ArrayList<>();
            for (Integer table : orderServices.getTablesWithOrders()) {
                Map<String, Object> data = new HashMap<>();
                data.put("order", orderServices.getTableOrder(table));
                data.put("total", orderServices.calculateTableBill(table));
                orders.add(data);
            }
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (OrderServicesException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

}
