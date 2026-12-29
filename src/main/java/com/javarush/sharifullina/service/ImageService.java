package com.javarush.sharifullina.service;

import com.javarush.sharifullina.exception.AppException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;


@Slf4j
public class ImageService {
    private final Path imagesPath;
    private final String DEFAULT_IMAGE = "default_image.png";
    private final List<String> extList = List.of(".png", ".jpg", ".jpeg", ".gif", ".bmp", ".webp", ".tiff", ".svg");

    ImageService(Path imagesPath) {
        this.imagesPath = Objects.requireNonNull(imagesPath, "Путь к изображениям не может быть null");
    }

    public ImageService() {
        this(getImagesPath());
    }

    public String getImage(String imageName) {
        return extList.stream()
                .map(ext -> imagesPath.resolve(imageName + ext))
                .filter(Files::exists)
                .findFirst()
                .map(path -> "/images/" + path.getFileName())
                .orElseGet(() -> {
                    log.debug("Изображение для '{}' не найдено, возвращается изображение по умолчанию", imageName);
                    return "/images/" + DEFAULT_IMAGE;
                });
    }

    @SneakyThrows
    private static Path getImagesPath() {
        return Paths.get(ImageService.class.getResource("/").toURI())
                .getParent()
                .getParent()
                .resolve("images");
    }

    public String uploadImage(HttpServletRequest req, String imageName){
        Part data;
        try {
            data = req.getPart("image");
        } catch (IOException | ServletException e) {
            log.error("Ошибка при получении части запроса 'image' для файла '{}'", imageName, e);
            throw new AppException("Не удалось прочитать загружаемый файл", e);
        }

        if (Objects.nonNull(data) && data.getSize() > 0) {
            String originalFilename = data.getSubmittedFileName();
            if (originalFilename == null || originalFilename.isBlank()) {
                log.warn("Загружаемый файл для '{}' не содержит имени (submittedFileName is null or blank)", imageName);
                return null;
            }
            String safeOriginalName = Path.of(originalFilename).getFileName().toString();
            int dotIndex = originalFilename.lastIndexOf(".");

            String ext = (dotIndex != -1) ? originalFilename.substring(dotIndex).toLowerCase() : ".png";

            deleteOldFiles(imageName);

            String newFilename = imageName + ext;
            Path targetPath = imagesPath.resolve(newFilename).normalize();
            if (!targetPath.startsWith(imagesPath.normalize())) {
                log.error("Попытка Path Traversal при загрузке файла: '{}' -> {}", originalFilename, targetPath);
                throw new SecurityException("Некорректное имя файла: " + originalFilename);
            }

            try (InputStream input = data.getInputStream()) {
                Files.copy(input, targetPath, StandardCopyOption.REPLACE_EXISTING);
                log.info("Изображение '{}' успешно сохранено в {}", newFilename, targetPath);
            } catch (IOException e) {
                log.error("Ошибка при сохранении изображения '{}' по пути {}", newFilename, targetPath, e);
                throw new AppException("Не удалось сохранить файл изображения", e);
            }

            return newFilename;
        }
        return null;
    }

    private void deleteOldFiles(String filename) {
        extList.forEach(ext -> {
            Path p = imagesPath.resolve(filename + ext);
            try {
                if (Files.deleteIfExists(p)) {
                    log.debug("Удалён старый файл изображения: {}", p);
                }
            } catch (IOException e) {
                log.error("Ошибка при удалении старого файла изображения: {}", p, e);
                throw new AppException("Не удалось удалить старый файл изображения", e);
            }
        });
    }
}
