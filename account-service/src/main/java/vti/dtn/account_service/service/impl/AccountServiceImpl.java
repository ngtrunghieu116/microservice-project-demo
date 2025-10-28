package vti.dtn.account_service.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vti.dtn.account_service.dto.AccountDTO;
import vti.dtn.account_service.entity.AccountEntity;
import vti.dtn.account_service.repository.AccountRepository;
import vti.dtn.account_service.service.AccountService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public List<AccountDTO> getListAccounts() {
        log.info("receiving all acc from DB");
        List<AccountEntity> accountEntities = accountRepository.findAll();
        return accountEntities.stream().map(accountEntity -> new AccountDTO(
              accountEntity.getId(),
              accountEntity.getUsername(),
              accountEntity.getFirstName(),
              accountEntity.getLastName())).toList();
    }

}
