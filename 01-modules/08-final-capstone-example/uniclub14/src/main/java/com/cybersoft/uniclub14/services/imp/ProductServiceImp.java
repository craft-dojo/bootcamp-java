package com.cybersoft.uniclub14.services.imp;

import com.cybersoft.uniclub14.request.InsertProductRequest;
import com.cybersoft.uniclub14.services.FileServices;
import com.cybersoft.uniclub14.services.ProductService;
import com.cybersoft.uniclub14.utils.CheckSumUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired private FileServices fileServices;

    @Override
    public void insertProduct(InsertProductRequest request) {

        String checkSum = CheckSumUtils.calculateSHA256(request.file());
        System.out.println(checkSum);
        if (checkSum.equals(request.checkSum())) {
            fileServices.saveFile(request.file());
        }
    }
}
