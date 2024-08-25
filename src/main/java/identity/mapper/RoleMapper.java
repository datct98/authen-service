package identity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import identity.dto.request.RoleRequest;
import identity.dto.response.RoleResponse;
import identity.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    //@Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
