package com.hsfw.pmefficiencyanaly.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface ImportCSVManuallyService {

    void importCSVManually(MultipartFile uploadFiles, String name,String experId);

    Map<String,Object> upLoadFile(MultipartFile uploadFiles, String name);
}
