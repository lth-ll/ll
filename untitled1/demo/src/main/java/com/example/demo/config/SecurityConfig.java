package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .authorizeRequests(authorize -> authorize
                        .antMatchers("/login").permitAll() // 允许所有人访问登录页面
                        .anyRequest().authenticated() // 所有其他请求（包括/api/hello）都需要认证
                )
                .formLogin(formLogin -> formLogin
                        .defaultSuccessUrl("/api/hello", true) // 登录成功后默认跳转到/api/hello
                        .permitAll()
                )
                .logout(logout -> logout
                        .permitAll()
                );
    }

    @Bean
    @Override
    public UserDetailsService userDetailsService() {
        // 创建用户详情，用户名为root，密码为12345（加密后），并分配一个角色（例如USER）
        UserDetails user = User.builder()
                .username("root")
                .password(passwordEncoder().encode("12345")) // 对密码进行加密
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // 使用 BCrypt 强哈希函数进行密码加密
        return new BCryptPasswordEncoder();
    }
}
