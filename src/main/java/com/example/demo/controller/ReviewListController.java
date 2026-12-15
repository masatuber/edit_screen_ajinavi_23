package com.example.demo.controller;

// テストデータ時使用 import java.sql.Date;
// テストデータ時使用 import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import lombok.RequiredArgsConstructor;

// .javaファイルインポート
import com.example.demo.entity.Review;
import com.example.demo.form.ReviewSearchForm;
import com.example.demo.service.ReviewListService;

@Controller
@RequiredArgsConstructor
public class ReviewListController {

  private final ReviewListService service;

  // 検索リクエスト, フォームにはレビューサーチフォームのフィールド
  @PostMapping("/search-review")
  private String searchReview(@ModelAttribute ReviewSearchForm form, Model model) {

/*
フィールドサービスにDIされたオブジェクトのインタフェースにある抽象メソッドを呼び
あとから型を設定するジェネリクスがレビューのリスト型の変数リストに結果を代入する
実行されるメソッドの引数は検索対象の店舗IDです（フォームobjとして渡されたフォームのgetterでレストラントIDを指定）
*/ 
    List<Review> list = service.findByRestaurantId(form.getRestaurantId());

// 結果が0件より大きい場合はmodelにデータを格納,size()メソッドは、ArrayListやHashMap、HashSetなどのコレクションに入っている要素数を int 型で取得するため
    if(list.size() > 0) {
      // 属性名はレビューリスト、データはテストデータアレイリストを渡す
      model.addAttribute("reviewList", list);
    }

    return "review-list";
  }
}
/*=================テストデータ
    List<Review> list = new ArrayList<Review>();  // ジェネリクスがレビューのリストを作成
    // テストデータ1, エンティティレビューの5項目をセッターで設定 
    Review review = new Review();
    review.setReviewId(1);
    review.setRestaurantId(1);
    review.setUserId("user1");
    review.setVisitDate(Date.valueOf("2027-07-01"));
    review.setRating(3);
    review.setComment("comment1");
    // 配列に追加
    list.add(review);

// テストデータ2
		review = new Review();
		review.setReviewId(2);
		review.setRestaurantId(1);
		review.setUserId("user2");
		review.setVisitDate(Date.valueOf("2027-07-02"));
		review.setRating(4);
		review.setComment("comment2");
		list.add(review);
// テストデータここまで
*/