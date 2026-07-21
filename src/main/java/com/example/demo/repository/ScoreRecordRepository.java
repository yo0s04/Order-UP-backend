package com.example.demo.repository;

/**
 * ScoreRecordRepository
 * ------------------------
 * ScoreRecord エンティティに対するDBアクセス(CRUD操作)を担当する
 * Spring Data JPA のリポジトリインターフェース。
 *
 * ■ リポジトリ層の役割(レイヤードアーキテクチャの一番下)
 *   [Controller] → [Service] → [Repository] → [DB]
 *   Repositoryは「DBとのやり取り」だけに専念する層。
 *   SQLを自分で書かなくても、メソッド名の命名規則から
 *   Spring Data JPAが自動でクエリを生成してくれるのが最大の特徴。
 *
 * ■ 典型的な実装イメージ
 *
 *   import com.example.demo.entity.ScoreRecord;
 *   import org.springframework.data.jpa.repository.JpaRepository;
 *   import java.util.List;
 *
 *   public interface ScoreRecordRepository extends JpaRepository<ScoreRecord, Long> {
 *
 *       // メソッド名から「levelIdで絞り込み、scoreの降順で並べる」クエリを自動生成
 *       List<ScoreRecord> findByLevelIdOrderByScoreDesc(Long levelId);
 *
 *       // 上位N件だけ取得したい場合は Pageable と組み合わせることも多い
 *       // List<ScoreRecord> findTop10ByLevelIdOrderByScoreDesc(Long levelId);
 *   }
 *
 * ■ ポイント
 *   - JpaRepository<ScoreRecord, Long> を継承するだけで、
 *     save(), findById(), findAll(), deleteById() などの基本的な
 *     CRUDメソッドが自動的に使えるようになる。
 *   - interfaceであり、実装クラスを自分で書く必要はない
 *     (Spring が実行時に自動でプロキシ実装を生成してくれる)。
 *   - 命名規則(findBy〜、〜OrderBy〜、〜Desc など)に沿ってメソッド名を
 *     付けるだけでクエリが自動生成されるのが Spring Data JPA の強み。
 *
 * ■ 現状
 *   まだ interface として定義されておらず(通常のクラスのまま)、
 *   JpaRepository も継承していない空クラス。
 *   このままだとDBアクセスの機能は一切持っていない。
 */
public class ScoreRecordRepository {

}
