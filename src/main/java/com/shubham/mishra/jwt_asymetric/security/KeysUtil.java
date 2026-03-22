package com.shubham.mishra.jwt_asymetric.security;

import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Component
public class KeysUtil {

    @SneakyThrows
    public PrivateKey getPrivateKey() {
        var privateKey = Files.readString(Path.of("src/main/resources/private.pem"));
        privateKey = privateKey.replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        var decoded = Base64.getDecoder().decode(privateKey);

        var spec = new PKCS8EncodedKeySpec(decoded);
        var kf = KeyFactory.getInstance("RSA");
        return kf.generatePrivate(spec);
    }

    @SneakyThrows
    public PublicKey getPublicKey(){
        var publicKey = Files.readString(Path.of("src/main/resources/public.pem"));
        publicKey = publicKey.replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        var decoded = Base64.getDecoder().decode(publicKey);
        var spec = new X509EncodedKeySpec(decoded);
        var kf = KeyFactory.getInstance("RSA");

        return kf.generatePublic(spec);
    }
}
