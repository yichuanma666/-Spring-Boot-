package com.onlineorder.service.impl;

import com.onlineorder.entity.Address;
import com.onlineorder.mapper.AddressMapper;
import com.onlineorder.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {
    @Autowired
    private AddressMapper addressMapper;

    @Override
    public void addAddress(Address address) {
        if (address.getIsDefault() == 1) {
            addressMapper.clearDefault(address.getUserId());
        }
        addressMapper.insert(address);
    }

    @Override
    public List<Address> getUserAddresses(Long userId) {
        return addressMapper.selectByUserId(userId);
    }

    @Override
    public Address getAddressById(Long id) {
        return addressMapper.selectById(id);
    }

    @Override
    public void updateAddress(Address address) {
        if (address.getIsDefault() == 1) {
            addressMapper.clearDefault(address.getUserId());
        }
        addressMapper.update(address);
    }

    @Override
    public void deleteAddress(Long id) {
        addressMapper.delete(id);
    }

    @Override
    public void setDefaultAddress(Long userId, Long addressId) {
        addressMapper.clearDefault(userId);
        Address address = addressMapper.selectById(addressId);
        if (address != null) {
            address.setIsDefault(1);
            addressMapper.update(address);
        }
    }
}
