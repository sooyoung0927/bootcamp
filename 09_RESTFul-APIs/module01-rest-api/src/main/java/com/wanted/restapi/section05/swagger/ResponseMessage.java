package com.wanted.restapi.section05.swagger;

// 해당 클래스는 응답 템플릿이며 여러 명의 사람들이 각기 다른 형태의 응답을 하는 것이 아닌
// 공통 표준의 응답을 하기 위해 만들어두는 클래스이다
// 예) 이슈 템플릿 / pr 템플릿

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class ResponseMessage {

    @Schema(description = "응답 상태코드", example = "200")
    private int httpStatus;
    @Schema(description = "응답 메시지", example = "성공")
    private String Message;
    // 문자열을 표기하는 "" 내부에 ""를 사용하게 되면 컴파일 에러 발생
    // 이럴 땐 \ 역슬래쉬를 사용해서 단순 문자열값으로 판단하게 해야한다
    @Schema(description = "응답 데이터", example = "{ \"id\" : 1, \"name\" : \"홀길동\" }")
    private Map<String, Object> result;

}
