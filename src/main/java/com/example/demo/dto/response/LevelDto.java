package com.example.demo.dto.response;

/**
 * LevelDto
 * ----------
 * 「レベル(ゲームのステージ)」情報をクライアントに返すためのレスポンス用DTO。
 * MenuItemDto という関連クラスがあることから、恐らく「レベルごとに提供される
 * 注文メニューの構成が変わる」ような料理・注文系のゲーム(例: 忙しい厨房で
 * 注文をさばくタイプのゲーム)を想定していると推測される。
 *
 * ■ 典型的な実装イメージ
 *
 *   import java.util.List;
 *
 *   public class LevelDto {
 *
 *       private Long id;                 // レベルのID
 *       private String name;             // レベル名 (例: "ステージ1: 朝の忙しい時間帯")
 *       private int difficulty;          // 難易度
 *       private int timeLimitSeconds;    // 制限時間
 *       private List<MenuItemDto> menuItems; // このレベルで登場するメニュー一覧
 *
 *       // getter / setter
 *   }
 *
 * ■ ポイント
 *   - Entity(DBの中身)をそのまま返すのではなく、フロントが必要とする形に
 *     加工してから返すのがDTOの役割。ScoreRecordMapper のようなクラスで
 *     Entity → DTO の変換を行うのが一般的。
 *   - フロント側(React等)はこのJSON構造をそのままstateに保持して画面を作る想定。
 *
 * ■ 現状
 *   まだフィールドが定義されていない空クラス。
 */
public class LevelDto {

}
