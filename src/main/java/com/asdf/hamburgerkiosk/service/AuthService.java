package com.asdf.hamburgerkiosk.service;

import com.asdf.hamburgerkiosk.dto.request.AuthenticationRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MemberCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.AuthenticationResponseDto;
import com.asdf.hamburgerkiosk.dto.response.MemberResponseDto;
import com.asdf.hamburgerkiosk.entity.Member;
import com.asdf.hamburgerkiosk.exception.BusinessLogicException;
import com.asdf.hamburgerkiosk.exception.ErrorCode;
import com.asdf.hamburgerkiosk.repository.MemberRepository;
import com.asdf.hamburgerkiosk.security.JwtTokenProvider;
import com.asdf.hamburgerkiosk.util.DtoEntityMapper;
import com.asdf.hamburgerkiosk.util.EntityDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final MemberRepository memberRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public MemberResponseDto signup(MemberCreateRequestDto dto) {
        if (memberRepository.existsByPhone(dto.getPhone())) {
            throw new BusinessLogicException(ErrorCode.DUPLICATE_PHONE_NUMBER);
        }
        Member member = memberRepository.save(DtoEntityMapper.toEntity(dto));
        log.info("회원가입 완료: {}", member.getPhone());
        return EntityDtoMapper.toDto(member);
    }

    @Transactional(readOnly = true)
    public AuthenticationResponseDto singin(AuthenticationRequestDto dto) {
        Member member = memberRepository.findByPhone(dto.getPhone()).orElseThrow(() -> new BusinessLogicException(ErrorCode.MEMBER_NOT_FOUND));
        String role = member.getRole().toString();
        String accessToken = jwtTokenProvider.createAccessToken(member.getPhone(), role);
        String refreshToken = jwtTokenProvider.createRefreshToken(member.getPhone(), role);

        return EntityDtoMapper.toDto(accessToken, refreshToken, jwtTokenProvider.getAccessTokenExpiration(), member.getPhone(), role);
    }
}
