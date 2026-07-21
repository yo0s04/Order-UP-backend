package com.example.demo.entity;

/**
 * GlobalExceptionHandler
 * -------------------------
 * ⚠️ 注意: パッケージが com.example.demo.entity になってるけど、
 *   このクラスの役割からすると本来は com.example.demo.exception や
 *   com.example.demo.config あたりに置くのが自然やで。
 *   entity パッケージはDBのテーブルに対応するクラス(ScoreRecordなど)を
 *   置く場所なので、ここに例外ハンドラを置くとパッケージ構成が分かりにくくなる。
 *   今のうちに正しいパッケージに移動しておくのがおすすめ。
 *
 * ■ 本来の役割
 *   アプリケーション全体(全コントローラー)で発生した例外を一箇所で
 *   キャッチして、統一されたエラーレスポンス(ErrorResponse)に変換して
 *   返すためのクラス。@ControllerAdvice を使うことで、各Controllerに
 *   try-catchを書かなくて済むようになる(コードの重複を防げる)。
 *
 * ■ 典型的な実装イメージ(本来あるべき場所: com.example.demo.exception)
 *
 *   package com.example.demo.exception;
 *
 *   import com.example.demo.dto.response.ErrorResponse;
 *   import jakarta.servlet.http.HttpServletRequest;
 *   import org.springframework.http.HttpStatus;
 *   import org.springframework.http.ResponseEntity;
 *   import org.springframework.web.bind.annotation.ExceptionHandler;
 *   import org.springframework.web.bind.annotation.RestControllerAdvice;
 *
 *   @RestControllerAdvice   // @ControllerAdvice + @ResponseBody
 *   public class GlobalExceptionHandler {
 *
 *       // ResourceNotFoundException が投げられたら404で返す
 *       @ExceptionHandler(ResourceNotFoundException.class)
 *       public ResponseEntity<ErrorResponse> handleNotFound(
 *               ResourceNotFoundException ex, HttpServletRequest request) {
 *           ErrorResponse body = new ErrorResponse(
 *                   404, "Not Found", ex.getMessage(), request.getRequestURI());
 *           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
 *       }
 *
 *       // バリデーションエラー(@Valid失敗時)を400で返す
 *       @ExceptionHandler(MethodArgumentNotValidException.class)
 *       public ResponseEntity<ErrorResponse> handleValidation(
 *               MethodArgumentNotValidException ex, HttpServletRequest request) {
 *           String message = ex.getBindingResult().getFieldErrors().stream()
 *                   .map(e -> e.getField() + ": " + e.getDefaultMessage())
 *                   .findFirst().orElse("Validation error");
 *           ErrorResponse body = new ErrorResponse(
 *                   400, "Bad Request", message, request.getRequestURI());
 *           return ResponseEntity.badRequest().body(body);
 *       }
 *
 *       // 想定外の例外は500で返す(最後の砦)
 *       @ExceptionHandler(Exception.class)
 *       public ResponseEntity<ErrorResponse> handleUnexpected(
 *               Exception ex, HttpServletRequest request) {
 *           ErrorResponse body = new ErrorResponse(
 *                   500, "Internal Server Error", ex.getMessage(), request.getRequestURI());
 *           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
 *       }
 *   }
 *
 * ■ ポイント
 *   - @ExceptionHandler は「型」で分岐する。より具体的な例外(ResourceNotFoundException)を
 *     先に、汎用的な Exception を最後に置くのが定石。
 *   - Controller層にtry-catchを書かなくても、投げっぱなしのthrowで
 *     ここに処理が集約される。
 *
 * ■ 現状
 *   まだ処理が実装されていない空クラス。かつパッケージ配置も見直しの余地あり。
 */
public class GlobalExceptionHandler {

}
