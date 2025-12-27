package com.example.promocodeapi.controller;

import com.example.promocodeapi.dto.PromoCodeDTO;
import com.example.promocodeapi.service.PromoCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/promocode")
@RequiredArgsConstructor
public class PromoCodeController {

    private final PromoCodeService promoCodeService;

    @PostMapping
    public String addPromoCodes(@RequestBody List<PromoCodeDTO> promoCodeList) {
        promoCodeService.savePromoCodes(promoCodeList);
        return "Promo codes saved successfully!";
    }

    @GetMapping
    public List<PromoCodeDTO> getAllPromoCodes() {
        return promoCodeService.getAllPromoCodes();
    }

    @GetMapping("/{id}")
    public PromoCodeDTO getPromoCodeById(@PathVariable String id) {
        return promoCodeService.getPromoCodeById(id);
    }
}
