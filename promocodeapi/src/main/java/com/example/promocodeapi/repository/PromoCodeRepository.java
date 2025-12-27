package com.example.promocodeapi.repository;

import com.example.promocodeapi.dto.PromoCodeDTO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PromoCodeRepository {

    private final List<PromoCodeDTO> promoCodeList = new ArrayList<>();

    public List<PromoCodeDTO> findAll() {
        return promoCodeList;
    }

    public Optional<PromoCodeDTO> findById(String id) {
        return promoCodeList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public void saveAll(List<PromoCodeDTO> list) {
        promoCodeList.clear(); // replace old data
        promoCodeList.addAll(list);
    }

    public void save(PromoCodeDTO promoCode) {
        promoCodeList.add(promoCode);
    }
}
