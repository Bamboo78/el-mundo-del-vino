// ignore_for_file: avoid_print
import 'dart:convert';
import 'package:crypto/crypto.dart';

void main(List<String> args) {
  if (args.isEmpty) {
    print('⚠️  Por favor, proporciona un email como argumento.');
    print('Ejemplo: dart run generate_code.dart "usuario@email.com"');
    print('Ejemplo con certificado: dart run generate_code.dart "usuario@email.com" --certificate');
    return;
  }

  final email = args[0];
  final bool showCertificate = args.contains('--certificate') || args.contains('-c');
  
  final code = generateCode(email);
  final certificateCode = generateCertificateCode(email);
  
  print('------------------------------------------------');
  print('Email:            $email');
  print('Código acceso:    $code');
  if (showCertificate) {
    print('Certificado:      $certificateCode');
  }
  print('------------------------------------------------');
}

String generateCode(String email) {
  const secret = 'mi_secret_v1_2025';
  const charset = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
  final normalized = email.trim().toLowerCase();
  final hmac = Hmac(sha256, utf8.encode(secret));
  final digest = hmac.convert(utf8.encode(normalized)).bytes;
  final buffer = StringBuffer();
  for (int i = 0; i < 6; i++) {
    final idx = digest[i] % charset.length;
    buffer.write(charset[idx]);
  }
  return buffer.toString();
}

/// Genera un código de certificado único que demuestra la finalización del curso
/// Este código se genera usando un secreto diferente para mayor seguridad
/// Formato: ABC-XYZ (3-3 caracteres separados por guión)
String generateCertificateCode(String email) {
  const secret = 'mi_secret_certificate_2025';
  const charset = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789';
  final normalized = email.trim().toLowerCase();
  final hmac = Hmac(sha256, utf8.encode(secret));
  final digest = hmac.convert(utf8.encode(normalized)).bytes;
  
  final buffer = StringBuffer();
  for (int i = 0; i < 3; i++) {
    final idx = digest[i] % charset.length;
    buffer.write(charset[idx]);
  }
  buffer.write('-');
  for (int i = 3; i < 6; i++) {
    final idx = digest[i] % charset.length;
    buffer.write(charset[idx]);
  }
  return buffer.toString();
}
