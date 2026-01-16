package com.onlineorder.service;

import com.onlineorder.entity.Merchant;
import java.util.List;

public interface MerchantService {
    Merchant register(String phone, String password, String name);
    String login(String phone, String password);
    Merchant getMerchantInfo(Long merchantId);
    void updateMerchantInfo(Merchant merchant);
    void updateStatus(Long merchantId, Integer status);
    List<Merchant> getAllMerchants(Integer status);
}
