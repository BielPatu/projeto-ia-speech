package patu.budgeting.application;

import patu.budgeting.application.input.PersistTransactionInput;
import patu.budgeting.application.output.TransactionOutput;
import patu.budgeting.domain.Transaction;
import patu.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        validate(input);

        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));

        return TransactionOutput.from(transaction);
    }

    private void validate(PersistTransactionInput input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }

        if (input.description() == null || input.description().isBlank()) {
            throw new IllegalArgumentException("description cannot be blank");
        }

        if (input.amount() <= 0) {
            throw new IllegalArgumentException("amount must be greater than zero");
        }

        if (input.category() == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
    }
}
