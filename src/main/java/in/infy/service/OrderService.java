package in.infy.service;

import in.infy.dto.OrderDto;
import in.infy.dto.PurchaseOrderRequestDto;
import in.infy.dto.PurchaseOrderResponseDto;

import java.util.List;

public interface OrderService {

    public PurchaseOrderResponseDto createOrder(PurchaseOrderRequestDto orderRequestDto) throws Exception;

    public PurchaseOrderResponseDto updateOrder(PurchaseOrderRequestDto orderRequestDto);

    public PurchaseOrderRequestDto cancelOrder(String orderTrackingNumber);

    public List<OrderDto> getCustomerOrders(String customerEmail);

}
