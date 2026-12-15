package com.example.demo.form;
// sql Dateはデータベース（SQL）の DATE 型（年・月・日のみ）を扱うためのクラス
import java.sql.Date;

import jakarta.validation.constraints.Max; //---ここからバリデーションで使用
import jakarta.validation.constraints.Min; 
import jakarta.validation.constraints.NotNull; 
import jakarta.validation.constraints.Past; 
import jakarta.validation.constraints.Size; //バリデーションで使用---- ここまで
// （ロンボク）Javaの定型コード（getter/setterやコンストラクタ）をアノテーションの付与だけでコンパイル時に自動生成、簡単に書くためのライブラリ
import lombok.Data;

// レビュー登録用のフォームクラス定義
@Data
public class ReviewEditForm {
  @NotNull(message="入力してください")
  @Min(value=1, message="正の整数を入力してください。")
  private Integer reviewId;

  @NotNull(message="入力してください")
  @Min(value=1, message="正の整数を入力してください。")
  private Integer restaurantId;

// レビュー登録画面、登録確認画面で表示するために追加した
  private String restaurantName;

  @Size(min=4, max=16,  message="4文字から16文字で指定してください。")
  private String userId;

  // 過去の日付を指定させる、未来の日付はバリデーションではじく、型変換ミスもある
  @Past(message="今日以前の日付を入力してください。")
  private Date visitDate;

  // 数値の 型変換ミスもある
  @NotNull(message="入力してください。")
  @Min(value=1, message="1-5で指定してください。")
  @Max(value=5, message="1-5で指定してください。")
  private Integer rating;

  @Size(min=1, max=128, message="1文字から128文字で指定してください。")
  private String comment;
  // Integer（ラッパークラス）nullを扱える
}