package com.inapmalang.inapmalang_backend.service.impl;

import com.inapmalang.inapmalang_backend.dto.SewaRequestDTO;
import com.inapmalang.inapmalang_backend.dto.SewaResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Sewa;
import com.inapmalang.inapmalang_backend.entity.User;
import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
import com.inapmalang.inapmalang_backend.mapper.SewaMapper;
import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
import com.inapmalang.inapmalang_backend.repository.SewaRepository;
import com.inapmalang.inapmalang_backend.repository.UserRepository;
import com.inapmalang.inapmalang_backend.service.SewaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SewaServiceImpl implements SewaService {

    private final SewaRepository sewaRepository;
    private final PenginapanRepository penginapanRepository;
    private final UserRepository userRepository;
    private final SewaMapper mapper;

    public SewaServiceImpl(SewaRepository sewaRepository,
                           PenginapanRepository penginapanRepository,
                           UserRepository userRepository,
                           SewaMapper mapper) {
        this.sewaRepository = sewaRepository;
        this.penginapanRepository = penginapanRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Override
    public SewaResponseDTO ajukanSewa(SewaRequestDTO requestDTO, Long customerId) {
        Penginapan penginapan = penginapanRepository.findById(requestDTO.getPenginapanId())
                .orElseThrow(() -> new ResourceNotFoundException("Penginapan tidak ditemukan"));

        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer tidak ditemukan"));

        Sewa sewa = new Sewa();
        sewa.setPenginapan(penginapan);
        sewa.setCustomer(customer);
        sewa.setTanggalMulai(requestDTO.getTanggalMulai());
        sewa.setTanggalSelesai(requestDTO.getTanggalSelesai());
        sewa.setCatatan(requestDTO.getCatatan());

        // ✅ GUNAKAN ENUM DARI CLASS SEWA
        Sewa.StatusSewa status = Sewa.StatusSewa.valueOf(requestDTO.getStatus().toUpperCase());
        sewa.setStatus(status);

        return mapper.toResponseDTO(sewaRepository.save(sewa));
    }

    @Override
    public List<SewaResponseDTO> getRiwayatSewa(Long customerId) {
        return sewaRepository.findByCustomerId(customerId).stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}