package ra.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.model.entity.TransactionHistory;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWalletId(Long wallet_id  , Pageable pageable);
    @Query("select t from TransactionHistory t where t.payPrice > :minAmount")
    List<TransactionHistory> findLargeTransactions(@Param("minAmount") Double minAmount);
}
