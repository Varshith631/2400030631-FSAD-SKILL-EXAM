package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Override
    public String addDelivery(Delivery delivery) {
        if (delivery.getDeliveryId() == null) {
            return "Delivery ID must not be null!";
        }
        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            return "Delivery with ID " + delivery.getDeliveryId() + " already exists.";
        }
        deliveryRepository.save(delivery);
        return "Delivery Added Successfully with ID: " + delivery.getDeliveryId();
    }

    @Override
    public String deleteDelivery(Long deliveryId) {
        Optional<Delivery> delivery = deliveryRepository.findById(deliveryId);
        if (delivery.isPresent()) {
            deliveryRepository.deleteById(deliveryId);
            return "Delivery with ID " + deliveryId + " deleted successfully.";
        } else {
            return "Delivery with ID " + deliveryId + " not found.";
        }
    }
}