package com.cybersoft.uniclub14.request;

import org.springframework.web.multipart.MultipartFile;

public record InsertProductRequest(MultipartFile file, String checkSum) {}
