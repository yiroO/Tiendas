package com.cloe.courier.model.enums;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

@Slf4j
public enum SystemValueTypes {
    MODULE,
    ACCESS_LEVEL;

    public static SystemValueTypes findByString(String value) {
        if (StringUtils.isBlank(value)) {
            return null;
        }
        try {
            return SystemValueTypes.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            log.error("[SystemValueTypes] findByString (IllegalArgumentException): {}", e.getMessage());
            return null;
        }
    }
}
