package com.wanted.fileupload;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class FileController {

    /*comment
    *  ResourceLoader는 classpath:static/.. 경로의 리소스(images, css, js 등) 를
    *  읽어오거나, 실제 파일 시스템 경로로 반환할 때 사용된다
    *  */
    @Autowired
    private ResourceLoader resourceLoader;

    /*comment
    *  1. 업로드 된 파일과 설명값 확인
    *  2. 저장 경로 확인 및 없으면 생성
    *  3. 원본 파일명을 UUID 기반의 새 이름으로 변경
    *  4. 서버 경로에 실제 파일 저장
    *  5. 결과 메세지와 이미지 경로를 Model 에 담아 result 페이지에서 응답
    * */

    // UUID : 식별자라고 생각하면 된다
    // 예 ) 평훈이 가진 점심메뉴.png , 효정이 가진 점심메뉴.pnh
    // 이 경우에는 이미지 파일 이름이 동일하기 때문에 평훈이 이미지 파일이름을 수정하면
    // 효청이 가진 이미지 파일 이름도 수정이 된다. 따라서 같은 이름의 파일이라도
    // 임의의 식별자를 만드는 것에 사욛되는 것이 UUID이다.

    @GetMapping(value={"/","main"})
    public String mainPage(){
        return "main";
    }

    @PostMapping("single-file")
    public String singleUpload(@RequestParam MultipartFile singleFile, @RequestParam String description, Model model) throws IOException {
        // 사용자가 업로드 한 사진, 설명 / 나중에 결과 페이지로 보낼 데이터를 저장하기 위한 객체 준비

        // 단순 확인용
        System.out.println("singleFile = " + singleFile);
        System.out.println("description = " + description);

        // 입력한 파일을 저장할 경로를 설정
        Resource resource = resourceLoader.getResource("classpath:static/img/single");
        String filePath = null; // 일단은 널로 설정

        if(!resource.exists()){
            // 위에 작성한 파일 저장 경로가 없으면 만들어주기
            String root = "src/main/resources/static/img/single";
            File file = new File(root); // 위 경로를 대상으로 파일 객체 생성
            file.mkdirs(); // make directory

            // 위에서 만든 경로를 filePath 변수에 담아주기
            filePath = file.getAbsolutePath();
        }else{
            // 이미 폴더가 있는 경우 그 폴더의절대경로를 가져옴
            filePath = resourceLoader.getResource("classpath:static/img/single")
                                     .getFile()
                                     .getAbsolutePath();
        }

        // 파일의 원본 이름 추춣하기
        String originFileName = singleFile.getOriginalFilename();

        // 파일의 확장자 추출 예) .png
        String ext = originFileName.substring(originFileName.lastIndexOf("."));

        // UUID를 활용해서 중복되지 않는 고유한 새 파일명 생성
        // - UUID 는 하이픈(-) 이 들어있다. 하이픈을 제거할 것
        // - UUID로 원본 파일 이름을 랜던하게 바꾼 후 위 쪽에서 추출한 확장자 붙이기
        // 예) 스크린샷.png -> 515451121.png
        String savedName = UUID
                            .randomUUID()
                            .toString()
                            .replace("-","")
                            + ext;

        // 업로드 한 파일을 filePath 디렉토리 하위에 savedName 이라는 이름으로 변환 (저장)
        try{
            // 실제로 저장
            // TransferTo : 파일 저장
            singleFile.transferTo(new File(filePath + "/" + savedName));
            // 예) C:/myproject/src/main/resources/static/img/single/a1b2c3d4...o5p6.png
            model.addAttribute("message","파일 업로드 성공");
            // 파일 저장 경로 view로 전달
            model.addAttribute("image","/static/img/single/"+savedName);
        }catch (Exception e){
            model.addAttribute("message",e.getMessage()+"의 이유로 업로드 실패");
        }

        return "result";
    }


    @PostMapping("multi-file")
    public String multiFileUpload(@RequestParam List<MultipartFile> multipartFile, String description, Model model) throws IOException {

        System.out.println("multipartFile = " + multipartFile);
        System.out.println("description = " + description);

        Resource resource = resourceLoader.getResource("classpath:static/img/multi");
        String filePath = null;

        if(!resource.exists()){
            String root = "src/main/resources/static/img/multi";
            File file = new File(root);
            file.mkdirs();

            filePath = file.getAbsolutePath();

        }else{
            filePath = resourceLoader.getResource("classpath:static/img/multi")
                    .getFile()
                    .getAbsolutePath();

        }

        // 여러 개의 파일을 처리하기 위한 DTO 객체 활용하기\
        List<FileDTO> files = new ArrayList<>();
        // UUID 변환한 문자열 저장용
        List<String> savedFiles = new ArrayList<>();

        try{
            // 전달 받은 여러 개의 파일을 반복
            for(MultipartFile file : multipartFile){
                String originName = file.getOriginalFilename();
                String ext = originName.substring(originName.lastIndexOf("."));
                String savedName = UUID.randomUUID().toString().replace("-","")+ext;

                files.add(new FileDTO(originName,savedName,filePath,description));

                file.transferTo(new File(filePath + "/" + savedName));
                savedFiles.add("static/img/multi/"+savedName);
            }

            model.addAttribute("message","멀티파일 업로드 성공");
            model.addAttribute("images", savedFiles);
            // savedFiles => 여러 개의 파일이 저장되어 있는 경로

        }catch(Exception e){
            // 예를 들어 5개의 파일을 넣었는데 4개는 정상적으로 저장되고 1개만 안 되면?
            // 트랜잭션의 롤백처럼 동작하게 만들 것이디
            // 실패 시에 이전에 저장된 파일을 삭제

            for(FileDTO file : files){
                // 경로에 위치한 파일을 찾아 delete()
                new File(filePath + "/"+file.getSavedName()).delete();
            }
            model.addAttribute("message","멀티파일 업로드 실패");
        }

        return "result";
    }
}
