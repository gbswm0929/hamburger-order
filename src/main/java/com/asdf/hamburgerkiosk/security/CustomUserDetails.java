package com.asdf.hamburgerkiosk.security;

import com.asdf.hamburgerkiosk.entity.Member;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {
    private final Member member;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(member.getRole().toString()));
    }

    @Override
    public String getUsername() {
        return member.getPhone();
    }

    @Override
    public @Nullable String getPassword() {
        return member.getPhone();
    }
}
