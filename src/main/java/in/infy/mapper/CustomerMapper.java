package in.infy.mapper;

import in.infy.dto.CustomerDto;
import in.infy.entity.CustomerEntity;
import org.modelmapper.ModelMapper;

public class CustomerMapper {
    private static ModelMapper mapper = new ModelMapper();

    public static CustomerDto convertToDto(CustomerEntity customerEntity) {
        return mapper.map(customerEntity, CustomerDto.class);
    }

    public static CustomerEntity convertToEntity(CustomerDto customerDto) {
        return mapper.map(customerDto, CustomerEntity.class);
    }
}
