package com.wanted.docker.menu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MenuController {

    private final MenuRepository menuRepository;

    /*comment
    *  생성자가 하나뿐일 땐 Autowired 생략 가능함 !!*/
    @Autowired
    public MenuController(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    // Docker Local 배포 시 Spring Container 와
    // MySQL Container 연동 확인을 위한 핸들러 메서드
    /*comment
    *  Docker Network 동작 확인용 */
    @GetMapping("/menus")
    public List<Menu> findAllMenus(){
        return menuRepository.findAll();
    }

}
