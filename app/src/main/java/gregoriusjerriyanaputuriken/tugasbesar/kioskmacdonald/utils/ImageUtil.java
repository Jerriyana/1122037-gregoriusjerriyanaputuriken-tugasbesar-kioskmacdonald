package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ImageUtil {
    public static String copyImageToProject(File sourceFile, String menuName) {
        if (sourceFile == null || !sourceFile.exists())
            return "";
        try {            
            File dir = new File("images");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            String cleanName = menuName.replaceAll("\\s+", "").toLowerCase();
            String originalName = sourceFile.getName();
            String ext = originalName.substring(originalName.lastIndexOf("."));

            String newFileName = cleanName + ext;
            Path sourcePath = sourceFile.toPath();
            
            File destinationFile = new File(dir, newFileName);
            Path destinationPath = destinationFile.toPath();

            Files.copy(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);
                        
            System.out.println("LOG INFO: Gambar berhasil disimpan di: " + destinationFile.getAbsolutePath());
            
            return "images/" + newFileName;
        } catch (Exception e) {
            System.out.println("LOG ERROR: Gagal menyimpan gambar!");
            e.printStackTrace();
            return "";
        }
    }
}