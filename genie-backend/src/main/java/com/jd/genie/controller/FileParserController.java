package com.jd.genie.controller;

import com.jd.genie.config.GenieConfig;
import com.jd.genie.model.dto.file.LLMFileSaveDTO;
import com.jd.genie.service.FileParserService;
import com.jd.genie.util.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@Slf4j
@RestController
@RequestMapping("/fileParser")
public class FileParserController {
    @Autowired
    protected GenieConfig genieConfig;

    @Autowired
    private FileParserService fileParserService;

    @PostMapping(value = "/upload")
    public R<Map<String, String>> fileUpload(LLMFileSaveDTO dto) {
        try {
            Map<String, String> result = fileParserService.fileUpload(dto);
            return R.ok(result);
        } catch (Exception e) {
            log.error("文件上传失败", e);
            return R.failed("文件上传失败");
        }
    }


}
    