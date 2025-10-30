package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.io.IOException;
import com.example.demo.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .authorizeRequests()
                .antMatchers("/api/auth/**").permitAll()
                .antMatchers("/api/auth/**").permitAll() // 这应该已经包含注册端点
                .antMatchers("/api/departments/**").permitAll()  // 新增：部门接口放行
                .antMatchers("/api/employees/**").permitAll()
//                .antMatchers(HttpMethod.GET, "/api/departments").permitAll() // 临时改为permitAll
//                .antMatchers(HttpMethod.GET, "/api/employees").permitAll()
                .anyRequest().authenticated()
                .and()
                // 完全禁用表单登录
                .formLogin().disable()
                // 禁用默认的HTTP Basic认证
                .httpBasic().disable()
                // 添加自定义JSON认证过滤器
                .addFilterAt(jsonAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
                // 登出配置
                .logout()
                .logoutUrl("/api/auth/logout")
                .logoutSuccessHandler((req, res, auth) -> {
                    res.setContentType("application/json");
                    res.getWriter().write("{\"code\":200,\"message\":\"登出成功\"}");
                })
                .permitAll();
    }

    private JsonAuthenticationFilter jsonAuthenticationFilter() throws Exception {
        JsonAuthenticationFilter filter = new JsonAuthenticationFilter();
        filter.setAuthenticationManager(authenticationManagerBean());
        filter.setFilterProcessesUrl("/api/auth/login");
        return filter;
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userService).passwordEncoder(passwordEncoder);
    }

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("http://localhost:5173");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }

    // 自定义认证过滤器
    public static class JsonAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

        public JsonAuthenticationFilter() {
            super(new AntPathRequestMatcher("/api/auth/login", "POST"));
        }

        @Override
        public Authentication attemptAuthentication(HttpServletRequest request,
                                                    HttpServletResponse response)
                throws AuthenticationException, IOException {

            // 只接受JSON请求
            if (!request.getContentType().contains("application/json")) {
                throw new AuthenticationServiceException("只支持Content-Type: application/json");
            }

            // 解析JSON
            Map<String, String> authData = new ObjectMapper()
                    .readValue(request.getInputStream(), Map.class);

            String username = authData.get("username");
            String password = authData.get("password");

            UsernamePasswordAuthenticationToken authRequest =
                    new UsernamePasswordAuthenticationToken(username, password);

            return this.getAuthenticationManager().authenticate(authRequest);
        }

        @Override
        protected void successfulAuthentication(HttpServletRequest request,
                                                HttpServletResponse response,
                                                FilterChain chain,
                                                Authentication authResult)
                throws IOException {

            // 生成token（示例，需替换为实际实现）
            String token = generateToken(authResult);

            // 构建响应
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(
                    "{\"code\":200," +
                            "\"message\":\"登录成功\"," +
                            "\"data\":{" +
                            "\"token\":\"" + token + "\"," +
                            "\"user\":{\"username\":\"" + authResult.getName() + "\"}" +
                            "}}"
            );
        }

        @Override
        protected void unsuccessfulAuthentication(HttpServletRequest request,
                                                  HttpServletResponse response,
                                                  AuthenticationException failed)
                throws IOException {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"code\":401," +
                            "\"message\":\"" + failed.getMessage() + "\"}"
            );
        }
    }

    // Token生成示例方法
    private static String generateToken(Authentication auth) {
        // 这里应该是你的JWT生成逻辑
        return "generated_jwt_token_" + System.currentTimeMillis();
    }
}