package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Restaurant;

public interface RestaurantListService {
  // 業務処理として店舗名の部分一致検索を行う抽象メソッドを使用

	List<Restaurant> findByNameWildcard(String restaurantName);
	
}
