// api/MediaApi.java
package com.fitmatch.api;

import com.fitmatch.common.ApiResponse;
import com.fitmatch.infra.CloudinaryClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/media")
@ConditionalOnBean(CloudinaryClient.class)
@RequiredArgsConstructor
public class MediaApi {
    private final CloudinaryClient cloudinaryClient;

    @PostMapping("/image")
    public ApiResponse<Map> upload(@RequestParam("file") MultipartFile file) {
        var res = cloudinaryClient.uploadImage(file, "fitmatch");
        return ApiResponse.ok(res);
    }
}
