package com.onlineorder.service.impl;

import com.onlineorder.common.Constants;
import com.onlineorder.entity.Merchant;
import com.onlineorder.mapper.MerchantMapper;
import com.onlineorder.service.MerchantService;
import com.onlineorder.util.JwtUtil;
import com.onlineorder.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MerchantServiceImpl implements MerchantService {
    @Autowired
    private MerchantMapper merchantMapper;

    @Override
    public Merchant register(String phone, String password, String name) {
        Merchant existMerchant = merchantMapper.selectByPhone(phone);
        if (existMerchant != null) {
            throw new RuntimeException("该手机号已注册");
        }
        Merchant merchant = new Merchant();
        merchant.setPhone(phone);
        merchant.setPassword(PasswordUtil.encode(password));
        merchant.setName(name);
        merchant.setStatus(0);
        merchantMapper.insert(merchant);
        return merchant;
    }

    @Override
    public String login(String phone, String password) {
        Merchant merchant = merchantMapper.selectByPhone(phone);
        if (merchant == null || !PasswordUtil.matches(password, merchant.getPassword())) {
            throw new RuntimeException("手机号或密码错误");
        }
        return JwtUtil.generateToken(merchant.getId(), Constants.USER_TYPE_MERCHANT);
    }

    @Override
    public Merchant getMerchantInfo(Long merchantId) {
        return merchantMapper.selectById(merchantId);
    }

    @Override
    public void updateMerchantInfo(Merchant merchant) {
        merchantMapper.update(merchant);
    }

    @Override
    public void updateStatus(Long merchantId, Integer status) {
        merchantMapper.updateStatus(merchantId, status);
    }

    @Override
    public List<Merchant> getAllMerchants(Integer status) {
        return merchantMapper.selectAll(status);
    }
}
