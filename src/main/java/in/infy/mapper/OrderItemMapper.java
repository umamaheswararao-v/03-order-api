package in.infy.mapper;

import in.infy.dto.OrderItemDto;
import in.infy.entity.OrderItemEntity;
import org.modelmapper.ModelMapper;

public class OrderItemMapper {
    private static ModelMapper mapper = new ModelMapper();

    public static OrderItemDto convertToDto(OrderItemEntity orderItemEntity) {
        return mapper.map(orderItemEntity, OrderItemDto.class);
    }

    public static OrderItemEntity convertToEntity(OrderItemDto orderItemDto) {
        return mapper.map(orderItemDto, OrderItemEntity.class);
    }
}
