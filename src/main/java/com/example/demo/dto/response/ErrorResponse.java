package com.example.demo.dto.response;

/**
 * ErrorResponse
 * ---------------
 * APIでエラーが発生した際に、クライアントへ返す統一フォーマットのDTO。
 * GlobalExceptionHandler(@ControllerAdvice)がこのクラスを組み立てて返す想定。
 *
 * ■ なぜ「統一フォーマット」が大事か
 *   - エラーごとにレスポンスの形がバラバラだと、フロント側でエラーハンドリングが
 *     しづらくなる。
 *   - 「ステータスコード / エラーメッセージ / 発生時刻 / どのパスで起きたか」等を
 *     常に同じ形で返すことで、フロント側は共通ロジックでエラー表示できる。
 *
 * ■ 典型的な実装イメージ
 *
 *   import java.time.LocalDateTime;
 *
 *   public class ErrorResponse {
 *
 *       private int status;           // HTTPステータスコード (例: 404, 400, 500)
 *       private String error;         // ステータスの文言 (例: "Not Found")
 *       private String message;       // 具体的なエラーメッセージ
 *       private String path;          // リクエストされたURLパス
 *       private LocalDateTime timestamp; // エラー発生日時
 *
 *       public ErrorResponse(int status, String error, String message, String path) {
 *           this.status = status;
 *           this.error = error;
 *           this.message = message;
 *           this.path = path;
 *           this.timestamp = LocalDateTime.now();
 *       }
 *
 *       // getter (フロントへJSONで返すために必要)
 *   }
 *
 * ■ 使われ方のイメージ(GlobalExceptionHandler側)
 *
 *   @ExceptionHandler(ResourceNotFoundException.class)
 *   public ResponseEntity<ErrorResponse> handleNotFound(
 *           ResourceNotFoundException ex, HttpServletRequest request) {
 *       ErrorResponse body = new ErrorResponse(
 *               404, "Not Found", ex.getMessage(), request.getRequestURI());
 *       return ResponseEntity.status(404).body(body);
 *   }
 *
 * ■ 現状
 *   まだフィールドが定義されていない空クラス。
 */
public class ErrorResponse {

}
