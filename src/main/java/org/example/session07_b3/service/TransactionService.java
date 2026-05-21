package org.example.session07_b3.service;

import org.example.session07_b3.aspect.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công";
    }
    @RequiresOTP
    public String transfer(String toUser,double amount, String otp) {
        return "Giao dịch thành công";
    }
    public String getBalance() {
        return "Số dư: 100 VNĐ";
    }
}
