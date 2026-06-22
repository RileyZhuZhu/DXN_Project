package com.hsfw.pmbasicdata.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * @author 秦永辉
 * @date 2020/4/23
 * 系统启动后需要自动执行的任务
 */
@Component
public class RunTask implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
    }
}
