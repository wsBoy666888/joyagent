package com.jd.genie.util;

import cn.hutool.core.net.URLDecoder;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 本地文件解析工具类
 **/
@Slf4j
@Component
public class LocalfileParserUtil {

    @Value("${llm.local.fileParser.baseUrl:http://10.10.31.85:5001}")
    public String fileParserBaseUrl;
    /**
     * 上传文件
     *
     * @param file
     * @return 文件解析内容
     */
    /**
     * 上传MultipartFile文件
     *
     * @param multipartFile
     * @return 文件解析内容
     */
    public Map<String, String> uploadFile(MultipartFile multipartFile) {
        try {
            // 获取原始文件名，并处理中文编码
            String originalFilename = multipartFile.getOriginalFilename();
            if (originalFilename == null) {
                originalFilename = "unknown_file";
            }
            String decodedFileName = URLDecoder.decode(originalFilename, StandardCharsets.UTF_8);
            File tempFile = new File(decodedFileName);
            // 将MultipartFile内容传输到临时文件
            multipartFile.transferTo(tempFile);
            // 调用已有的文件上传方法
            Map<String, String> result = uploadFile(tempFile);
            // 删除临时文件
            tempFile.deleteOnExit();
            return result;
        } catch (Exception e) {
            log.error("MultipartFile转换为File失败 | {}", multipartFile.getOriginalFilename(), e);
            throw new RuntimeException("文件转换失败，请稍后重试！");
        }
    }

    /**
     * 上传文件
     *
     * @param file
     * @return 文件解析内容
     */
    public Map<String, String> uploadFile(File file) {
        try {
            HttpRequest request = sendPost(fileParserBaseUrl + "/upload")
                    .form("file", file);

            HttpResponse response = request.execute();
            log.info("Local文件上传响应：{}", response.body());

            if (response.isOk()) {
                JSONObject jsonObject = JSONUtil.parseObj(response.body());
                Integer code = jsonObject.getInt("code");
                String errMsg = jsonObject.getStr("msg");
                JSONObject jsonData = jsonObject.getJSONObject("data");
                if (Objects.isNull(code) || code != 0) {
                    throw new RuntimeException("文档解析失败，code:" + code + ",错误信息：" + errMsg);
                }
                Map<String, String> map = new HashMap<>(3);
                map.put("content", jsonData.getStr("markdown_content"));
                map.put("nowLength", Objects.toString(jsonData.getStr("now_length"), "0"));
                map.put("originLength", Objects.toString(jsonData.getStr("origin_length"), "0"));
                return map;
            } else {
                log.error("Local文件上传失败 {} - {}", response.getStatus(), response.body());
                throw new RuntimeException("文档解析服务异常，请稍后重试！");
            }
        } catch (Exception e) {
            log.error("Local文件上传异常 | {}", file.getName(), e);
            throw new RuntimeException("文档解析服务异常，请稍后重试！");
        }
    }

    public HttpRequest sendPost(String url) {
        HttpRequest request = HttpRequest.post(url);
        // 设置请求编码为UTF-8
        request.charset("UTF-8");
        return request;
    }

    /**
     * 获取文件扩展名
     *
     * @param fileName
     * @return
     */
    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf('.') == -1) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf('.') + 1);
    }

}