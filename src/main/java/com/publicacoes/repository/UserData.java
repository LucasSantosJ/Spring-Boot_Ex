package com.publicacoes.repository;

import com.publicacoes.domain.User;
import lombok.Builder;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Getter
@Builder
public class UserData {
    private final List<User> users = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1);
}
