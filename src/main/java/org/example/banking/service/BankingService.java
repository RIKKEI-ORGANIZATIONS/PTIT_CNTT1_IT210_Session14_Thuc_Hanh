package org.example.banking.service;

import jakarta.transaction.Transactional;
import org.example.banking.entity.Account;
import org.example.banking.entity.TransactionLog;
import org.example.banking.repository.AccountRepository;
import org.example.banking.repository.TransactionLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BankingService {

    private final AccountRepository accountRepository;

    private final TransactionLogRepository logRepository;

    public BankingService(AccountRepository accountRepository,
                          TransactionLogRepository logRepository) {

        this.accountRepository = accountRepository;
        this.logRepository = logRepository;
    }

    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }

    public List<TransactionLog> getAllLogs() {

        return logRepository.findAll();
    }

    public void transferMoney(Long fromId,
                              Long toId,
                              double amount) {

        try {

            Account fromAccount = accountRepository.findById(fromId);

            Account fromAccount2 = accountRepository.findById(fromId);

            System.out.println(fromAccount == fromAccount2);

            Account toAccount = accountRepository.findById(toId);

            if (fromAccount == null || toAccount == null) {
                throw new RuntimeException("Account does not exist");
            }

            if (fromAccount.getBalance() < amount) {
                throw new RuntimeException("Insufficient balance");
            }

            // TRỪ TIỀN
            fromAccount.setBalance(
                    fromAccount.getBalance() - amount
            );

            accountRepository.update(fromAccount);

            // GIẢ LẬP LỖI
//            if (true) {
//                throw new RuntimeException("Transfer failed");
//            }

            // CỘNG TIỀN
            toAccount.setBalance(
                    toAccount.getBalance() + amount
            );

            accountRepository.update(toAccount);

            // SAVE LOG
            TransactionLog log = new TransactionLog();

            log.setFromAccountId(fromId);
            log.setToAccountId(toId);
            log.setAmount(amount);
            log.setStatus("SUCCESS");
            log.setCreatedAt(LocalDateTime.now());

            logRepository.saveLog(log);

            System.out.println("TRANSFER SUCCESS");

        } catch (Exception e) {

            System.out.println("ROLLBACK SUCCESS");

            throw new RuntimeException(e.getMessage());
        }
    }
}