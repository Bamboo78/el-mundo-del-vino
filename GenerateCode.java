import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/**
 * Generador de códigos de acceso y certificación para My Secret Wine
 * 
 * Este programa genera dos tipos de códigos a partir de un email usando HMAC-SHA256:
 * 1. Código de acceso: 6 caracteres alfanuméricos (acceso a la app)
 * 2. Código de certificado: Formato ABC-XYZ (certificación de finalización)
 * 
 * Uso:
 *   javac GenerateCode.java
 *   java GenerateCode "usuario@email.com"
 *   java GenerateCode "usuario@email.com" --certificate
 */
public class GenerateCode {
    
    private static final String SECRET = "mi_secret_v1_2025";
    private static final String CERTIFICATE_SECRET = "mi_secret_certificate_2025";
    private static final String CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String CERTIFICATE_CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String HMAC_ALGORITHM = "HmacSHA256";
    private static final int CODE_LENGTH = 6;
    
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("⚠️  Por favor, proporciona un email como argumento.");
            System.out.println("Ejemplo: java GenerateCode \"usuario@email.com\"");
            System.out.println("Ejemplo con certificado: java GenerateCode \"usuario@email.com\" --certificate");
            return;
        }
        
        String email = args[0];
        boolean showCertificate = false;
        
        for (String arg : args) {
            if (arg.equals("--certificate") || arg.equals("-c")) {
                showCertificate = true;
                break;
            }
        }
        
        String code = generateCode(email);
        String certificateCode = generateCertificateCode(email);
        
        System.out.println("------------------------------------------------");
        System.out.println("Email:            " + email);
        System.out.println("Código acceso:    " + code);
        if (showCertificate) {
            System.out.println("Certificado:      " + certificateCode);
        }
        System.out.println("------------------------------------------------");
    }
    
    /**
     * Genera un código de acceso único de 6 caracteres para el email dado
     * 
     * @param email El correo electrónico del usuario
     * @return Código alfanumérico de 6 caracteres
     */
    public static String generateCode(String email) {
        return generateHashCode(email, SECRET, CHARSET, CODE_LENGTH, false);
    }
    
    /**
     * Genera un código de certificado único que demuestra la finalización del curso
     * Formato: ABC-XYZ (3-3 caracteres separados por guión)
     * 
     * @param email El correo electrónico del usuario
     * @return Código de certificado formato ABC-XYZ
     */
    public static String generateCertificateCode(String email) {
        return generateHashCode(email, CERTIFICATE_SECRET, CERTIFICATE_CHARSET, CODE_LENGTH, true);
    }
    
    /**
     * Método interno para generar códigos HMAC
     */
    private static String generateHashCode(String email, String secret, String charset, 
                                          int length, boolean withHyphen) {
        try {
            // 1. Normalizar el email (trim + minúsculas)
            String normalized = email.trim().toLowerCase();
            
            // 2. Crear instancia HMAC-SHA256
            Mac hmac = Mac.getInstance(HMAC_ALGORITHM);
            SecretKeySpec secretKey = new SecretKeySpec(
                secret.getBytes(StandardCharsets.UTF_8), 
                HMAC_ALGORITHM
            );
            hmac.init(secretKey);
            
            // 3. Generar hash del email normalizado
            byte[] hashBytes = hmac.doFinal(normalized.getBytes(StandardCharsets.UTF_8));
            
            // 4. Convertir primeros bytes a caracteres
            StringBuilder code = new StringBuilder(length + (withHyphen ? 1 : 0));
            for (int i = 0; i < length; i++) {
                // Insertar guión en la mitad si es certificado
                if (withHyphen && i == length / 2) {
                    code.append('-');
                }
                // Convertir byte a int positivo y aplicar módulo
                int index = (hashBytes[i] & 0xFF) % charset.length();
                code.append(charset.charAt(index));
            }
            
            return code.toString();
            
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Error al generar código: " + e.getMessage(), e);
        }
    }
    
    /**
     * Verifica si un código de acceso es válido para un email dado
     * 
     * @param email El correo electrónico
     * @param code El código a verificar
     * @return true si el código es válido, false en caso contrario
     */
    public static boolean verifyCode(String email, String code) {
        String expectedCode = generateCode(email);
        return expectedCode.equals(code);
    }
    
    /**
     * Verifica si un código de certificado es válido para un email dado
     * 
     * @param email El correo electrónico
     * @param certificateCode El código de certificado a verificar
     * @return true si el código es válido, false en caso contrario
     */
    public static boolean verifyCertificateCode(String email, String certificateCode) {
        String expectedCode = generateCertificateCode(email);
        return expectedCode.equals(certificateCode);
    }
}
