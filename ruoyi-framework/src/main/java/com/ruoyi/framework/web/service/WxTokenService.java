package com.ruoyi.framework.web.service;

import com.ruoyi.base.domain.BaseUser;
import com.ruoyi.common.constant.WxConstant;
import com.ruoyi.common.core.redis.RedisCache;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class WxTokenService {

    /**
     * 和后台共用同样的秘钥
     */
    @Value("${token.header}")
    private String header;
    @Value("${token.secret}")
    private String secret;
    @Value("${token.expireTime}")
    private int expireTime;
    @Autowired
    private RedisCache redisCache;

    public Claims parseToken(String token)
    {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    public String createToken(Map<String, Object> claims)
    {
        String token = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, secret).compact();
        return token;
    }

    public Object createAppToken(BaseUser user) {
        redisCache.setCacheObject(WxConstant.LOGIN_APP_USER_KEY + user.getId(), user);
        Map<String, Object> claims = new HashMap<>();
        claims.put(WxConstant.LOGIN_APP_USER_KEY, user.getId());
        return createToken(claims);
    }

}
