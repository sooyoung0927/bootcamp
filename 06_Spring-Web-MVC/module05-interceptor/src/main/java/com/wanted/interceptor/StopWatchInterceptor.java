package com.wanted.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/*comment
*  Interceptor를 구현하기 위해서는 HandlerInterceptor를 상속받아야 한다
*  해당 클래스는 Interceptor 로 등록이 되며 컨트롤러의 실행 전/후를 가로챌 수 있는 권한을 가지게 된다 */

@Component
public class StopWatchInterceptor implements HandlerInterceptor {

    /*comment
    *  preHandle 전처리
    *  컨트롤러의 핸들러메서드가 동작하기 전에 호출된다
    * */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("== preHandler 메서드 호출됨 ==");

        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime",startTime);

        return true;
        // 컨토롤러 앞에서 인터프리터가 동작하니까 true 값이면 Controller의 핸들러 메서드를 이어서 호출함
        // false 면 컨트롤러의 핸들러 메서드 호출하지 않음
    }

    /*comment
     *  postHandle 후처리
     *  컨트롤러의 핸들러메서드가 동작한 후에 호출된다
     * */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        System.out.println("== postHandler 메서드 호출됨 ==");

        long startTime = (long) request.getAttribute("startTime");
        request.removeAttribute("startTime");

        long endTime = System.currentTimeMillis();

        // interval = endTime - startTime
        modelAndView.addObject("interval",endTime-startTime);

    }
}
