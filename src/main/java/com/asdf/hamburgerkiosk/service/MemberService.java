package com.asdf.hamburgerkiosk.service;

import com.asdf.hamburgerkiosk.dto.response.MemberResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.entity.Member;
import com.asdf.hamburgerkiosk.exception.BusinessLogicException;
import com.asdf.hamburgerkiosk.exception.ErrorCode;
import com.asdf.hamburgerkiosk.repository.MemberRepository;
import com.asdf.hamburgerkiosk.util.EntityDtoMapper;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class MemberService {
    private final MemberRepository memberRepository;

    protected Member find(String phone) {
        return memberRepository.findByPhone(phone).orElseThrow(() -> new BusinessLogicException(ErrorCode.MEMBER_NOT_FOUND));
    }

    @Transactional(readOnly = true)
    public List<MemberResponseDto> r() {
        return memberRepository.findAll().stream()
                .map(EntityDtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MemberResponseDto r2(String phone) {
        return EntityDtoMapper.toDto(find(phone));
    }

    @Transactional
    public void d(String phone) {
        Member member = find(phone);
        memberRepository.delete(member);
    }
}
