package com.jd.genie.service;

import com.jd.genie.model.dto.file.LLMFileSaveDTO;

import java.util.Map;

public interface FileParserService {
    /**
     * 文件上传
     *
     * @param dto
     * @return
     */
    Map<String, String> fileUpload(LLMFileSaveDTO dto);
}
