package docuvault;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

public class LaporanService {
    private static final String LOKASI_TEMPLATE = "/reports/laporan_dokumen.jrxml";
    private JasperPrint siapkan(List<Dokumen> data) throws JRException {
        InputStream in = getClass().getResourceAsStream(LOKASI_TEMPLATE);
        if (in == null) {
            throw new JRException("Template laporan tidak ditemukan: " + LOKASI_TEMPLATE);
        }
        JasperReport report = JasperCompileManager.compileReport(in);
        Map<String, Object> parameter = new HashMap<>();
        parameter.put("TANGGAL_CETAK", LocalDate.now().format(
                DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.forLanguageTag("id-ID"))));
        return JasperFillManager.fillReport(report, parameter, new JRBeanCollectionDataSource(data));
    }
    public void tampilkan(List<Dokumen> data) throws JRException {
        JasperViewer.viewReport(siapkan(data), false);
    }
}
