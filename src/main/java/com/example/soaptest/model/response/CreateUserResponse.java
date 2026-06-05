package com.example.soaptest.model.response;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

@XmlRootElement(
    name = "CreateUserResponse",
    namespace = "http://example.com/user"
)
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class CreateUserResponse {

    private Long id;

    private String message;
}