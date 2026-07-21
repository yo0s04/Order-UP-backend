package com.example.demo.mapper;

/**
 * ScoreRecordMapper
 * -------------------
 * Entity(ScoreRecord)とDTO(ScoreRecordDto等)の間の変換(マッピング)を
 * 担当するクラス。「Entity → DTO」「DTO → Entity」の変換ロジックを
 * 1箇所に集約することで、Service層やController層に変換コードが
 * 散らばるのを防ぐ。
 *
 * ■ なぜMapperを分けるのか
 *   - Service層は「ビジネスロジック」に集中したい。変換処理まで
 *     Service層に書くとクラスが肥大化し、可読性が落ちる。
 *   - Entity⇔DTOの対応関係を1箇所にまとめることで、
 *     フィールドが増減した際の修正箇所を最小限にできる。
 *
 * ■ 実装方法は主に2パターン
 *   1) 手動で書く(このプロジェクトの規模ならこちらでも十分)
 *   2) MapStruct のようなライブラリを使い、アノテーションから
 *      自動生成する(大規模プロジェクト向け)
 *
 * ■ 典型的な実装イメージ(手動パターン)
 *
 *   import com.example.demo.dto.response.ScoreRecordDto;
 *   import com.example.demo.entity.ScoreRecord;
 *   import org.springframework.stereotype.Component;
 *
 *   @Component   // Service層からDIできるようにBean登録する
 *   public class ScoreRecordMapper {
 *
 *       public ScoreRecordDto toDto(ScoreRecord entity) {
 *           ScoreRecordDto dto = new ScoreRecordDto();
 *           dto.setId(entity.getId());
 *           dto.setPlayerName(entity.getPlayerName());
 *           dto.setLevelId(entity.getLevelId());
 *           dto.setScore(entity.getScore());
 *           dto.setRecordedAt(entity.getRecordedAt());
 *           return dto;
 *       }
 *
 *       public ScoreRecord toEntity(ScoreSubmissionRequest request) {
 *           return new ScoreRecord(
 *                   request.getPlayerName(),
 *                   request.getLevelId(),
 *                   request.getScore());
 *       }
 *   }
 *
 * ■ ポイント
 *   - @Component を付けて、ScoreService に @Autowired (またはコンストラクタ注入)で
 *     取り込んで使う想定。
 *   - EntityとDTOのフィールド名が完全に一致していなくても、Mapperの中で
 *     名前や形式の違いを吸収できるのがメリット。
 *
 * ■ 現状
 *   まだ変換メソッドが1つも定義されていない空クラス。
 */
public class ScoreRecordMapper {

}
