package com.easylive.entity.request.account;

import com.easylive.entity.constants.Constants;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/2 20:57
 **/
@Data
public class WebLoginReqVO {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Pattern(regexp = Constants.REGEX_PASSWORD)
    private String password;

    @NotBlank
    private String checkCodeKey;

    @NotBlank
    private String checkCode;

}
