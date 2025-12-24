package com.mycompany.nifi.config;

import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NifiConfig {

    @Value("${nifi.base.url}")
    private String nifiBaseUrl;

    @Value("${nifi.base.urlHttp}")
    private String urlHttp;

    @PostConstruct
    public void init() {
        String nifiApiBase = nifiBaseUrl + "/nifi-api";
    }

    public String getNifiBaseUrl() {
        return nifiBaseUrl;
    }

    public String getNifiApiBase() {
        return nifiBaseUrl + "/nifi-api";
    }

    public String getUrlHttp() {
        return urlHttp;
    }
}
