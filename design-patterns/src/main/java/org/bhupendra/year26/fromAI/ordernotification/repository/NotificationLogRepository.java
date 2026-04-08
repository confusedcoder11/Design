package org.bhupendra.year26.fromAI.ordernotification.repository;

import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;
import org.bhupendra.year26.fromAI.ordernotification.model.NotificationLog;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class NotificationLogRepository {
    private final List<NotificationLog> logs = new CopyOnWriteArrayList<>();

    public void save(NotificationLog log) {
        logs.add(log);
    }

    public List<NotificationLog> findByOrderIdAndEventTypeAndStakeholderId(
            String orderId, OrderEventType orderEventType, String stakeholderId) {
        List<NotificationLog> result = new ArrayList<>();
        for (NotificationLog log : logs) {
            if (log.getOrderId().equals(orderId) 
                    && log.getOrderEventType().equals(orderEventType)
                    && log.getStakeholderId().equals(stakeholderId)) {
                result.add(log);
            }
        }
        return result;
    }

    public boolean hasNotification(String orderId, OrderEventType orderEventType, String stakeholderId) {
        for (NotificationLog log : logs) {
            if (log.getOrderId().equals(orderId) 
                    && log.getOrderEventType().equals(orderEventType)
                    && log.getStakeholderId().equals(stakeholderId)) {
                return true;
            }
        }
        return false;
    }
}
