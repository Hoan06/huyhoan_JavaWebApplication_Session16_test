package ra.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ra.model.entity.Wallet;
import ra.repository.TransactionHistoryRepository;
import ra.repository.WalletRepository;
import ra.service.WalletService;

import java.math.BigDecimal;

@Service
public class WalletServiceImpl implements WalletService {
    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transferMoney(Long fromWalletId, Long toWalletId, Double amount) {
        Wallet wallet = walletRepository.findById(fromWalletId).get();
        wallet.setBalance(wallet.getBalance() - amount);
        walletRepository.save(wallet);

        if (true){
            throw new RuntimeException("Có lỗi rồi bạn êiiiii !");
        }

        Wallet wallet2 = walletRepository.findById(toWalletId).get();
        wallet2.setBalance(wallet2.getBalance() + amount);
        walletRepository.save(wallet2);

    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("Ghi log : " + message);
    }
}
