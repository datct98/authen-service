package identity.mapper;

import org.mapstruct.Mapper;

import identity.dto.request.ProfileCreationRequest;
import identity.dto.request.UserCreationRequest;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest toProfileCreationRequest(UserCreationRequest request);
}
