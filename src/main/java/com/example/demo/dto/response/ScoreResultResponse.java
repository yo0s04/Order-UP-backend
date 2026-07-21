package com.example.demo.dto.response;

/**
 * ScoreResultResponse
 * ---------------------
 * スコア送信(POST /api/scores 的なエンドポイント)の直後に、
 * 「送信結果」としてクライアントへ返すレスポンス用DTO。
 * 単なる登録済みScoreRecordの情報だけでなく、「今回のプレイが
 * ランキング何位だったか」「ハイスコア更新か」等、送信直後ならではの
 * 付加情報を持たせることが多い。
 *
 * ■ 典型的な実装イメージ
 *
 *   public class ScoreResultResponse {
 *
 *       private Long scoreRecordId;   // 登録されたスコア記録のID
 *       private int score;            // 登録されたスコア
 *       private int rank;             // このスコアの現在の順位
 *       private boolean isNewHighScore; // 自己ベスト/全体ハイスコアを更新したか
 *
 *       // getter / setter
 *   }
 *
 * ■ ScoreRecordDto との違い(似た名前で紛らわしいので整理)
 *   - ScoreRecordDto: 「1件のスコア記録」を汎用的に表す(一覧表示等でも使う)。
 *   - ScoreResultResponse: 「スコア送信という操作1回に対するレスポンス」に
 *     特化した情報(順位・ハイスコア更新フラグなど)を含む。
 *   用途によってDTOを分けることで、それぞれのAPIが返すべき情報を
 *   過不足なく設計しやすくなる。
 *
 * ■ 現状
 *   まだフィールドが定義されていない空クラス。
 */
public class ScoreResultResponse {

}
