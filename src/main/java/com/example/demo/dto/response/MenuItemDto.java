package com.example.demo.dto.response;

/**
 * MenuItemDto
 * -------------
 * ゲーム内の「メニュー(注文アイテム)」を表すレスポンス用DTO。
 * LevelDto の中にリストとして含まれる想定(1レベル = 複数のメニュー)。
 *
 * ■ 典型的な実装イメージ
 *
 *   public class MenuItemDto {
 *
 *       private Long id;             // メニューのID
 *       private String name;         // メニュー名 (例: "醤油ラーメン")
 *       private String imageUrl;     // アイコン/画像のURL
 *       private int requiredSteps;   // 提供までに必要な調理工程数など、ゲーム性に関わる値
 *
 *       // getter / setter
 *   }
 *
 * ■ ポイント
 *   - フロント側の画面(注文カードやメニュー一覧UI)にそのままバインドできる形に
 *     整えるのがDTOの役目。
 *   - 画像URLなどUI表示に必要な情報も、Entity層ではなくDTO層に持たせることが多い。
 *
 * ■ 現状
 *   まだフィールドが定義されていない空クラス。
 */
public class MenuItemDto {

}
