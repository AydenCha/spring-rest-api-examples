package com.example.rest;

// Jackson 2의 YAML 모듈을 쓴다(com.fasterxml.jackson.dataformat:jackson-dataformat-yaml).
// rest-demo는 springdoc(Swagger)이 이 모듈을 함께 가져와서 따로 추가하지 않아도 컴파일된다.
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.IOException;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;

/**
 * 커스텀 메시지 컨버터: YAML 지원
 * - JSON 외에 application/x-yaml 형식을 지원해야 할 때 작성한다.
 * - 메시지 컨버터: 요청 본문을 자바 객체로, 자바 객체를 응답 본문으로 바꿔 주는 부품
 * - @Component를 붙이지 않는다. 붙이면 기본 컨버터보다 앞에 등록되어 모든 응답이 YAML이 된다(아래 WebConfig 참고).
 */
public class YamlMessageConverter extends AbstractHttpMessageConverter<Object> {

    // YAMLFactory를 넣은 ObjectMapper는 JSON 대신 YAML을 읽고 쓴다
    private final ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

    public YamlMessageConverter() {
        // 이 컨버터가 처리할 미디어 타입 설정
        super(new MediaType("application", "x-yaml"));
    }

    @Override
    protected boolean supports(Class<?> clazz) {
        // 어떤 자바 클래스를 지원할지 결정 (여기서는 모든 객체 허용)
        return true;
    }

    // 역직렬화: HTTP 요청 본문(YAML) -> 자바 객체
    @Override
    protected Object readInternal(Class<?> clazz, HttpInputMessage input) throws IOException {
        return mapper.readValue(input.getBody(), clazz);
    }

    // 직렬화: 자바 객체 -> HTTP 응답 본문(YAML)
    @Override
    protected void writeInternal(Object o, HttpOutputMessage output) throws IOException {
        mapper.writeValue(output.getBody(), o);
    }
}
