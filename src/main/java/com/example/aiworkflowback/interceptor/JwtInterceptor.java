package com.example.aiworkflowback.interceptor;

import com.example.aiworkflowback.utils.HttpPublicHeaderStringConstants;
import com.example.aiworkflowback.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {
  @Resource
  StringRedisTemplate stringRedisTemplate;

  @Override
  public boolean preHandle(@Nonnull HttpServletRequest request, @Nonnull HttpServletResponse response, @Nonnull Object handler) throws Exception {
    // 从请求头中获取token
    String token = request.getHeader(HttpPublicHeaderStringConstants.tokenHeaderName);
    if (token == null || token.isBlank()) {
      writeTokenNotPass(response, "token 不能为空");
      return false;
    }
    String userInfo = stringRedisTemplate.opsForValue().get(token);
    if (userInfo == null || userInfo.isBlank()) {
      writeTokenNotPass(response, "token已失效，请重新登录");
      return false;
    }
    return true;
  }
  private void writeTokenNotPass(HttpServletResponse response, String msg) throws Exception {
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    response.setContentType("application/json;charset=UTF-8");
    response.getWriter().write("{\"code\":401,\"msg\":\"" + msg + "\"}");
  }
}
