package com.example.demo.repository;

import com.example.demo.entity.Restaurant;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class RestaurantRepositoryImpl implements RestaurantRepository {
// DIコンテナにjdbcオブジェがビーンに設定
  private final JdbcTemplate jdbcTemplate;

  @Override
  public List<Restaurant> selectByNameWildcard(String restaurantName) {

    String sql = 
    "SELECT " +   // レストランを表す3項目（カラム）に平均評価の集計値を設定
    " mr.restaurant_id, " +
    " mr.restaurant_name, " +
    " mr.catch_phrase, " +
    " COALESCE(AVG(tr.rating), 0.0) average_rating " +  // AVGは平均関数,COALESCEはt_reviewのレコードが存在しないレストランは平均してもNULLになるからコアレス関数利用
    " FROM " +
    " m_restaurant mr " +  // m_restaurantとt_reviewを外部結合する
    " LEFT OUTER JOIN t_review tr " +   // 左側 m_restaurantからは全権取得する、内部結合はレビューが存在しないレストランが抽出されないことになるため外部結合
    " ON mr.restaurant_id = tr.restaurant_id" +  // 結合条件はrestaurant_idが一致するという条件。
    " WHERE " +   // WHERE句ではrestaurant_nameの部分一致で
    " mr.restaurant_name LIKE ? " +  // 部分一致検索にはLIKE演算子を使用する、検索対象の文字列はプレースホルダーに設定すること
    " GROUP BY " +    //  GROUP BY でグループ化する,レストランごとに集計したい
    " mr.restaurant_id, " +
    " mr.restaurant_name," +
    " mr.catch_phrase " +  // グループ化はここまで
    " ORDER BY" +   // 今回は並び順の指定は考えてないが、ここではrestaurant_idを起点にし、昇順にしている
    " mr.restaurant_id ";

    // プレースホルダーの値設定,Pに代入 文字列の部分一致検索はワイルドカード%を前後につける
    String p = "%" + restaurantName + "%";

    // SQLで検索、queryForListは、SELECT文の検索結果をList形式で取得するメソッド（Spring JDBCの機能）
    // 戻り値をMap型のリスト変数に代入する、1件のレストラン情報がMapオブジェクトになり、件数分の配列に格納される    
    List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, p);

    // 値の取得→結果の格納
    List<Restaurant> result = new ArrayList<Restaurant>();  // 結果の初期化

    // 繰返し、リストはMap型だが、Restaurant型に変換し結果変数に代入される
    // Mapデータをone変数に入れて順に処理
    for(Map<String, Object> one : list) {
      Restaurant restaurant = new Restaurant();

      // Mapのゲットメソッドでキー名（属性指定）レストラントIDを指定し取得、イントキャストしてsetterを使って、レストラントオブジェクトに設定している
      // setterが必要な理由は privateなフィールド（変数）に外部から安全に値を読み書きするためのメソッドでエンティティレストラントはプライベートです
      restaurant.setRestaurantId((int)one.get("restaurant_id"));
      restaurant.setRestaurantName((String)one.get("restaurant_name"));
      restaurant.setCatchPhrase((String)one.get("catch_phrase"));
      
      // BigDecimal型で集計値が返ってくる、Mapから取得する時はオブジェクト型一旦変換を挟む
      // ダブルバリュウメソッドでダブル型に変換してdに代入する
      double d = ((BigDecimal)one.get("average_rating")).doubleValue();
      restaurant.setAverageRating(d);

      result.add(restaurant);

    }

    return result;
  }
}
