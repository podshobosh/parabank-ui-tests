package com.parabank.context;

import lombok.Getter;
import lombok.Setter;
import com.parabank.models.Customer;

@Getter
@Setter
public class TestContext {

    private Customer customer;
    private String username;
    private String password;
    private Integer customerId;
    private Integer newAccountId;

}
