package br.com.gestcondominio.storage.services;

public interface StorageService {
    String storeFile(byte[] content, String unitCode, String documentType);
}