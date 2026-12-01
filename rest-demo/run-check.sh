#!/usr/bin/env bash
# 교안에 적힌 HTTP 동작을 실제 요청으로 확인합니다.
# 사용법: ./gradlew bootRun 으로 서버를 실행한 뒤 다른 터미널에서 bash run-check.sh
set -u
PORT=${PORT:-8080}
BASE="http://localhost:$PORT"
PASS=0; FAIL=0

for i in $(seq 1 30); do
  curl -s -o /dev/null "$BASE/api/v1/articles" && break
  sleep 0.3
done

check() {  # check <이름> <기대값> <실제값>
  if [ "$2" = "$3" ]; then PASS=$((PASS+1)); echo "PASS $1"
  else FAIL=$((FAIL+1)); echo "FAIL $1 | 기대=$2 실제=$3"; fi
}
contains() {  # contains <이름> <찾는 문자열> <본문>
  case "$3" in *"$2"*) PASS=$((PASS+1)); echo "PASS $1";;
  *) FAIL=$((FAIL+1)); echo "FAIL $1 | '$2' 없음 | $3";; esac
}
status() { curl -s -o /dev/null -w '%{http_code}' "$@"; }

echo "===== 1. 목록과 페이지 (GET /articles)"
BODY=$(curl -s "$BASE/api/v1/articles?page=0&size=2")
echo "$BODY"
check "목록 200" 200 "$(status "$BASE/api/v1/articles")"
contains "페이지 정보 포함" '"totalElements":3' "$BODY"
contains "목록은 요약만(본문 없음)" '"title":"REST가 무엇인가","author"' "$BODY"
BODY=$(curl -s "$BASE/api/v1/articles?author=minji")
contains "쿼리 파라미터 필터" '"totalElements":1' "$BODY"

echo
echo "===== 2. 단건 조회와 조건부 요청 (ETag / If-None-Match)"
HEAD=$(curl -s -D - -o /dev/null "$BASE/api/v1/articles/1")
echo "$HEAD" | tr -d '\r' | head -4
# HTTP 헤더 이름은 대소문자를 구분하지 않습니다. 서버마다 표기가 다르므로 -i 로 찾습니다.
ETAG=$(echo "$HEAD" | tr -d '\r' | grep -i '^etag:' | sed 's/^[^:]*: *//')
check "단건 200" 200 "$(status "$BASE/api/v1/articles/1")"
contains "ETag 헤더" 'article-1-v1' "$ETAG"
check "같은 ETag면 304" 304 "$(status -H "If-None-Match: $ETAG" "$BASE/api/v1/articles/1")"

echo
echo "===== 3. 생성 (201 + Location)"
RESP=$(curl -s -D - -X POST "$BASE/api/v1/articles" -H 'Content-Type: application/json' \
  -d '{"title":"새 글","content":"본문","author":"ayden"}')
echo "$RESP" | tr -d '\r' | sed -n '1,4p;$p'
check "생성 201" 201 "$(status -X POST "$BASE/api/v1/articles" -H 'Content-Type: application/json' -d '{"title":"또 다른 글","content":"본문","author":"ayden"}')"
contains "Location 헤더" "Location: $BASE/api/v1/articles/" "$(echo "$RESP" | tr -d '\r')"

echo
echo "===== 4. 검증 실패 (400 + 필드별 메시지)"
BODY=$(curl -s -X POST "$BASE/api/v1/articles" -H 'Content-Type: application/json' -d '{"title":"","content":"본문","author":"ayden"}')
echo "$BODY"
check "검증 실패 400" 400 "$(status -X POST "$BASE/api/v1/articles" -H 'Content-Type: application/json' -d '{"title":"","content":"본문","author":"ayden"}')"
contains "에러 코드" '"code":"VALIDATION_FAILED"' "$BODY"
contains "어떤 필드가 틀렸는지" '"field":"title"' "$BODY"

echo
echo "===== 5. PUT과 PATCH의 차이"
PUT=$(curl -s -X PUT "$BASE/api/v1/articles/1" -H 'Content-Type: application/json' -d '{"title":"전체 교체","content":"본문도 교체"}')
echo "PUT  -> $PUT"
contains "PUT은 통째로 바꾼다" '"content":"본문도 교체"' "$PUT"
check "PUT에 필드 빠지면 400" 400 "$(status -X PUT "$BASE/api/v1/articles/1" -H 'Content-Type: application/json' -d '{"title":"제목만"}')"
PATCH=$(curl -s -X PATCH "$BASE/api/v1/articles/1" -H 'Content-Type: application/json' -d '{"title":"제목만 수정"}')
echo "PATCH-> $PATCH"
contains "PATCH는 보낸 필드만" '"title":"제목만 수정","content":"본문도 교체"' "$PATCH"

echo
echo "===== 6. 삭제와 없는 리소스"
check "삭제 204" 204 "$(status -X DELETE "$BASE/api/v1/articles/3")"
check "지운 뒤 조회 404" 404 "$(status "$BASE/api/v1/articles/3")"
BODY=$(curl -s "$BASE/api/v1/articles/9999")
echo "$BODY"
contains "404 본문도 같은 모양" '"code":"RESOURCE_NOT_FOUND"' "$BODY"
check "잘못된 타입 400" 400 "$(status "$BASE/api/v1/articles/abc")"

echo
echo "===== 7. 메서드와 협상"
HEAD=$(curl -s -D - -o /dev/null -X PUT "$BASE/api/v1/articles" -H 'Content-Type: application/json' -d '{}')
echo "$HEAD" | tr -d '\r' | sed -n '1,4p'
check "컬렉션에 PUT은 405" 405 "$(status -X PUT "$BASE/api/v1/articles" -H 'Content-Type: application/json' -d '{}')"
contains "Allow 헤더로 가능한 메서드 안내" 'Allow: ' "$(echo "$HEAD" | tr -d '\r')"
check "XML을 요구하면 406" 406 "$(status -H 'Accept: application/xml' "$BASE/api/v1/articles/1")"

echo
echo "===== 8. 중첩 리소스와 독립 리소스"
BODY=$(curl -s "$BASE/api/v1/articles/1/comments")
echo "$BODY"
check "댓글 목록 200" 200 "$(status "$BASE/api/v1/articles/1/comments")"
RESP=$(curl -s -D - -X POST "$BASE/api/v1/articles/1/comments" -H 'Content-Type: application/json' -d '{"writer":"minji","body":"좋은 글이네요"}')
contains "댓글 생성 Location은 독립 URI" "Location: $BASE/api/v1/comments/" "$(echo "$RESP" | tr -d '\r')"
check "없는 게시글의 댓글은 404" 404 "$(status "$BASE/api/v1/articles/9999/comments")"
check "독립 URI 단건 조회 200" 200 "$(status "$BASE/api/v1/comments/1")"

echo
echo "===== 9. HATEOAS와 버전 관리"
BODY=$(curl -s "$BASE/api/v2/articles/1")
echo "$BODY"
contains "v2 응답에 _links" '"_links"' "$BODY"
contains "댓글 링크" '"comments"' "$BODY"
V1=$(curl -s "$BASE/api/articles/1")
V2=$(curl -s -H 'X-API-VERSION: 2' "$BASE/api/articles/1")
contains "헤더 없으면 v1(링크 없음)" '"updatedAt"' "$V1"
contains "헤더 있으면 v2(링크 있음)" '"_links"' "$V2"
if echo "$V1" | grep -q '_links'; then FAIL=$((FAIL+1)); echo "FAIL v1에는 링크가 없어야 한다"; else PASS=$((PASS+1)); echo "PASS v1에는 링크가 없다"; fi

echo
echo "===== 결과: $PASS passed, $FAIL failed"
[ "$FAIL" -eq 0 ] || exit 1
