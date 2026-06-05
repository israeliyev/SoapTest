package com.example.soaptest.endpoint;

import com.example.soaptest.entity.User;
import com.example.soaptest.model.request.CreateUserRequest;
import com.example.soaptest.model.response.CreateUserResponse;
import com.example.soaptest.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class UserEndpoint {

    private static final String NAMESPACE_URI =
            "http://example.com/user";

    private final UserService userService;

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "CreateUserRequest")
    @ResponsePayload
    public CreateUserResponse createUser(
            @RequestPayload CreateUserRequest request) {

        User user = userService.createUser(
                request.getName(),
                request.getEmail());

        CreateUserResponse response =
                new CreateUserResponse();

        response.setId(user.getId());
        response.setMessage(
                "User created successfully");

        return response;
    }
}