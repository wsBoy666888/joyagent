package com.jd.genie.service.impl;

import com.jd.genie.model.dto.file.LLMFileSaveDTO;
import com.jd.genie.service.FileParserService;
import com.jd.genie.util.LocalfileParserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class FileParserServiceImpl implements FileParserService {

    @Autowired
    private LocalfileParserUtil localfileParserUtil;

    @Override
    public Map<String, String> fileUpload(LLMFileSaveDTO dto) {
        Map<String, String> result = localfileParserUtil.uploadFile(dto.getFile());
        log.info("文件上传成功，解析内容长度：{}，文件解析长度：{}", result.get("nowLength"), result.get("originLength"));
        return result;
    }
}
