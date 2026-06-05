package com.example.soaptest.model.request;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

@XmlRootElement(
    name = "CreateUserRequest",
    namespace = "http://example.com/user"
)
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class CreateUserRequest {

    private String name;

    private String email;
}

