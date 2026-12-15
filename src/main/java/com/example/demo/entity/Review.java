package com.example.demo.entity;

import java.sql.Date;
import lombok.Data;

@Data   // printlnのReviewオブジェクトの jva.lang.objectからtoStringメソッドをオーバーライドで呼び出す、通常ではハッシュ値が表示される
public class Review {
  private Integer reviewId;
  private Integer restaurantId;
  private String userId;
  private Date visitDate;
  private Integer rating;
  private String comment;
}
