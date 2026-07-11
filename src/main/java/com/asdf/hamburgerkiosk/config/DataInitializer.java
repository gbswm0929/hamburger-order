package com.asdf.hamburgerkiosk.config;

import com.asdf.hamburgerkiosk.dto.request.MemberCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MenuCreateRequestDto;
import com.asdf.hamburgerkiosk.entity.Member;
import com.asdf.hamburgerkiosk.entity.Menus;
import com.asdf.hamburgerkiosk.entity.Role;
import com.asdf.hamburgerkiosk.repository.MemberRepository;
import com.asdf.hamburgerkiosk.repository.MenuRepository;
import com.asdf.hamburgerkiosk.service.AuthService;
import com.asdf.hamburgerkiosk.service.MenuService;
import com.asdf.hamburgerkiosk.util.DtoEntityMapper;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {
    private final MemberRepository memberRepository;
    private final MenuRepository menuRepository;
    private final AuthService authService;
    private final MenuService menuService;

    @Override
    public void run(@NonNull ApplicationArguments args)
            throws Exception {
        initMembers();
        initMenu();
    }

    private void initMembers() {
        if (memberRepository.count() > 0) return;

        Member admin = DtoEntityMapper.toEntity(new MemberCreateRequestDto("admin", "010-0000-0000"));
        admin.setRole(Role.ADMIN);
        memberRepository.save(admin);
        log.info("샘플 회원 데이터 생성 완료");
    }

    private void initMenu() {
        if (menuRepository.count() > 0) return;

        menuService.c(new MenuCreateRequestDto("버거", 10000, Menus.burger));
        menuService.c(new MenuCreateRequestDto("음료", 5000, Menus.drink));
        menuService.c(new MenuCreateRequestDto("디저트", 8000, Menus.dessert));
        log.info("샘플 메뉴 데이터 생성 완료");
    }
}
