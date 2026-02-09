package TokenGenerator;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class Main {

    static String buildSampleJsonPayload() {

        // Payment request
//        return "{"
//                + "\"cn\":\"9876543210\","
//                + "\"op\":\"7\","
//                + "\"cir\":\"\","
//                + "\"amt\":\"10\","
//                + "\"reqid\":\"testshkdfcj9171\","
//                + "\"remitterName\":\"Prerna Testing\","
//                + "\"paymentRefID\":\"NX231107767681728991\","
//                + "\"paymentMode\":\"UPI\","
//                + "\"paymentAccountInfo\":\"9999999999@ybl\""
//                + "}";

        // Validation request
        /*
        return "{"
                + "\"amt\":\"100\","
                + "\"cn\":\"9876876768\","
                + "\"op\":\"7\","
                + "\"cir\":\"1\","
                + "\"planCode\":\"bsnl-Andhra-Pradesh-topup-plans-Rs-100.0\","
                + "\"adParams\":{}"
                + "}";
        */

        // View bill request

        return "{"
                + "\"cn\":\"18287218519\","
                + "\"op\":\"214\","
                + "\"cir\":\"\","
                + "\"adParams\":{}"
                + "}";


        // Retailer balance

//        return "{"
//                + "\"memberId\":\"testalpha1@gmail.com\""
//                + "}";


        // Status check
        /*
        return "{"
                + "\"txId\":\"testshkdfcj9168\""
                + "}";
        */
    }

    public static void main(String[] args) {

        try {
            //qst
            String publicKeyInput = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAiSNhWcF3D+j77oZyJd4tLprrSumqMM6//rlU15oSbp6UAb3ClUi16R8ke69CCKGkR5h2cQP0Ao5YdhK2PgutkI9ME4QgjQ8xXXGS04ITnrpA2RqegDE+UPF+10OEyziPCBMsA/rISt1olZo1IPZhHe6gnMAcB21fcY1wEgio/aw2dmFGCYyOTWg0oWBrK474Pg6Vmp1nWHvA2G7mqNQdc2JT5VNg4SCpYcRZkZGJf4Z+hgStvZnxOwLiCmQn0sYIQygbtVVUlFQCOd9kZveMO1unQ0pwqqYIvAAS6/xQRc7gF0TYoj24KZVrqQFzMrv4jdJrLNP0hCVcCPzILv+XNwIDAQAB";
            //String publicKeyInput = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3ClwIV2rUPGBpsuZWUjLfBMAl8RYogUFl6klvITb+xbOTmNADka0IGrmJTDfVnWDLsSMCHPcRAFINufJ10nwahvZWSpVe7I6BVmV+G3QlrWW3yuwn9jvnJzM5A+mxHxTvND7wwrGkQ+KJIN9NWBHZP0CfzWK2iaVIDRTLhOkGKbvhZfIMpzlKX7hAcazNHqLD6VuoSGb4vmU5XyNfMIrfNUft+OKlz6HojzjVIkACz+Ocpd+Fnm+MnadHNIXgZ4A4A9uzVpG4kFctrLVkG3Wrv+UV3WYmnvDkxZ/eGwHZYM/JHGCcmuetaIPcVNl+OEje/B7NIgk81S9QYE5b2yOHwIDAQAB";

            if (publicKeyInput.isEmpty()) {
                System.err.println("No public key provided. Exiting.");
                return;
            }

            String publicKeyBase64 = sanitizePublicKeyInput(publicKeyInput);
// 1) Build JSON payload
            String jsonPayload = buildSampleJsonPayload();
            System.out.println("\nPlain JSON payload:");
            System.out.println(jsonPayload);

            // 2) Generate AES 256-bit session key
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(256, new SecureRandom());
            SecretKey sessionKey = keyGen.generateKey();

            // 3) Generate IV (12 bytes)
            byte[] iv = new byte[12];
            SecureRandom rnd = new SecureRandom();
            rnd.nextBytes(iv);

            // 4) Encrypt JSON payload (AES-GCM)
            GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
            Cipher aesCipher = Cipher.getInstance("AES/GCM/NoPadding");
            aesCipher.init(Cipher.ENCRYPT_MODE, sessionKey, gcmSpec);
            byte[] encryptedPayload =
                    aesCipher.doFinal(jsonPayload.getBytes(StandardCharsets.UTF_8));

            // 5) Load RSA public key
            byte[] pubBytes = Base64.getDecoder().decode(publicKeyBase64);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(pubBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PublicKey publicKey = keyFactory.generatePublic(keySpec);

            // 6) Encrypt session key using RSA
            Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            rsaCipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedSessionKey =
                    rsaCipher.doFinal(sessionKey.getEncoded());

            // 7) Build encrypted JSON output
            String encryptedSessionKeyB64 =
                    Base64.getEncoder().encodeToString(encryptedSessionKey);
            String encryptedPayloadB64 =
                    Base64.getEncoder().encodeToString(encryptedPayload);
            String ivB64 =
                    Base64.getEncoder().encodeToString(iv);

            String keyVersion = "1.0";

            String resultJson = "{"
                    + "\"encryptedSessionKey\":\"" + encryptedSessionKeyB64 + "\","
                    + "\"encryptedPayload\":\"" + encryptedPayloadB64 + "\","
                    + "\"iv\":\"" + ivB64 + "\","
                    + "\"keyVersion\":\"" + keyVersion + "\""
                    + "}";

            System.out.println("\n--- EncryptedRequest JSON ---");
            System.out.println(resultJson);
            System.out.println("--- End ---");

        } catch (Exception e) {
            System.err.println("Error during encryption: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static String sanitizePublicKeyInput(String input) {

        input = input.replace("-----BEGIN PUBLIC KEY-----", "");
        input = input.replace("-----END PUBLIC KEY-----", "");
        input = input.replaceAll("\\s+", "");

        return input;
    }
}
