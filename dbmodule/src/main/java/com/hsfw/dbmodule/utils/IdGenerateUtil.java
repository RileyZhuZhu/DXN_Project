package com.hsfw.dbmodule.utils;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class IdGenerateUtil {
    public IdGenerateUtil()
    {

    }
    public static String generateId()
    {
        return UUID.randomUUID().toString().replace("-","");
    }
}
