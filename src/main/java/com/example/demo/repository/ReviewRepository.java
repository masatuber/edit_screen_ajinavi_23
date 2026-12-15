package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Review;

public interface ReviewRepository {
  // DBの登録用にメソッド用意
  void add(Review review);

  // DBからレビュー一覧を取得する抽象メソッド
  List<Review> selectByRestaurantId(int restaurantId);
}
