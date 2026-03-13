package org.example.ss12.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ss12.dto.request.ImportExportRequest;
import org.example.ss12.dto.request.SupplyCreateRequest;
import org.example.ss12.entity.Supply;
import org.example.ss12.entity.Transaction;
import org.example.ss12.repository.SupplyRepository;
import org.example.ss12.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyServiceImpl implements SupplyService {

    private final SupplyRepository supplyRepository;
    private final TransactionRepository transactionRepository;

    // 1️⃣ Thêm vật tư
    @Override
    public Supply createSupply(SupplyCreateRequest request) {

        if (request.getName() == null || request.getName().isBlank()) {
            log.error("Tên vật tư bị trống");
            throw new RuntimeException("Tên vật tư không được để trống");
        }

        Supply supply = Supply.builder()
                .name(request.getName())
                .specification(request.getSpecification())
                .provider(request.getProvider())
                .quantity(0)
                .isDeleted(false)
                .build();

        supplyRepository.save(supply);

        log.info("Đã tạo mới vật tư: {} với ID {}", supply.getName(), supply.getId());

        return supply;
    }

    // 2️⃣ Cập nhật vật tư
    @Override
    public Supply updateSupply(Long id, SupplyCreateRequest request) {

        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vật tư"));

        supply.setName(request.getName());
        supply.setSpecification(request.getSpecification());
        supply.setProvider(request.getProvider());

        supplyRepository.save(supply);

        log.info("Đã cập nhật vật tư ID {}", id);

        return supply;
    }

    // 3️⃣ Xóa mềm
    @Override
    public void deleteSupply(Long id) {

        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vật tư"));

        if (Boolean.TRUE.equals(supply.getIsDeleted())) {
            log.error("Vật tư {} đã bị xóa trước đó", id);
            throw new RuntimeException("Vật tư đã bị xóa");
        }

        supply.setIsDeleted(true);
        supplyRepository.save(supply);

        log.info("Đã xóa mềm vật tư ID {}", id);
    }

    // 4️⃣ Lấy danh sách vật tư
    @Override
    public List<Supply> getAll() {

        List<Supply> supplies = supplyRepository.findByIsDeletedFalse();

        log.debug("Số lượng vật tư tìm được: {}", supplies.size());

        return supplies;
    }

    // 5️⃣ Tìm kiếm theo tên
    @Override
    public List<Supply> searchByName(String name) {

        List<Supply> result = supplyRepository.findByNameContainingIgnoreCaseAndIsDeletedFalse(name);

        if (result.isEmpty()) {
            log.info("Không tìm thấy vật tư nào khớp với từ khóa: {}", name);
        }

        return result;
    }

    // 6️⃣ Nhập kho
    @Override
    public void importSupply(Long id, ImportExportRequest request) {

        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vật tư"));

        int oldQuantity = supply.getQuantity();

        supply.setQuantity(oldQuantity + request.getAmount());

        supplyRepository.save(supply);

        Transaction transaction = Transaction.builder()
                .supplyId(id)
                .type("IMPORT")
                .amount(request.getAmount())
                .build();

        transactionRepository.save(transaction);

        log.info("Nhập kho ID {}, số lượng +{}, tồn cũ {}", id, request.getAmount(), oldQuantity);
    }

    // 7️⃣ Xuất kho
    @Override
    public void exportSupply(Long id, ImportExportRequest request) {

        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vật tư"));

        int currentQuantity = supply.getQuantity();

        if (currentQuantity < request.getAmount()) {
            log.error("Thất bại khi xuất kho ID {}: Yêu cầu {}, hiện có {}",
                    id, request.getAmount(), currentQuantity);

            throw new RuntimeException("Số lượng tồn kho không đủ để xuất");
        }

        supply.setQuantity(currentQuantity - request.getAmount());

        supplyRepository.save(supply);

        Transaction transaction = Transaction.builder()
                .supplyId(id)
                .type("EXPORT")
                .amount(request.getAmount())
                .build();

        transactionRepository.save(transaction);

        log.info("Xuất kho ID {}, số lượng -{}", id, request.getAmount());
    }
}
