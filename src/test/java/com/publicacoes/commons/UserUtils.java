package com.publicacoes.commons;

import com.publicacoes.domain.User;
import lombok.Builder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@Component
public class UserUtils {

    public List<User> newUserList() {
        User user1 = User.builder().id(1L).username("lucas").name("Lucas").email("lucas@test.com").password("123").biography("Dev").createdAt(LocalDateTime.now()).build();
        User user2 = User.builder().id(2L).username("ana").name("Ana").email("ana@test.com").password("123").biography("UX").createdAt(LocalDateTime.now()).build();
        return new ArrayList<>(List.of(user1, user2));
    }
}
