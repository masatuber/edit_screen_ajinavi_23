package com.example.demo.controller;

import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
// ショウレビューformでgetしていたが必要ない import org.springframework.web.bind.annotation.GetMapping;
// バリデーションインポート
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
// モデルAttributeのインポート
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// フォームクラスのジャバファイルのインポート
import com.example.demo.form.ReviewRegistForm;
import com.example.demo.service.RegistService;
import com.example.demo.entity.Review; //class Reviewのエンティティ

// DIコンストラクタ省略する時は下記インポート利用
import lombok.RequiredArgsConstructor;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // フラッシュスコープする時に使用

// DIのコンストラクタ生成インポート
//import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequiredArgsConstructor
public class RegistController {
  private final RegistService service;

// DIする時の初期化用のコンストラクタ、省略しないバージョン,リクワイアードArgsコンストラクタを使用すると4行分なくてよい
  // @Autowired
  // public ReviewController(RegistService service) {
  //   this.service = service;
  // }

// レビュー登録画面表示リクエスト
  @PostMapping("/show-review-form")
  public String showReviewForm(@ModelAttribute ReviewRegistForm form) {
    return "regist-review";
  }

  // 登録画面からの戻り
  @PostMapping("/show-review-form-ret")
  public String showReviewFormRet(@ModelAttribute ReviewRegistForm form) {
    // 仮引数にモデルアノテーションあるのはJava の規定値で初期化されてMOdelに格納されるため
    return "regist-review";
  }

// レビュー登録の登録画面
  @PostMapping("/regist-review")

// 関数の仮引数には ReviewRegistForm.java のフィールド定義が渡される
  public String registReview(@Validated @ModelAttribute ReviewRegistForm form, BindingResult result) {

    // 入力エラーがある場合には レビュー登録画面に戻す
		if (result.hasErrors()) {
			return "regist-review";
		}

    // フォームの仮引数の中身,フォームオブジェクトのtoString()が呼出しされて確認できる
    System.out.println(form);
    return "confirm-regist-review";
  }

  // レビュー登録リクエスト,登録確認画面
  @PostMapping("/confirm-regist-review")
// アノテーションない理由：modelに格納する用途でなく、引数で受け取ったフォームを使用する
// 入力結果の5項目をフォームオブジェクトで受取るため
// 完了のメッセージをモデル経由で次のHTMLに渡したいからモデル引数を用意
  public String confirmRegistReview(@Validated ReviewRegistForm form, BindingResult result, RedirectAttributes redirectAttributes) {

		// 入力エラーがある場合には レビュー登録画面に戻す
		if (result.hasErrors()) {
			return "regist-review";
		}


    // ここにはフォーム内容を保持しDB登録処理が入る
    Review r = new Review(); // 登録用のDTO生成
    r.setRestaurantId(form.getRestaurantId()); // 店舗IDをセットし、ゲットで取得する
    r.setUserId(form.getUserId());
    r.setVisitDate(form.getVisitDate());
    r.setRating(form.getRating());
    r.setComment(form.getComment());
    // エンティティのインタフェースメソッドにレビューを渡す
    service.regist(r);

    /*  __________________フラッシュスコープにdata渡す説明
    org.springframework.web.servlet.mvc.support.RedirectAttributes はmodelのインタフェース拡張したもの。
    引数に渡されるときはオブジェクトのインスタンスとして振る舞う、オブジェクトに対してメソッドを呼ぶ
    */
    redirectAttributes.addFlashAttribute("msg", "(レビュー登録)");

    return  "redirect:/complete";
  }
}
