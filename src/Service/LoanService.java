package Service;

import Model.Loan;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import Exception.LoanNotFoundException;
import Exception.LoanAlreadyExistException;

public class LoanService {
    private List<Loan> loans = new ArrayList<Loan>();
    public void addLoan(Loan loan) {
        if (!loans.contains(loan)) {
            loans.add(loan);
        }
        throw new LoanAlreadyExistException("Loan already exists");
    }
    public void removeLoan(Loan loan) {
        if (loans.contains(loan)) {
            loans.remove(loan);
            throw new LoanNotFoundException("Loan not found");
        }
    }
    public List<Loan> getLoans() {
        if (!loans.isEmpty()) {
            return loans;
        }
        throw new LoanNotFoundException("Loan not found");
    }
    public List<Loan> LoansByDeadLine(LocalDate deadline) {
        loans.sort(Comparator.comparing(Loan::getLoanDate));
        return loans;
    }
    public Loan findByID(Integer id) {
        for (Loan loan : loans) {
            if (loan.getId()==id){
                return loan;
            }
        }
        throw new LoanNotFoundException("Loan not found");
    }
}
