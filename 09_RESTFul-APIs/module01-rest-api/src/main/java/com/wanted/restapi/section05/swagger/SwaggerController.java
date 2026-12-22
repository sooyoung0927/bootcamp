package com.wanted.restapi.section05.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.nio.charset.Charset;
import java.util.*;

@Tag(name="Swagger 테스트 컨트롤러", description = "section05. User 관련 REST-API")
@RestController
@RequestMapping("/swagger")
public class SwaggerController {

    private List<UserDTO> users;

    public SwaggerController(){
        this.users = new ArrayList<>();
        users.add(new UserDTO(1,"user01","pass01","raccoon",new Date()));
        users.add(new UserDTO(2,"user02","pass02","koala",new Date()));
        users.add(new UserDTO(3,"user03","pass03","tiger",new Date()));
        users.add(new UserDTO(4,"user04","pass04","monkey",new Date()));
    }


    // 유저 전체 조회
    @Operation(summary = "전체 사용자 조회", description = "모른 사용자를 조회하는 메서드")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "서버 내부 오류", content = @Content(schema = @Schema(hidden = true))),
    })
    @GetMapping("/users")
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
    @Operation(summary = "특정 사용자 조회", description = "사용자 번호를 통해 특정 사용자를 조회하는 메서드")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "서버 내부 오류", content = @Content(schema = @Schema(hidden = true))),
    })
    @Parameter(name = "userNo", description = "조회할 사용자의 번호", required = true)
    @GetMapping("/users/{userNo}")
    public ResponseEntity<ResponseMessage> findUsersByNo(@PathVariable int userNo){

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application","json", Charset.forName("UTF-8")));

        UserDTO foundUser = users.stream()
                .filter(user -> user.getNo() == userNo)
                .toList()
                .get(0);

        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("user", foundUser);

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(new ResponseMessage(200,"조회 성공",responseMap));
    }


    // 신규 유저 등록하기
    @Operation(summary = "신규 사용자 등록", description = "신규 사용자를 등록하는 메서드")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "유효성 검사 실패 (필드 누락, 형식 오류)", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "서버 내부 오류", content = @Content(schema = @Schema(hidden = true))),
    })
    @PostMapping("/users")
    public ResponseEntity<?> registUser(@RequestBody UserDTO newUser){

        System.out.println("newUser = " + newUser);

        int lastUserNo = users.get(users.size()-1).getNo();
        int newUserNo = lastUserNo+1;

        newUser.setNo(newUserNo);
        newUser.setEnrollDate(new Date());

        users.add(newUser);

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
    @Operation(summary = "특정 사용자 정보 수정", description = "사용자 번호를 통해 특정 사용자의 정보를 수정하는 메서드")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "수정 성공", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "유효성 검사 실패 (필드 누락, 형식 오류)", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "서버 내부 오류", content = @Content(schema = @Schema(hidden = true))),
    })
    @PutMapping("/users/{userNo}")
    public ResponseEntity<?> modifyUser(@RequestBody UserDTO modifyData, @PathVariable int userNo){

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


    @Operation(summary = "특정 사용자 삭제", description = "사용자 번호를 통해 특정 사용자를 삭제하는 메서드")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "삭제 성공", content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "서버 내부 오류", content = @Content(schema = @Schema(hidden = true))),
    })
    @DeleteMapping("/users/{userNo}")
    public ResponseEntity<?> deleteUser(@PathVariable int userNo){
        UserDTO foundUser = users.stream()
                .filter(user -> user.getNo() == userNo)
                .toList()
                .get(0);

        // 사용자가 없는 경우 예외처리 포함 -> 서비스 로직
//        UserDTO foundUser = users.stream()
//                .filter(user -> user.getNo() == userNo)
//                .findFirst()
//                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        users.remove(foundUser);

        return ResponseEntity.noContent().build();
    }

}
