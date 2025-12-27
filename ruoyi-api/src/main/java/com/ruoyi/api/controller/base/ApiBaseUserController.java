package com.ruoyi.api.controller.base;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.base.domain.BaseUser;
import com.ruoyi.base.mapper.BaseUserMapper;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.framework.web.service.WxTokenService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;

@RestController
@RequestMapping("api/base/user")
public class ApiBaseUserController extends BaseController {

    @Resource
    private BaseUserMapper mapper;
    @Resource
    private WxTokenService wxTokenService;

    @PostMapping("login")
    public JSONObject login(@RequestBody BaseUser baseUser) {
        JSONObject json = new JSONObject();
        BaseUser user = mapper.selectBaseUserByMobileNo(baseUser.getMobileNo());
        if (user != null) {
            json.put("code", HttpStatus.SUCCESS);
            json.put("user", user);
            json.put("token",wxTokenService.createAppToken(user));
            json.put("perms",new HashSet<String>());//TODO
            return json;
        }
        json.put("code", HttpStatus.ERROR);
        json.put("msg", "用户不存在!");
        return json;
    }

}
