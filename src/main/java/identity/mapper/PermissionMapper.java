package identity.mapper;

import org.mapstruct.Mapper;

import identity.dto.request.PermissionRequest;
import identity.dto.response.PermissionResponse;
import identity.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
