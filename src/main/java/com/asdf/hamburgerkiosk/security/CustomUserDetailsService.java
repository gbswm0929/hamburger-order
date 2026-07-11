package com.asdf.hamburgerkiosk.security;

import com.asdf.hamburgerkiosk.entity.Member;
import com.asdf.hamburgerkiosk.repository.MemberRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String phone) throws UsernameNotFoundException {
        Member member = memberRepository.findByPhone(phone).orElseThrow(() -> new UsernameNotFoundException("회원이 아님"));
        return new CustomUserDetails(member);
    }
}
