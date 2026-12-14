package microservice.shared_data.services;

public abstract class BaseReportingService {

   public final BaseApachePOIReportingService apachePOIReportingService;
   public final BaseJasperReportingService jasperReportingService;
   public final BaseExcelTemplateReportingService excelTemplateReportingService;

   public BaseReportingService() {
      this.apachePOIReportingService = new BaseApachePOIReportingService();
      this.excelTemplateReportingService = new BaseExcelTemplateReportingService();
      this.jasperReportingService = new BaseJasperReportingService(this.getBaseTemplatePath());
   }

   protected abstract String getBaseTemplatePath();

}
