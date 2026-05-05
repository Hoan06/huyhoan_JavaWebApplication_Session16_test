package ra.service;

import java.math.BigDecimal;

public interface WalletService {
    void transferMoney(Long fromWalletId, Long toWalletId, Double amount);
    void saveSystemLog(String message);
}
