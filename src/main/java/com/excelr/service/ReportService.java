package com.excelr.service;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.excelr.entity.CitizenPlan;
import com.excelr.request.SearchRequest;

public interface ReportService {

    List<String> getPlanNames();

    List<String> getPlanStatus();

    List<CitizenPlan> search(SearchRequest request);

    void exportExcel(HttpServletResponse response) throws Exception;

    void exportPdf(HttpServletResponse response) throws Exception;
}
