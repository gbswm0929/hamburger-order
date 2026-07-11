package com.asdf.hamburgerkiosk.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류"),

    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 회원입니다."),
    DUPLICATE_PHONE_NUMBER(HttpStatus.CONFLICT, "이미 사용 중인 전화번호입니다."),

    DUPLICATE_MENU_NAME(HttpStatus.CONFLICT, "이미 사용 중인 메뉴 이름입니다."),
    MENU_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 메뉴입니다."),

    ORDER_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 주문입니다."),
    INVALID_SALE_UNIT(HttpStatus.BAD_REQUEST, "유효하지 않은 조회 단위입니다. (year, month, day 중 하나여야 합니다)");

    private final HttpStatus httpStatus;
    private final String message;
}
