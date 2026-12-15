package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Review;

public interface ReviewListService {
// 業務処理として店舗IDを元にレビューリストを取得する抽象メソッド, 引数は検索対象のレストラントID
  List<Review> findByRestaurantId(int restaurantId);

}
