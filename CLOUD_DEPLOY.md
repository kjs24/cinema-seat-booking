# Cloud Deploy: Render + TiDB Cloud

이 프로젝트는 로컬 Docker뿐 아니라 무료 클라우드 배포도 가능하게 구성되어 있다.

## 선택한 무료 조합

- Web: Render Free Web Service
- DB: TiDB Cloud Starter

Render 공식 문서 기준 Free Web Service를 제공한다. 다만 15분 동안 요청이 없으면 sleep 상태가 되고, 다음 접속 때 약 1분 정도 다시 켜지는 시간이 생길 수 있다.

TiDB Cloud Starter는 MySQL 호환 DB이고 무료 quota를 제공한다. 이 프로젝트는 MySQL JDBC 드라이버를 사용하므로 TiDB Cloud의 MySQL 호환 접속 정보를 그대로 사용할 수 있다.

## 1. TiDB Cloud DB 만들기

1. https://tidbcloud.com 접속
2. Start for Free
3. TiDB Cloud Starter 생성
4. Connect 메뉴에서 MySQL JDBC 접속 정보를 확인
5. DB 이름은 `cinema`로 생성하거나, JDBC URL 마지막 database 이름을 `cinema`로 지정

Render에 넣을 값:

```text
DB_URL=jdbc:mysql://<tidb-host>:4000/cinema?sslMode=VERIFY_IDENTITY&enabledTLSProtocols=TLSv1.2,TLSv1.3&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci&serverTimezone=Asia/Seoul
DB_USER=<TiDB username>
DB_PASSWORD=<TiDB password>
INIT_DB=true
DAO_MODE=db
```

TiDB Cloud가 제공하는 JDBC URL에 `user`, `password`가 포함되어 있으면 분리해서 Render 환경변수로 넣는 편이 깔끔하다.

## 2. Render에 배포

1. GitHub에 이 프로젝트 폴더를 올린다.
2. Render Dashboard 접속: https://dashboard.render.com
3. New -> Web Service
4. GitHub repo 선택
5. Runtime은 Docker
6. Root Directory가 필요하면 `cinema-seat-booking` 지정
7. Instance Type은 Free
8. Environment Variables에 아래 입력

```text
DAO_MODE=db
INIT_DB=true
DB_URL=<TiDB JDBC URL>
DB_USER=<TiDB user>
DB_PASSWORD=<TiDB password>
```

9. Deploy 클릭

## 3. 접속

배포가 끝나면 Render가 아래 같은 URL을 준다.

```text
https://cinema-seat-booking.onrender.com/login
```

테스트 계정:

```text
demo / demo1234
guest / guest1234
```

## 4. 주의

- Render Free Web Service는 idle 상태가 되면 sleep한다.
- 첫 접속은 느릴 수 있다.
- `INIT_DB=true`가 켜져 있으면 앱 시작 시 테이블과 기본 데이터를 자동 생성한다.
- 제출 전에는 Render URL에 접속해 로그인, 영화 목록, 좌석 예매, 마이페이지를 직접 확인한다.
