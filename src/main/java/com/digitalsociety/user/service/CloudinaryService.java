package com.digitalsociety.user.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public String uploadIdProof(MultipartFile file, Long userId) {

        try {
            Map<?, ?> result = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap(
                            "folder", "id-proofs",
                            "public_id", "tenant_" + userId,
                            "overwrite", true,
                            "resource_type", "auto"
                    )
            );
            return (String) result.get("secure_url");

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to upload ID proof image", e);
        }
    }

    public void deleteIdProof(Long userId) {

        try {
            cloudinary.uploader().destroy(
                    "id-proofs/tenant_" + userId,
                    ObjectUtils.emptyMap()
            );
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to delete ID proof image", e);
        }
    }
}