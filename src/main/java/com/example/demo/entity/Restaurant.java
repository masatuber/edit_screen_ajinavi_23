// DTO（Data Transfer Object）, 検索リストにもデータ受渡しを適用する
package com.example.demo.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor // Lombokのアノテーションでクラスの全てのフィールドを引数に受け取るコンストラクタを自動生成する
@NoArgsConstructor // クラスに付与すると、引数なしのコンストラクタ（デフォルトコンストラクタ）を自動生成
public class Restaurant {
  
  private int restaurantId;
  private String restaurantName;
  private String catchPhrase;
  private double averageRating; // 平均評価なので1.0-5.0小数点使用, 0.0はレビューなし

  // 平均評価表示関数
  public String formatAverageRating() {
    String result;

    if (averageRating == 0.0) {
      return result = "-";
    } else {
      /*　___Stringクラスのフォーマットメソッドで第一引数にフォーマット文字列、第二引数以降に埋め込む値を順番に渡す　___*/
      result = String.format("%.1f", averageRating);
    }

    return result;
  }
}
