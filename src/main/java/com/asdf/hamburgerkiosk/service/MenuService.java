package com.asdf.hamburgerkiosk.service;

import com.asdf.hamburgerkiosk.dto.request.MenuCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MenuUpdateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.MenuResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.entity.Menu;
import com.asdf.hamburgerkiosk.exception.BusinessLogicException;
import com.asdf.hamburgerkiosk.exception.ErrorCode;
import com.asdf.hamburgerkiosk.repository.MenuRepository;
import com.asdf.hamburgerkiosk.util.DtoEntityMapper;
import com.asdf.hamburgerkiosk.util.EntityDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuService {
    private final MenuRepository menuRepository;

    protected Menu find(String name) {
        return menuRepository.findByName(name).orElseThrow(() -> new BusinessLogicException(ErrorCode.MENU_NOT_FOUND));
    }

    @Transactional
    public MenuResponseDto c(MenuCreateRequestDto dto) {
        if (menuRepository.existsByName(dto.getName())) {
            throw new BusinessLogicException(ErrorCode.DUPLICATE_MENU_NAME);
        }
        Menu menu = menuRepository.save(DtoEntityMapper.toEntity(dto));
        log.info("메뉴 생성 완료: {}", menu.getName());
        return EntityDtoMapper.toDto(menu);
    }

    @Transactional(readOnly = true)
    public PageResponse<MenuResponseDto> r(
            int page, int size, String sortField, String sortDir
    ) {
        Sort sort =
                sortDir.equalsIgnoreCase("desc")
                        ? Sort.by(sortField).descending()
                        : Sort.by(sortField).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<MenuResponseDto> menuPage = menuRepository.findAll(pageable).map(EntityDtoMapper::toDto);
        return PageResponse.of(menuPage);
    }

    @Transactional(readOnly = true)
    public MenuResponseDto r2(String name) {
        return EntityDtoMapper.toDto(find(name));
    }

    @Transactional
    public MenuResponseDto u(String name, MenuUpdateRequestDto dto) {
        Menu menu = find(name);
        menu.setPrice(dto.getPrice());
        return EntityDtoMapper.toDto(menu);
    }

    @Transactional
    public void d(String name) {
        Menu menu = find(name);
        menuRepository.delete(menu);
    }
}
