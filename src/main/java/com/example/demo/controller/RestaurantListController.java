package com.example.demo.controller;

// テストデータに使用、 import java.util.ArrayList; 
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import lombok.RequiredArgsConstructor;

import com.example.demo.entity.Restaurant;
import com.example.demo.form.RestaurantSearchForm; // RestaurantSearchForm.javaから
import com.example.demo.service.RestaurantListService; // RestaurantListService.javaから

@Controller
@RequiredArgsConstructor
public class RestaurantListController {
// 利用するサービス層のオブジェをコンストラクタインジェクションでDIする
  private final RestaurantListService service;

  // ___最初のリクエスト, ゲットリクエストとする__
  @GetMapping("/top")
  private String restaurantList(@ModelAttribute RestaurantSearchForm form) {

    return "restaurant-list";
  }

  // ___検索リクエスト, ポストリクエストとする__
  @PostMapping("restaurant-search")
  private String restaurantSearch(@ModelAttribute RestaurantSearchForm form, Model model) {
/* ======部分一致検索の変数説明======
serviceフィールドにDIされたオブジェクトのリストラントリストサービスインタフェースから自作ファインドバイネームワイルドカード
抽象メソッドを呼び出す
データ型は後程決めるジェネリクスでリストラントリストのリスト型の変数リストに結果を代入する
ワイルドカードメソッドの引数は検索時の部分一致文字列を指定、フォームオブジェとして渡されるのでgetterを使用し
ワイルドカードメソッドの引数とする
==================================== */
    List<Restaurant> list = service.findByNameWildcard(form.getRestaurantName());

    model.addAttribute("restaurantList", list);
    return "restaurant-list";
  }
}

/*
テストデータ生成の説明
ジェネリクス（Generics）とは、クラスやメソッドで扱うデータ型をあとから指定できるようにし、コンパイル時に型チェックを行う仕組み
ジェネリクスがRestaurantのリストを定義
実装はアレイリストでjava.util パッケージにある要素数を後から自由に増減できる可変長のリストクラスを使用
Restaurantオブジェクトを3件追加する
AllArgsConstructorで Lombokのアノテーションでクラスの全てのフィールドを引数に受け取るコンストラクタを自動生成
された初期化コンストラクタを使用する
ニューしてリスト変数に追加している

  // ======仮で作成するリストデータ
  List<Restaurant> list = new ArrayList<Restaurant>();
  list.add(new Restaurant(1, "店舗１", "キャッチ１", 3.5));
  list.add(new Restaurant(2, "店舗２", "キャッチ２", 0.0));
  list.add(new Restaurant(3, "店舗３", "キャッチ３", 4.4444));
  // ======テストデータここまで

*/