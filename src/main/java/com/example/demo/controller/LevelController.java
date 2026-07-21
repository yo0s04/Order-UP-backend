package com.example.demo.controller;

/**
 * LevelController
 * ----------------
 * 「レベル(ゲームのステージ・難易度)」に関するHTTPリクエストを受け付ける
 * REST APIのコントローラー(プレゼンテーション層)。
 *
 * ■ コントローラーの役割(レイヤードアーキテクチャの中での位置づけ)
 *   [Controller] → [Service] → [Repository] → [Entity / DB]
 *   Controllerは「窓口」であり、以下のことだけをやる:
 *     1. HTTPリクエストを受け取る(URL, パラメータ, リクエストボディ)
 *     2. Service層を呼び出してビジネスロジックを実行してもらう
 *     3. 結果をHTTPレスポンス(DTO + ステータスコード)として返す
 *   ビジネスロジックそのものはここに書かず、LevelService に任せるのが定石。
 *
 * ■ 典型的な実装イメージ
 *
 *   import com.example.demo.dto.response.LevelDto;
 *   import com.example.demo.service.LevelService;
 *   import lombok.RequiredArgsConstructor;
 *   import org.springframework.web.bind.annotation.*;
 *   import java.util.List;
 *
 *   @RestController                  // @Controller + @ResponseBody
 *   @RequestMapping("/api/levels")    // このコントローラー全体のベースパス
 *   @RequiredArgsConstructor          // final フィールドのコンストラクタをLombokが自動生成
 *   public class LevelController {
 *
 *       private final LevelService levelService;
 *
 *       // GET /api/levels : 全レベル一覧を取得
 *       @GetMapping
 *       public List<LevelDto> getAllLevels() {
 *           return levelService.getAllLevels();
 *       }
 *
 *       // GET /api/levels/{id} : 特定のレベル詳細を取得(例:そのレベルのメニュー構成など)
 *       @GetMapping("/{id}")
 *       public LevelDto getLevelById(@PathVariable Long id) {
 *           return levelService.getLevelById(id);
 *       }
 *   }
 *
 * ■ 用語メモ
 *   - @RestController: レスポンスを自動的にJSONにシリアライズしてくれる。
 *   - @PathVariable: URLの一部(/{id})を変数として受け取る。
 *   - @RequestParam: クエリパラメータ(?key=value)を受け取る。
 *
 * ■ 現状
 *   まだエンドポイントが1つも定義されていない空クラス。
 *   このままだと /api/levels 系のURLにアクセスしても 404 が返る。
 */
public class LevelController {

}
