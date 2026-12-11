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

## エンドユーザー向け: APK の入手・インストール・更新

1. [GitHub Releases の最新版](https://github.com/Kdroidwin/Nyanpasu-next/releases/latest) を開き、`Nyanpasu-next-v...-release.apk` をダウンロードします。開発者が Actions から手動ビルドした場合は、[Actions](https://github.com/Kdroidwin/Nyanpasu-next/actions) で成功した実行を開き、ページ下部の Artifacts から APK を含む ZIP をダウンロードします。Actions の成果物は 30 日間保存され、ダウンロードには GitHub へのサインインとリポジトリの読み取り権限が必要です（[GitHub の案内](https://docs.github.com/en/actions/how-tos/manage-workflow-runs/download-workflow-artifacts)）。
2. ダウンロードした APK をタップしてインストールします。Android が確認を表示した場合は、APK を開いたアプリ（ブラウザーやファイルアプリなど）に「不明なアプリのインストール」を許可してから、APK をもう一度開きます。項目名や場所は Android のバージョンや端末によって異なります。
3. 新しい版も同じ配布元からダウンロードし、その APK を開いて更新します。Actions のビルドは既存の Nyanpasu-next と同じ署名鍵であることを検証します。通常はアンインストールせずに更新でき、アプリ内データも保持されます。署名不一致の警告が出た場合は、データを確認・バックアップする前にアプリをアンインストールしないでください。

## リポジトリ管理者向け: Actions の署名設定

タグ `v*` を push すると、GitHub Actions がリリース APK を作り、同じタグの GitHub Release に添付します。`workflow_dispatch` から手動実行した場合は APK を Artifact として 30 日間保存します。ビルド後、APK の署名証明書 SHA-256 がこのフォークの既存鍵と一致することを確認します。

最初に、リポジトリの **Settings → Secrets and variables → Actions → New repository secret** に次の repository secrets を登録します（[GitHub の案内](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/use-secrets)）。鍵ファイルや署名情報をソースコードに追加しないでください。

| Secret 名 | 値 |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | `nyanpasu-next-release.p12` の Base64 文字列 |
| `ANDROID_KEYSTORE_PASSWORD` | ローカルの `release-signing.properties` にある `storePassword` |
| `ANDROID_KEY_ALIAS` | `release-signing.properties` の `keyAlias` |
| `ANDROID_KEY_PASSWORD` | `release-signing.properties` の `keyPassword` |

`gh` CLI を使う場合は `gh auth login` で GitHub に認証した後、リポジトリの作業ディレクトリで実行します。最初のコマンドは鍵を画面に表示せず Base64 化して secret に送ります。残りのコマンドは入力を促すので、`release-signing.properties` の対応する値を入力してください。

```bash
base64 -w0 nyanpasu-next-release.p12 | gh secret set ANDROID_KEYSTORE_BASE64 --repo Kdroidwin/Nyanpasu-next
gh secret set ANDROID_KEYSTORE_PASSWORD --repo Kdroidwin/Nyanpasu-next
gh secret set ANDROID_KEY_ALIAS --repo Kdroidwin/Nyanpasu-next
gh secret set ANDROID_KEY_PASSWORD --repo Kdroidwin/Nyanpasu-next
```

登録後は **Actions → Build signed release APK → Run workflow** でブランチを選んで手動ビルドできます。一般公開する版は `app/build.gradle` の `versionName` と同じ `v<versionName>` タグを push してください。例えば `versionName "0.8.5"` を設定したら、次のようにします。

```bash
git tag v0.8.5
git push origin v0.8.5
```

タグ push で Actions がリリース APK をビルドして、その GitHub Release を作成または更新します。タグとアプリのバージョンが合わない場合、署名鍵が異なる場合、または secrets が未設定の場合は失敗します。

## ビルド

JDK 17 と Android SDK が必要です。デバッグ APK は次のコマンドでビルドできます。

```bash
./gradlew assembleDebug
```

リリース APK の署名には、各自の署名鍵とローカルの署名設定が必要です。秘密鍵や署名情報はこのリポジトリに含めていません。

## ライセンスと謝辞

このフォークは GPL-3.0 で公開しています。ライセンス全文は [LICENSE](LICENSE) を確認してください。元となったプロジェクトとその作者に感謝します。
