package com.example.promocodeapi.service;

import com.example.promocodeapi.dto.PromoCodeDTO;
import com.example.promocodeapi.repository.PromoCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PromoCodeServiceImpl implements PromoCodeService {

    private final PromoCodeRepository promoCodeRepository;

    @Override
    public List<PromoCodeDTO> getAllPromoCodes() {
        return promoCodeRepository.findAll();
    }

    @Override
    public PromoCodeDTO getPromoCodeById(String id) {
        return promoCodeRepository.findById(id).orElse(null);
    }

    @Override
    public void savePromoCodes(List<PromoCodeDTO> list) {
        promoCodeRepository.saveAll(list);
    }
}
