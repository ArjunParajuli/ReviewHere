package com.JavaProject.ReviewsApp.Service;

import com.JavaProject.ReviewsApp.Model.Company;
import com.JavaProject.ReviewsApp.Repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {
    private final CompanyRepository companyRepo;

    public CompanyService(CompanyRepository companyRepo) {
        this.companyRepo = companyRepo;
    }

    public Company createCompany(Company company) {
        return companyRepo.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepo.findAll();
    }

    public Company getCompanyByName(String name) {
        return companyRepo.findByName(name).orElse(null);
    }
}
