package patu.budgeting;

import org.junit.jupiter.api.Test;
import patu.budgeting.application.PersistTransactionUseCase;
import patu.budgeting.application.input.PersistTransactionInput;
import patu.budgeting.domain.Category;
import patu.budgeting.domain.Transaction;
import patu.budgeting.domain.TransactionRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersistTransactionUseCaseTest {

    @Test
    void shouldRejectBlankDescriptionBeforeSaving() {
        TransactionRepository repository = new TransactionRepository() {
            @Override
            public Transaction save(Transaction transaction) {
                throw new AssertionError("Repository should not be called for invalid input");
            }

            @Override
            public List<Transaction> findAllByCategory(Category category) {
                return List.of();
            }
        };

        PersistTransactionUseCase useCase = new PersistTransactionUseCase(repository);
        var input = new PersistTransactionInput("   ", 1500L, Category.GROCERIES);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(input));

        assertTrue(exception.getMessage().contains("description"));
    }
}
