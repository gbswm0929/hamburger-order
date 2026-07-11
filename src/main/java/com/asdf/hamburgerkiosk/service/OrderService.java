package com.asdf.hamburgerkiosk.service;

import com.asdf.hamburgerkiosk.dto.request.OrderCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.OrderResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.dto.response.SaleResponseDto;
import com.asdf.hamburgerkiosk.entity.Menu;
import com.asdf.hamburgerkiosk.entity.Order;
import com.asdf.hamburgerkiosk.entity.OrderItem;
import com.asdf.hamburgerkiosk.exception.BusinessLogicException;
import com.asdf.hamburgerkiosk.exception.ErrorCode;
import com.asdf.hamburgerkiosk.repository.OrderRepository;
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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    private static final List<String> VALID_SALE_UNITS = List.of("year", "month", "day");

    private final MemberService memberService;
    private final MenuService menuService;
    private final OrderRepository orderRepository;

    @Transactional
    public OrderResponseDto c(OrderCreateRequestDto dto) {
        Order order = DtoEntityMapper.toEntity();
        List<OrderItem> orderItemArrayList = new ArrayList<>();
        int total = 0;
        for (Map<String, Object> i : dto.getOrderItem()) {
            Menu menu = menuService.find((String) i.get("name"));
            int quantity = (Integer) i.get("quantity");
            OrderItem orderItem = DtoEntityMapper.toEntity(order, menu, quantity);
            orderItemArrayList.add(orderItem);
            total = total + menu.getPrice() * quantity;
        }
        order.getOrderItem().addAll(orderItemArrayList);
        order.setTotal(total);
        Order savedOrder = orderRepository.save(order);
        return EntityDtoMapper.toDto(savedOrder);
    }

    @Transactional(readOnly = true)
    public PageResponse<OrderResponseDto> r(
            int page, int size, String sortField, String sortDir
    ) {
        Sort sort =
                sortDir.equalsIgnoreCase("desc")
                        ? Sort.by(sortField).descending()
                        : Sort.by(sortField).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<OrderResponseDto> orderPage = orderRepository.findAll(pageable).map(EntityDtoMapper::toDto);
        return PageResponse.of(orderPage);
    }

    @Transactional(readOnly = true)
    public OrderResponseDto r2(Long id) {
        return EntityDtoMapper.toDto(orderRepository.findById(id).orElseThrow(() -> new BusinessLogicException(ErrorCode.ORDER_NOT_FOUND)));
    }

    @Transactional(readOnly = true)
    public SaleResponseDto sale(String unit) {
        if (!VALID_SALE_UNITS.contains(unit)) {
            throw new BusinessLogicException(ErrorCode.INVALID_SALE_UNIT);
        }

        LocalDate today = LocalDate.now();
        LocalDateTime from;
        LocalDateTime to;

        switch (unit) {
            case "year" -> {
                from = today.withDayOfYear(1).atStartOfDay();
                to = from.plusYears(1);
            }
            case "month" -> {
                from = today.withDayOfMonth(1).atStartOfDay();
                to = from.plusMonths(1);
            }
            default -> {
                from = today.atStartOfDay();
                to = from.plusDays(1);
            }
        }

        List<Order> orders = orderRepository.findAllByCreatedAtBetween(from, to);
        int totalSales = orders.stream().mapToInt(Order::getTotal).sum();

        return SaleResponseDto.builder()
                .unit(unit)
                .from(from)
                .to(to)
                .totalSales(totalSales)
                .orderCount(orders.size())
                .build();
    }
}
