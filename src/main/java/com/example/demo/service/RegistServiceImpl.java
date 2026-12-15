package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Review; // レビューjavaから
import com.example.demo.repository.ReviewRepository; // レポジトリから
//初期コンストラクタ生成用のインポート
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistServiceImpl implements RegistService {
  private final ReviewRepository repository; // インタフェースRegistRepository型の変数

  @Override
  public void regist(Review review) {
    repository.add(review);
  }
}
