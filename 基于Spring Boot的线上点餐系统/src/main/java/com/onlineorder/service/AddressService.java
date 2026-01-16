package com.onlineorder.service;

import com.onlineorder.entity.Address;
import java.util.List;

public interface AddressService {
    void addAddress(Address address);
    List<Address> getUserAddresses(Long userId);
    Address getAddressById(Long id);
    void updateAddress(Address address);
    void deleteAddress(Long id);
    void setDefaultAddress(Long userId, Long addressId);
}
