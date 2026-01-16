package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Address;
import com.onlineorder.service.AddressService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    private AddressService addressService;

    @PostMapping("/add")
    public Result<String> addAddress(HttpServletRequest request, @RequestBody Address address) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        address.setUserId(userId);
        addressService.addAddress(address);
        return Result.success("添加成功");
    }

    @GetMapping("/list")
    public Result<List<Address>> getUserAddresses(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        List<Address> addresses = addressService.getUserAddresses(userId);
        return Result.success(addresses);
    }

    @PutMapping("/update")
    public Result<String> updateAddress(@RequestBody Address address) {
        addressService.updateAddress(address);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return Result.success("删除成功");
    }

    @PutMapping("/default")
    public Result<String> setDefaultAddress(HttpServletRequest request, @RequestParam Long addressId) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        addressService.setDefaultAddress(userId, addressId);
        return Result.success("设置成功");
    }
}
