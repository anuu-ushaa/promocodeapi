package com.example.promocodeapi.service;

import com.example.promocodeapi.dto.PromoCodeDTO;
import java.util.List;

public interface PromoCodeService {
    List<PromoCodeDTO> getAllPromoCodes();
    PromoCodeDTO getPromoCodeById(String id);
    void savePromoCodes(List<PromoCodeDTO> list);
}
