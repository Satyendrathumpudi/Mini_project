package com.excelr.service;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.excelr.entity.CitizenPlan;
import com.excelr.repository.CitizenPlanRepo;
import com.excelr.request.SearchRequest;
import com.excelr.util.EmailUtil;
import com.excelr.util.ExcelGenerator;
import com.excelr.util.PdfGenerator;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private CitizenPlanRepo planRepo;

    @Autowired
    private ExcelGenerator excelGenerator;

    @Autowired
    private PdfGenerator pdfGenerator;

    @Autowired
    private EmailUtil emailUtil;

    @Override
    public List<String> getPlanNames() {
        return planRepo.getPlanNames();
    }

    @Override
    public List<String> getPlanStatus() {
        return planRepo.getPlanStatus();
    }

    @Override
    public List<CitizenPlan> search(SearchRequest request) {

        CitizenPlan entity = new CitizenPlan();

        if (request.getPlanName() != null && !request.getPlanName().isEmpty()) {
            entity.setPlanName(request.getPlanName());
        }

        if (request.getPlanStatus() != null && !request.getPlanStatus().isEmpty()) {
            entity.setPlanStatus(request.getPlanStatus());
        }

        if (request.getGender() != null && !request.getGender().isEmpty()) {
            entity.setGender(request.getGender());
        }

        if (request.getStartDate() != null) {
            entity.setPlanStartDate(request.getStartDate());
        }

        if (request.getEndDate() != null) {
            entity.setPlanEndDate(request.getEndDate());
        }

        return planRepo.findAll(Example.of(entity));
    }

    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        File file = new File("Plans.xls");

        List<CitizenPlan> plans = planRepo.findAll();
        excelGenerator.generate(response, plans, file);

        String subject = "Citizen Plan Report (Excel)";
        String body = "<h2>Please find the attached Excel report</h2>";
        String to = "bhavadeeshkondeti34@gmail.com";

        emailUtil.sendEmail(subject, body, to, file);

        file.delete();
    }

    @Override
    public void exportPdf(HttpServletResponse response) throws Exception {

        File file = new File("Plans.pdf");

        List<CitizenPlan> plans = planRepo.findAll();
        pdfGenerator.generate(response, plans, file);

        String subject = "Citizen Plan Report (PDF)";
        String body = "<h2>Please find the attached PDF report</h2>";
        String to = "bhavadeeshkondeti34@gmail.com";

        emailUtil.sendEmail(subject, body, to, file);

        file.delete();
    }
}
