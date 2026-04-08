package org.bhupendra.year26.fromAI.bnpl.repository;

import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;
import org.bhupendra.year26.fromAI.bnpl.model.Installment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InstallmentRepository {
    private final Map<String, Installment> installments = new ConcurrentHashMap<>();

    public void save(Installment installment) {
        installments.put(installment.getInstallmentId(), installment);
    }

    public Installment getById(String installmentId) {
        return installments.get(installmentId);
    }

    public List<Installment> getByOrderId(String orderId) {
        return installments.values().stream()
                .filter(i -> i.getOrderId().equals(orderId))
                .sorted((a, b) -> Integer.compare(a.getInstallmentNumber(), b.getInstallmentNumber()))
                .toList();
    }

    public List<Installment> getPendingByUserId(String userId, OrderRepository orderRepository) {
        List<BNPLOrder> userOrders = orderRepository.getByUserId(userId);
        List<Installment> pending = new ArrayList<>();
        for (BNPLOrder order : userOrders) {
            for (Installment inst : getByOrderId(order.getOrderId())) {
                if (inst.isPending()) {
                    pending.add(inst);
                }
            }
        }
        return pending;
    }
}
