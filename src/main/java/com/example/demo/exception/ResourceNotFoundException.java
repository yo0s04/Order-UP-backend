package com.example.demo.exception;

/**
 * ResourceNotFoundException
 * ---------------------------
 * 「指定されたリソース(例: レベルIDやスコア記録)がDBに存在しない」場合に
 * Service層などから投げるカスタム例外(Custom Exception)。
 * GlobalExceptionHandler がこれをキャッチして、404 Not Found の
 * ErrorResponse に変換して返す想定。
 *
 * ■ なぜ独自の例外クラスを作るのか
 *   - Javaの標準例外(RuntimeExceptionなど)をそのまま使うと、
 *     「何が原因で例外が起きたか」をコード上で判別しづらい。
 *   - 独自例外を定義しておくと、@ExceptionHandler で型ごとに
 *     処理を分岐できる(例: このクラスなら404、他のクラスなら400、など)。
 *   - チェック例外(Exception継承)ではなく、非チェック例外
 *     (RuntimeException継承)にするのが一般的。理由は、Service層で
 *     try-catchを強制されず、呼び出し側のコードがすっきりするため。
 *
 * ■ 典型的な実装イメージ
 *
 *   public class ResourceNotFoundException extends RuntimeException {
 *
 *       public ResourceNotFoundException(String message) {
 *           super(message);
 *       }
 *   }
 *
 * ■ 使われ方のイメージ(Service層側)
 *
 *   public LevelDto getLevelById(Long id) {
 *       Level level = levelRepository.findById(id)
 *               .orElseThrow(() -> new ResourceNotFoundException(
 *                       "Level not found with id: " + id));
 *       return levelMapper.toDto(level);
 *   }
 *
 * ■ 現状
 *   まだ RuntimeException を継承しておらず、コンストラクタも
 *   定義されていない空クラス。このままだと throw できず、
 *   例外メッセージも保持できない。
 */
public class ResourceNotFoundException {

}
