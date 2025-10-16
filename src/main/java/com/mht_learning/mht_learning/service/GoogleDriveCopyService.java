package com.mht_learning.mht_learning.service;

import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.Permission;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class GoogleDriveCopyService {

    private final Drive driveService;

    private static final String sharedFolderId = "17xVneCuFUw7PoJUHSwIC7IP21IoFWNEy";

    /**
     * Copy a Google Sheet to a shared folder and make it publicly readable
     *
     * @param sourceFileId ID of the original Google Sheet
     * @return Shareable link of the copied file
     * @throws Exception
     */
    public String copyGoogleSheet(String sourceFileId) throws Exception {
        // Prepare metadata
        File copyMetadata = new File();
        copyMetadata.setName("Học Tiếng Anh ProVip");
        copyMetadata.setParents(Collections.singletonList(sharedFolderId)); // Copy into shared folder

        // Copy the file
        File copiedFile = driveService.files().copy(sourceFileId, copyMetadata).execute();
        String newFileId = copiedFile.getId();

        // Make it publicly readable
        Permission permission = new Permission()
                .setType("anyone")
                .setRole("reader");
        driveService.permissions().create(newFileId, permission).execute();

        // Get the shareable link
        File newFile = driveService.files().get(newFileId)
                .setFields("webViewLink") // Only retrieve webViewLink
                .execute();

        // Return the link
        return newFile.getWebViewLink();
    }
}
