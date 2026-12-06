# Nyanpasu-next

Nyanpasu-next は、Android で [Nyaa.si](https://nyaa.si/) と [Sukebei Nyaa](https://sukebei.nyaa.si/) のリリースを検索・閲覧する非公式クライアントです。

本プロジェクトは [Lucchetto/Nyanpasu](https://github.com/Lucchetto/Nyanpasu) を元にした独立したフォークです。元の閲覧・検索・リリース追跡機能を引き継ぎ、テーマ、結果一覧、Android の権限処理などを更新しています。元プロジェクトの作者や Nyaa/Sukebei とは関係ありません。

[最新版をダウンロード](https://github.com/Kdroidwin/Nyanpasu-next/releases/latest)

## 概要

- Nyaa.si と Sukebei Nyaa のリリースをカテゴリ別に閲覧・検索
- リリースの詳細、シード数、リーチ数などを表示
- マグネットリンクや torrent ファイルを開く・保存・共有
- 気になるリリースの保存、最近見たリリースの確認
- ユーザー名や検索語を指定して新着リリースを追跡
- 追跡結果を Android の通知で受け取り

## 元の Nyanpasu との違い

以下は、このフォークで追加・変更した主な点です。元のアプリから引き継いだ検索、閲覧、保存、リリース追跡機能も引き続き利用できます。

| 項目 | 元の Nyanpasu | Nyanpasu-next |
| --- | --- | --- |
| アプリ名 | Nyanpasu | `Nyanpasu-next` に変更 |
| テーマ | システム設定・ライト・ダーク | AMOLED Black を追加 |
| アクセントカラー | 標準カラー | HEX カラーコードを設定可能 |
| カテゴリ表示 | カテゴリ名を表示 | Nyaa / Sukebei のカテゴリ別アイコンを追加。設定で ON/OFF 可能（初期値 ON） |
| 結果一覧 | シード数・リーチ数は詳細画面で確認 | 一覧にも表示。設定で ON/OFF 可能（初期値 ON） |
| ステータス表示 | 色分け設定なし | Trusted、Remake、Hidden、Deleted を色分け。設定で ON/OFF 可能（初期値 ON） |
| 通知 | WorkManager による新着リリースの定期確認 | 既存機能を維持し、Android 13 以降の通知権限要求を追加。FCM は不使用 |
| 保守・安定性 | 上流の元コード | Android の権限処理、依存関係、起動時の不具合を修正。既存データを保つ DB 移行を追加 |

## 通知とデータについて

新着リリース追跡は、ユーザーが設定したユーザー名や検索語を使って Nyaa / Sukebei を定期確認する機能です。これは第三者に利用状況を送るテレメトリ機能ではありません。通知の配信には Firebase Cloud Messaging（FCM）を使いません。Android 13 以降では、通知を許可する必要があります。

このリポジトリのアプリ依存関係に Firebase、FCM、Google Analytics、Crashlytics の SDK は含めていません。検索・閲覧・追跡のため、入力した検索語やユーザー名などは対象サイトへの通信に使われます。保存済みリリースや履歴、追跡設定はアプリ内のデータベースに保存されます。

## ダウンロードと署名

APK は [GitHub Releases](https://github.com/Kdroidwin/Nyanpasu-next/releases) から取得できます。このフォークの APK は Nyanpasu-next 用の署名鍵で署名されます。元の Nyanpasu と署名が異なる場合、元アプリへの上書きインストールはできません。アンインストールすると端末内のアプリデータが消えるため、必要なデータを確認してから操作してください。

## ビルド

JDK 17 と Android SDK が必要です。デバッグ APK は次のコマンドでビルドできます。

```bash
./gradlew assembleDebug
```

リリース APK の署名には、各自の署名鍵とローカルの署名設定が必要です。秘密鍵や署名情報はこのリポジトリに含めていません。

## ライセンスと謝辞

このフォークは GPL-3.0 で公開しています。ライセンス全文は [LICENSE](LICENSE) を確認してください。元となったプロジェクトとその作者に感謝します。
