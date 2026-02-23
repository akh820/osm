# OSM - 社内備品管理

## 技術スタック ( BackEnd )

| 技術 | バージョン | 選択理由 |
|------|------|----------|
| Java | 21 | LTS バージョン |
| Spring Boot | 3.5.11 | Java 21 公式支援, 最新 LTS |
| PostgreSQL | - | 安定的なオープンソース RDBMS,データの整合性考慮 |
| JPA / Hibernate | - | オブジェクト中心の DB 接近, 反復的なクエリー減少 |
| SpringDoc (Swagger) | - | API ドキュメント自動化 |

## 実行方法
1. PostgreSQL 実行
2. `./gradlew bootRun`
3. http://localhost:8080/swagger-ui.html

## API リスト
| Method | URL | 説明 |
|------|------|----------|
| POST | /api/auth/signup | 入会登録 |

## Settings
