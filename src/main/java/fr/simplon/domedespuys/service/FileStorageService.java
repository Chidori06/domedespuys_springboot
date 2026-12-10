package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.exception.InvalidFileException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final Map<String, String> ALLOWED = Map.of(
            "image/jpeg", ".jpg", "image/png", ".png", "image/webp", ".webp");
    private final Path root;
    public FileStorageService(@Value("${app.upload-dir}") String uploadDir) {
        this.root = Paths.get(uploadDir).toAbsolutePath().normalize();
    }
    public String store(MultipartFile file) {
        if (file.isEmpty()) {
            throw new InvalidFileException("Le fichier est vide");
        }
        String extension = ALLOWED.get(file.getContentType()); // liste blanche
        if (extension == null) {
            throw new InvalidFileException("Type non autorisé : "+ file.getContentType());
        }
        String filename = UUID.randomUUID() + extension; // jamais le nom d'origine
        try (InputStream in = file.getInputStream()) {
            Files.createDirectories(root);
            Files.copy(in, root.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible d'enregistrer le fichier", e);
        }
        return filename;
    }

    public void delete(String filename) {
        Path file = root.resolve(filename).normalize();
        // Sécurité : on refuse de sortir du dossier uploads ("../../application.properties")
        if (!file.startsWith(root)) {
            throw new InvalidFileException("Nom de fichier invalide : " + filename);
        }
        try {
            Files.deleteIfExists(file);
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible de supprimer le fichier", e);
        }
    }
}
