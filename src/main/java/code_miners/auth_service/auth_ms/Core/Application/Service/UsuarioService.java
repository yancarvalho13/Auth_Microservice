package code_miners.auth_service.auth_ms.Core.Application.Service;

import code_miners.auth_service.auth_ms.Core.Application.Contracts.Persistence.IUsuarioRepository;
import code_miners.auth_service.auth_ms.Core.Application.Contracts.Service.IUsuarioService;
import code_miners.auth_service.auth_ms.Core.Application.Dto.Usuario.UsuarioRequest;
import code_miners.auth_service.auth_ms.Core.Application.Dto.Usuario.UsuarioResponse;
import code_miners.auth_service.auth_ms.Core.Application.Mapper.IUsuarioMapper;
import code_miners.auth_service.auth_ms.Core.Domain.Exception.UserAlreadyExistsException;

public class UsuarioService implements IUsuarioService {
    private final IUsuarioRepository repository;
    private final IUsuarioMapper mapper;
    public UsuarioService(IUsuarioRepository repository, IUsuarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public UsuarioResponse register(UsuarioRequest request) {
        if(repository.getUserByEmail(request.email()) != null){
            throw new UserAlreadyExistsException(request.email());
        }

        var entity = mapper.toEntity(request);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }
}
