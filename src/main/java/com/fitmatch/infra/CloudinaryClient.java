// infra/CloudinaryClient.java
package com.fitmatch.infra;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Component
@ConditionalOnBean(Cloudinary.class)
@RequiredArgsConstructor
public class CloudinaryClient {
    private final Cloudinary cloudinary;

    public Map uploadImage(MultipartFile file, String folder) {
        try {
            return cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap(
                    "folder", folder,
                    "eager", new Object[]{ ObjectUtils.asMap("width", 512, "height", 512, "crop", "fit") }
            ));
        } catch (Exception e){
            throw new IllegalArgumentException("UPLOAD_FAILED: " + e.getMessage());
        }
    }
}
