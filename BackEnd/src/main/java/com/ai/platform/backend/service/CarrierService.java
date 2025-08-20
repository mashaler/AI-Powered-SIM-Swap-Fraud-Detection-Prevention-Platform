package com.ai.platform.backend.service;

import com.ai.platform.backend.model.CarrierData;

public interface CarrierService {
    CarrierData getCarrierData(String phoneNumber);
    boolean checkRecentSimSwap(String phoneNumber);
}