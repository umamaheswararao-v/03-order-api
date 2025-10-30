package in.infy.mapper;

import in.infy.dto.OrderDto;
import in.infy.entity.OrderEntity;
import org.modelmapper.ModelMapper;

public class OrderMapper {
    private static ModelMapper mapper = new ModelMapper();

    public static OrderDto convertToDto(OrderEntity orderEntity) {
        return mapper.map(orderEntity, OrderDto.class);
    }

    public static OrderEntity convertToEntity(OrderDto orderDto) {
        return mapper.map(orderDto, OrderEntity.class);
    }
}
