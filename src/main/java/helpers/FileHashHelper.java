package helpers;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class FileHashHelper {

    public static String getFileChecksum(String filePath) {
        byte[] sha512 = null;
        try (InputStream is = Files.newInputStream(Paths.get(filePath))) {
            sha512 = DigestUtils.sha512(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Hex.encodeHexString(sha512);
    }
}
