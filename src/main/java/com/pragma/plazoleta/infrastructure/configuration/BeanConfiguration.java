package com.pragma.plazoleta.infrastructure.configuration;

import com.pragma.plazoleta.domain.api.*;
import com.pragma.plazoleta.domain.spi.*;
import com.pragma.plazoleta.domain.spi.security.IPasswordEncoderPort;
import com.pragma.plazoleta.domain.spi.security.ITokenProviderPort;
import com.pragma.plazoleta.domain.usecase.*;
import com.pragma.plazoleta.infrastructure.output.jpa.adapter.*;
import com.pragma.plazoleta.infrastructure.output.jpa.mapper.*;
import com.pragma.plazoleta.infrastructure.output.jpa.repository.*;
import com.pragma.plazoleta.infrastructure.security.BCryptPasswordEncoderAdapter;
import com.pragma.plazoleta.infrastructure.security.JwtTokenProviderAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtEncoder;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final IUserRepository userRepository;
    private final UserEntityMapper userEntityMapper;
    private final IRoleRepository roleRepository;
    private final RoleEntityMapper roleEntityMapper;
    private final JwtEncoder jwtEncoder;
    private final IRestaurantRepository restaurantRepository;
    private final RestaurantEntityMapper restaurantEntityMapper;
    private final ICategoryRepository categoryRepository;
    private final CategoryEntityMapper categoryEntityMapper;
    private final IDishRepository dishRepository;
    private final DishEntityMapper dishEntityMapper;

    @Bean
    public IUserPersistencePort userPersistencePort() {
        return new UserJpaAdapter(userRepository, userEntityMapper);
    }

    @Bean
    public IUserServicePort userServicePort(IUserPersistencePort userPersistencePort, IPasswordEncoderPort passwordEncoderPort) {
        return new UserUseCase(userPersistencePort, passwordEncoderPort);
    }

    @Bean
    public IRolePersistencePort rolePersistencePort() {
        return new RoleJpaAdapter(roleRepository, roleEntityMapper);
    }

    @Bean
    public IRoleServicePort roleServicePort(IRolePersistencePort rolePersistencePort) {
        return new RoleUseCase(rolePersistencePort);
    }

    @Bean
    public IPasswordEncoderPort passwordEncoderPort() {
        return new BCryptPasswordEncoderAdapter();
    }

    @Bean
    public ITokenProviderPort tokenProviderPort() {
        return new JwtTokenProviderAdapter(jwtEncoder);
    }

    @Bean
    public IAuthServicePort authServicePort(IUserPersistencePort userPersistencePort, IPasswordEncoderPort passwordEncoderPort,
                                            IRolePersistencePort rolePersistencePort, ITokenProviderPort tokenProviderPort) {

        return new AuthUseCase(userPersistencePort, passwordEncoderPort, rolePersistencePort, tokenProviderPort
        );
    }

    @Bean
    public IRestaurantPersistencePort restaurantPersistencePort() {
        return new RestaurantJpaAdapter(restaurantRepository, restaurantEntityMapper);
    }
    @Bean
    public IRestaurantServicePort restaurantServicePort(IRestaurantPersistencePort restaurantPersistencePort) {
        return new RestaurantUseCase(restaurantPersistencePort);
    }

    @Bean
    public ICategoryPersistencePort categoryPersistencePort() {
        return new CategoryJpaAdapter(categoryRepository, categoryEntityMapper);
    }

    @Bean
    public ICategoryServicePort categoryServicePort(ICategoryPersistencePort categoryPersistencePort) {
        return new CategoryUseCase(categoryPersistencePort);
    }

    @Bean
    public IDishPersistencePort dishPersistencePort() {
        return new DishJpaAdapter(dishRepository, dishEntityMapper);
    }

    @Bean
    public IDishServicePort dishServicePort(IDishPersistencePort dishPersistencePort) {
        return new DishUseCase(dishPersistencePort);
    }

}
