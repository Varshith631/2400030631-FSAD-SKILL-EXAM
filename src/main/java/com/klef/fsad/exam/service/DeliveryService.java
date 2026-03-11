package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;

public interface DeliveryService {
    String addDelivery(Delivery delivery);
    String deleteDelivery(Long deliveryId);
}