package com.example.demo.aop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

  // ビフォアーアドバイス、共通処理を入れる対象メソッドの前に実行するアドバイス
  @Before("execution(* com.example.demo.service.*.*(..))")  // オプションとしてポイントカット式を記述(対象を指定して実行するというexecution指示子です)
  
  // アドバイスをメソッドのログビフォアーとして定義
  public void logBefore(JoinPoint joinPoint) { // 引数のジョインポイントは対象となる場所を示す、service層の各メソッドが今回の対象

    // 下に定義あるアウトプットログを呼ぶ
    outputLog("メソッド開始", joinPoint);

    }

    // 対象メソッドが正常終了した後に実行するアドバイス, ポイントカット式は同じ
    @AfterReturning("execution(* com.example.demo.service.*.*(..))")

    // アドバイスをメソッドログアフターとして定義
      public void logAfter(JoinPoint joinPoint) {

        // 前回との違いは文字列の内容が違う
        outputLog("メソッド終了", joinPoint);
      }
  
      // 共通ログ出力メソッド　2回呼び出しあり
      private void outputLog(String str, JoinPoint joinPoint) {

        /*  現在時刻文字列取得（フォーマット指定）
        DateTimeFormatter は日付時刻の文字列形式を定義するクラス
        .ofPattern は、指定したパターン文字列をもとに日付・時刻のフォーマットや文字列からのパースを行う DateTimeFormatter を作成するメソッド
        */
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // LocalDateTime→java.time パッケージの説明 現在の日時を取得して指定した書式（DateTimeFormatter）の文字列に変換する記述
        String strNow = LocalDateTime.now().format(formatter);

        // クラス名・メソッド名取得
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        // ログ表示
        System.out.println( strNow + ":" + str + ":" + className + ":" + methodName + "()" );

      }

  }

// ジョインポイントの使い方（getターゲットも説明あり）
// https://www.r-jc.jp/news-blog/4751/spring-aop%E3%81%AE%E4%BD%BF%E3%81%84%E6%96%B9aspect%E3%81%AE%E3%82%B3%E3%83%BC%E3%83%89%E5%85%A8%E6%96%87%E3%81%A8%E6%8C%87%E7%A4%BA%E5%AD%90%E4%B8%80%E8%A6%A7/

