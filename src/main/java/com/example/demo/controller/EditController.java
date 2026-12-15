package com.example.demo.controller;

import org.springframework.stereotype.Controller;

// バリデーションインポート
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;

// モデルAttributeのインポート
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// フォームクラスのジャバファイルのインポート
import com.example.demo.form.ReviewEditForm;
import com.example.demo.entity.Review; //class Reviewのエンティティ

// DIコンストラクタ省略する時は下記インポート利用
import lombok.RequiredArgsConstructor;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // フラッシュスコープする時に使用

@Controller
@RequiredArgsConstructor
public class EditController {

// レビュー編集画面表示リクエスト
  @PostMapping("/show-edit-form")
  // 引数にはレビューIDを追加したクラスから
  public String showEditForm(@ModelAttribute ReviewEditForm form) {
    return "edit-review";
  }

// レビュー 更新リクエスト
@PostMapping("/edit-review")
// 関数の仮引数には ReviewEditForm.java のフィールド定義が渡される
  public String editReview(@Validated @ModelAttribute ReviewEditForm form, BindingResult result) {

    // 入力エラーがある場合には レビュー編集画面に戻す
		if (result.hasErrors()) {
			return "edit-review";
		}

    // フォームの仮引数の中身,フォームオブジェクトのtoString()が呼出しされて確認できる
    System.out.println(form);
    return "confirm-edit-review";
  }

  // レビュー更新リクエスト,編集確認画面
  @PostMapping("/confirm-edit-review")
  public String confirmEditReview(@Validated ReviewEditForm form, BindingResult result, RedirectAttributes redirectAttributes) {

		// 入力エラーがある場合には レビュー登録画面に戻す
		if (result.hasErrors()) {
			return "edit-review";
		}

    // ここにはフォーム内容を保持しDB登録処理が入る
    Review r = new Review(); // 登録用のDTO生成
    // Mysqlで自動採番されるのがReviewIdだが、更新する時のキーとしてゲットしてきている
    r.setReviewId(form.getReviewId());
    r.setRestaurantId(form.getRestaurantId()); // 店舗IDをセットし、ゲットで取得する
    r.setUserId(form.getUserId());
    r.setVisitDate(form.getVisitDate());
    r.setRating(form.getRating());
    r.setComment(form.getComment());
  
    // 暫定で表示
    System.out.println("レビュー更新");
    System.out.println(r);

    /*  __________________フラッシュスコープにdata渡す説明
    org.springframework.web.servlet.mvc.support.RedirectAttributes はmodelのインタフェース拡張したもの。
    引数に渡されるときはオブジェクトのインスタンスとして振る舞う、オブジェクトに対してメソッドを呼ぶ
    */
    redirectAttributes.addFlashAttribute("msg", "(レビュー登録)");

    return  "redirect:/complete";
  }
}
