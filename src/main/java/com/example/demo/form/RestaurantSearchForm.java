package com.example.demo.form;

import lombok.Data;

@Data // ゲッターセッターを使用したいから
public class RestaurantSearchForm {
  
  // 検索条件の店舗名
  private String restaurantName;

}
