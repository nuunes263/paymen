package ursichDev.payments_api.services;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ursichDev.payments_api.dto.PaymentsRequestDTO;
import ursichDev.payments_api.mapper.PaymentsMapper;
import ursichDev.payments_api.model.Payments;
import ursichDev.payments_api.repository.PaymentsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentsService {

    private final PaymentsRepository paymentsRepository;
    private final PaymentsMapper paymentsMapper;

    public List<Payments> findAll() {
        return paymentsRepository.findAll();
    }

    @Cacheable("payments")
    public Payments findById(Long id) {
        return getOrThrow(id);
    }

    public Payments createPayments(PaymentsRequestDTO input) {
        return paymentsRepository.save(paymentsMapper.toEntity(input));
    }

    @CachePut(value = "payments", key = "#id")
    public Payments updatePayments(Long id, PaymentsRequestDTO input) {
        var payment = getOrThrow(id);

        paymentsMapper.updateEntityFromDto(input, payment);

        return paymentsRepository.save(payment);
    }

    @CacheEvict(value = "payments", key = "#id")
    public void deletePayments(Long id) {
        if (!paymentsRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Pagamento nao encontrado: " + id);
        }

        paymentsRepository.deleteById(id);
    }

    private Payments getOrThrow(Long id) {
        return paymentsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pagamento nao encontrado: " + id));
    }
}
