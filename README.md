# 영화관 좌석 예매 미니 시스템

Model2 아키텍처 기반 JSP + MySQL + JDBC 실습 프로젝트입니다.

## 기능

- 회원가입
- 로그인 / 로그아웃
- 영화 목록 조회
- 영화 포스터 표시
- 영화별 어린이 / 청소년 / 성인 인원 선택
- 선택 인원 수만큼 좌석 선택
- 마이페이지 예매 현황 조회
- 마이페이지에서 예매 취소
- Mock Object DAO 실행
- MySQL + JDBC 실제 DB 연결 실행

## 테스트 계정

```text
demo / demo1234
guest / guest1234
```

## 실행

```bash
docker compose up --build -d
```

스키마를 새로 초기화하려면:

```bash
docker compose down -v
docker compose up --build -d
```

브라우저:

```text
http://localhost:8082/login
```

## DB 조회

```bash
docker compose exec -T db mysql -ucinema_user -pcinema_password cinema -e 'SELECT * FROM movies; SELECT * FROM bookings; SELECT * FROM booking_seats;'
```

## Mock Object 실행

```bash
docker compose -f docker-compose.mock.yml up --build
```

## Model2 구조

```text
Browser
 -> LoginServlet / SignupServlet / SeatListServlet / ReserveServlet / CancelServlet
 -> MovieListServlet / TicketOptionServlet / SeatSelectServlet / BookingCreateServlet / MyPageServlet
 -> AuthService / MovieService / BookingService
 -> UserDao / MovieDao / SeatDao / BookingDao
 -> Mock DAO 또는 JDBC DAO
 -> JSP View
```
