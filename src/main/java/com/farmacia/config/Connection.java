package com.farmacia.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Connection {
    private String userName;
    private String password;
    private String host;

}
