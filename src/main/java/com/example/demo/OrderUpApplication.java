package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * OrderUpApplication
 * --------------------
 * このSpring Bootアプリケーション全体の「起動クラス(エントリーポイント)」。
 * Javaの通常のプログラムと同じく main メソッドから実行が始まるが、
 * ここでは SpringApplication.run() によって Spring のアプリケーションコンテキストが
 * 立ち上がり、@Component, @Service, @Repository, @RestController などの
 * アノテーションが付いた全クラスがスキャンされ、Bean として登録される。
 */
@SpringBootApplication
// ↑ 3つのアノテーションをまとめたもの:
//   1. @SpringBootConfiguration … このクラス自体を設定クラスとして扱う(@Configurationの一種)
//   2. @EnableAutoConfiguration … クラスパス上の依存関係(spring-boot-starter-web等)を見て、
//                                  必要な設定(内蔵Tomcatの起動、Jackson設定など)を自動で行う
//   3. @ComponentScan          … このクラスが属するパッケージ(com.example.demo)以下を
//                                  再帰的にスキャンし、@Component系のアノテーションが付いた
//                                  クラス(Controller, Service, Repository, Configなど)を
//                                  自動的にBean登録する
//
//   → つまり CorsConfig, LevelController, ScoreService などのクラスは、
//     このアプリケーションクラスと同じ com.example.demo パッケージ以下に
//     置かれている限り、明示的な登録作業なしに自動で読み込まれる。
public class OrderUpApplication {

	public static void main(String[] args) {
		// SpringApplication.run() が実際にアプリケーションを起動するトリガー。
		// 第1引数(OrderUpApplication.class)は「どの設定クラスを起点にするか」を示し、
		// 第2引数(args)はコマンドライン引数(例: --server.port=8081 など)をそのまま渡している。
		// 実行後は内蔵Tomcatが起動し、application.properties(application.yml)で
		// 指定したポート(デフォルト8080)でHTTPリクエストを待ち受ける状態になる。
		SpringApplication.run(OrderUpApplication.class, args);
	}

}
