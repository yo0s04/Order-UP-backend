package com.example.demo.dto.request;

/**
 * ScoreSubmissionRequest
 * ------------------------
 * クライアント(フロントエンド)からスコアを送信する際の
 * リクエストボディを表すDTO(Data Transfer Object = 層をまたいでデータを運ぶための入れ物)。
 *
 * ■ なぜEntityをそのまま使わずDTOを用意するのか
 *   - Entity(ScoreRecord など)はDBのテーブル構造に密結合しているため、
 *     そのままリクエスト/レスポンスに使うと「DBの内部構造が外部に漏れる」問題が起きる。
 *   - リクエスト用DTOにすることで、「クライアントから受け取って良い項目だけ」を
 *     明確に制限できる(例:IDやcreatedAtはクライアントに入力させない、など)。
 *   - バリデーションルールをDTO側に集約できる。
 *
 * ■ 典型的な実装イメージ(推測されるフィールド)
 *
 *   import jakarta.validation.constraints.Min;
 *   import jakarta.validation.constraints.NotBlank;
 *   import jakarta.validation.constraints.NotNull;
 *
 *   public class ScoreSubmissionRequest {
 *
 *       @NotNull
 *       private Long levelId;        // どのレベルでの記録か
 *
 *       @NotBlank
 *       private String playerName;   // プレイヤー名(ニックネーム等)
 *
 *       @NotNull
 *       @Min(0)
 *       private Integer score;       // 獲得点数
 *
 *       @Min(0)
 *       private Long clearTimeMillis; // クリアタイム(ミリ秒)などがあれば
 *
 *       // getter / setter (またはLombokの @Getter @Setter で自動生成)
 *   }
 *
 * ■ ポイント
 *   - @NotNull, @NotBlank, @Min などはBean Validationのアノテーション。
 *     ScoreController 側で @Valid を付けて使うと自動的にチェックされる。
 *   - Lombokを使っている場合は @Getter @Setter @NoArgsConstructor 等を
 *     クラスに付けることで、定型的なコードを省略できる。
 *
 * ■ 現状
 *   まだフィールドが1つも定義されていない空クラス。
 *   このままだとリクエストボディが常に空オブジェクトとして扱われてしまう。
 */
public class ScoreSubmissionRequest {

}
