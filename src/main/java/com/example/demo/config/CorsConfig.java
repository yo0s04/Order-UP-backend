package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CorsConfig
 * ----------
 * CORS(Cross-Origin Resource Sharing / オリジン間リソース共有)の設定を行うクラス。
 *
 * ■ なぜ必要か
 *   フロントエンド(例: React が http://localhost:3000 で動く)と
 *   バックエンド(この Spring Boot アプリが http://localhost:8080 で動く)は
 *   「オリジン(スキーム+ホスト+ポート)」が異なるため、ブラウザはデフォルトで
 *   fetch/axios によるアクセスをブロックする(Same-Origin Policy)。
 *   これを許可するための設定がCORS設定。
 *
 * ■ 典型的な実装イメージ(まだ中身は空なので、今後こんな感じになるはず)
 *
 *   import org.springframework.context.annotation.Bean;
 *   import org.springframework.context.annotation.Configuration;
 *   import org.springframework.web.servlet.config.annotation.CorsRegistry;
 *   import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
 *
 *   @Configuration
 *   public class CorsConfig implements WebMvcConfigurer {
 *
 *       @Override
 *       public void addCorsMappings(CorsRegistry registry) {
 *           registry.addMapping("/api/**")              // どのパスに適用するか
 *                   .allowedOrigins("http://localhost:3000") // 許可するフロントのオリジン
 *                   .allowedMethods("GET", "POST", "PUT", "DELETE")
 *                   .allowedHeaders("*")
 *                   .allowCredentials(true);
 *       }
 *   }
 *
 * ■ ポイント
 *   - @Configuration アノテーションが必須(Spring に「設定クラスだよ」と教える)。
 *   - allowedOrigins は本番環境では "*"(全許可)にせず、実際のフロントのドメインを
 *     明示的に指定するのがセキュリティ上望ましい。
 *   - allowCredentials(true) を使う場合、allowedOrigins に "*" は使えない(仕様上の制約)。
 *
 * ■ 現状
 *   まだ中身が実装されていない空クラス。このままだとCORS設定が一切効いておらず、
 *   フロントから直接APIを叩くとブラウザ側でブロックされる可能性が高い。
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer{
	@Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173") // Viteのデフォルトポート
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
	
	

}
