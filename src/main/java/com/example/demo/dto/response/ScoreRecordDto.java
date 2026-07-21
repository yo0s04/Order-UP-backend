package com.example.demo.dto.response;

/**
 * ScoreRecordDto
 * ----------------
 * DBに保存された「スコア記録(ScoreRecordエンティティ)」を
 * クライアントに返すためのレスポンス用DTO。
 * ランキング表示(ScoreController の getRanking 的なエンドポイント)で
 * List<ScoreRecordDto> として使われる想定。
 *
 * ■ 典型的な実装イメージ
 *
 *   import java.time.LocalDateTime;
 *
 *   public class ScoreRecordDto {
 *
 *       private Long id;
 *       private String playerName;
 *       private Long levelId;
 *       private int score;
 *       private int rank;                 // ランキング内での順位(サーバー側で計算して付与)
 *       private LocalDateTime recordedAt;  // 記録日時
 *
 *       // getter / setter
 *   }
 *
 * ■ Entity(ScoreRecord)との違い
 *   - Entity はDBのカラム構造そのものに対応する(JPAの@Entity)。
 *   - DTOはAPIレスポンスとして「見せたい形」に整形したもの。
 *     例えば rank のようにDB上には存在しない、計算によって生成される値を
 *     追加で持たせることができる。
 *   - この変換は ScoreRecordMapper が担当する想定。
 *
 * ■ 現状
 *   まだフィールドが定義されていない空クラス。
 */
public class ScoreRecordDto {

}
