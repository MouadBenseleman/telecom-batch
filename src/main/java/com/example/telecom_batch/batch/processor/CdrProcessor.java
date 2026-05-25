package com.example.telecom_batch.batch.processor;

import com.example.telecom_batch.entity.TelecomCall;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class CdrProcessor implements ItemProcessor<TelecomCall, TelecomCall> {

    @Override
    public TelecomCall process(TelecomCall item) {

        if (item.getDuration() == null || item.getDuration() <= 0) {
            return null; // skip
        }

        if (item.getDuration() > 300) {
            item.setType("LONG_CALL");
        }

        item.setCost(calculateCost(item));

        return item;
    }

    private double calculateCost(TelecomCall call) {

        if ("INTERNATIONAL".equals(call.getType())) {
            return call.getDuration() * 1.45;
        } else if ("LOCAL".equals(call.getType())){
            return call.getDuration() * 1.05;
        } else {
            return call.getDuration() * 0.88;
        }
    }
}
