package com.ruoyi.common.config;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.ruoyi.common.constant.OssConstants;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OssConfig {

    private OSS ossClient;

    @Bean
    public OSS getOssClient() {
        ossClient = new OSSClientBuilder().build(OssConstants.END_POINT, OssConstants.ACCESS_KEY_ID, OssConstants.ACCESS_KEY_SECRET);
        return ossClient;
    }

    @PreDestroy
    public void onDestroy() {
        ossClient.shutdown();
    }

}