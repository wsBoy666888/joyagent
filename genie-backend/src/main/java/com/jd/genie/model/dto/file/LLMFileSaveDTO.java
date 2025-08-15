package com.jd.genie.model.dto.file;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class LLMFileSaveDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private MultipartFile file;

}
