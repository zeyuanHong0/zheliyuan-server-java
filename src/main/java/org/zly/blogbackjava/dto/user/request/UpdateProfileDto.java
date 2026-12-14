package org.zly.blogbackjava.dto.user.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateProfileDto {

    @Size(min = 1, max = 20, message = "用户名长度需在1到20个字符之间")
    @Pattern(regexp = "^(?!\\s+$).*$", message = "用户名不能为空白字符")
    private String username;

    @Min(value = 0, message = "性别参数不合法")
    @Max(value = 2, message = "性别参数不合法")
    private Integer gender;

    @Size(max = 10, message = "职业长度不能超过10个字符")
    private String profession;

    @Size(max = 50, message = "备注长度不能超过50个字符")
    private String remark;

    private String avatar;
}
