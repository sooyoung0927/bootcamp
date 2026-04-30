package com.wanted.restapi.section02.responseentity;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.nio.charset.Charset;
import java.util.*;

@RestController
@RequestMapping("/entity")
public class ResponseEntityController {

    // DB 역할을 하는 필드
    private List<UserDTO> users;

    public ResponseEntityController(){
        this.users = new ArrayList<>();
        users.add(new UserDTO(1,"user01","pass01","raccoon",new Date()));
        users.add(new UserDTO(2,"user02","pass02","koala",new Date()));
        users.add(new UserDTO(3,"user03","pass03","tiger",new Date()));
        users.add(new UserDTO(4,"user04","pass04","monkey",new Date()));
    }

    /*comment
    *  ResponseEntity 란?
    *  Spring에서 HTTP 응답을 보다 정밀하게 제어하기 위해 사용되는 클래스이다
    *  응답 헤더, 상태 코드, 응답 바디 등의 HTTP 응답을 포함할 수 있다
    *  */
    /*RestContoller 는 그냥 데이터를 넘겨주기만 하는 건데
    * 그거의 타입은 뭐고 어떤 규칙을 가진거고와 같이
    * 프론트엔드 개발자들이 알아보기 쉽도록 제어할 수 있게 됨 */

    // 유저 전체 조회
    @GetMapping("/users")
    // 응답 시 여러 사람이 개발할 때
    // 공통 응답 템플릿을 만들어두는 것이 좋다
    public ResponseEntity<ResponseMessage> findAllUsers(){

        // 응답 헤더 직접 생성
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application","json", Charset.forName("UTF-8")));

        // 응답 바디 설정 (담을 값)
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("users", users);

        ResponseMessage responseMessage = new ResponseMessage(200,"조회 성공",responseMap);
        return  new ResponseEntity<>(responseMessage, headers, HttpStatus.OK);
    }


    // 유저 no로 유저 조회하기
    @GetMapping("/users/{userNo}")
    public ResponseEntity<ResponseMessage> findUsersByNo(@PathVariable int userNo){

        // 응답 헤더 직접 생성
        // 헤더를 직접 조정하는 경우는 별로 없다
        // 다만 JSON 타입이 아닌 데이터를 응답할 때는 직접 조정할 필요가 있기 때문에
        // 현재는 직접 명시적하고 있다 (예) 이미지 응답, JSON 외 다른 데이터 응답
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application","json", Charset.forName("UTF-8")));

        // 이게 나중에 서비스 로직으로 처리
        UserDTO foundUser = users.stream()
                                 .filter(user -> user.getNo() == userNo)
                                 .toList()
                                 .get(0);

        // 응답 바디 설정 (담을 값)
        // 이거 나중엔 안 써도 됨 - 인코딩 설정 및 JSON 방식임
        // 사진이나 동영상은 JSON을 쓰면 안 되기 떄문에 이런식으로 직접 헤더를 만들어줘야함
        // 그래서 해당 나중을 위해 미리 헤더를 만들고 다루는 법을 익힘
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("user", foundUser);

        // 메서드 체이닝 방식으로 응답 (가장 많이 쓰이는 방법)
        return ResponseEntity
                .ok()
                .headers(headers)
                .body(new ResponseMessage(200,"조회 성공",responseMap));
    }


//    ======================================================


    // 신규 유저 등록하기
    @PostMapping("/users")
    // @RequestBody 는 JSON 타입의 데이터를 받을 때 사용한다
    // 또한 Jackson 라이브러리가 기본적으로 동작하기 때문에
    // 넘어오는 데이터의 key 와 담을 DTO의 변수명을 맞춰주는 것이 중요하다
    public ResponseEntity<?> registUser(@RequestBody UserDTO newUser){
        // <?> = Body(= 실제로 전달할 데이터)에 어떤 타입이 올지 확정하지 않겠다

        // JSON 타입으로 요청을 받음
        System.out.println("newUser = " + newUser);

        // autoincrement 수동 구현
        // 현재 users 에서 마지막 4번 회원의 no 값 추출
        int lastUserNo = users.get(users.size()-1).getNo();
        int newUserNo = lastUserNo+1;

        newUser.setNo(newUserNo);
        newUser.setEnrollAt(new Date());

        users.add(newUser);

        /*comment
        *  POST, PUT, DELETE 의 경우는 응답 Body에 값을 넣을 수도, 안 넣을 수도 있다.
        *  이럴 때는 ResponseEntity<?> 와일드 카드를 정의해서 유연하게 대응하는 것이 좋다
        *  1. 리소스를 반환하는 경우
        *  2. 리소스를 반환하지 않는 경우
        *   */

        // 1번
        return ResponseEntity
                .created(URI.create("/entity/users/"+newUserNo))
                .body(newUser);

        // 2번
//        return ResponseEntity
//                .created(URI.create("/entity/users/" + newUserNo))
//                .build();
        // 상태는 반환하지만 데이터는 반환하지 않음
    }


    // 유저 정보 수정
    @PutMapping("/users/{userNo}")
    public ResponseEntity<?> modifyUser(@RequestBody UserDTO modifyData, @PathVariable int userNo){
        // @RequestBody 는 뷰가 보낸 값 = 요청에 담긴 값
        // @PathVariable 은 url에 있는 값

        // 수정할 1명의 데이터를 userNo로 찾아오기
        UserDTO foundUser = users.stream()
                .filter(user -> user.getNo() == userNo)
                .toList()
                .get(0);

        foundUser.setId(modifyData.getId());
        foundUser.setPwd(modifyData.getPwd());
        foundUser.setName(modifyData.getName());

        // 수정도 새로운 리소스(=서버가 관리하는 데이터)가 만들어지는 것이다
        return ResponseEntity
                .created(URI.create("/entity/users/"+userNo))
                .build();


    }


}
