package test1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import test1.entity.User;

import java.io.Serializable;

@Slf4j
@Component
public class CustomPermissionEvaluator implements PermissionEvaluator {

    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
        User user = (User) targetDomainObject;
        String p = (String) permission;
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(p));
    }

    @Override
    public boolean hasPermission(Authentication authentication, Serializable targetId, String targetType, Object permission) {

        log.info("targetId = {}", targetId);

        return true;
    }
}
