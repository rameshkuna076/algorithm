package generic_utilities;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Flip {

    // Updated Excel Path and Sheet Name
    private static final String EXCEL_PATH = "C:\\Users\\rames\\Downloads\\Untitled spreadsheet.xlsx";
    private static final String SHEET_NAME = "Sheet1";
    private static final String TARGET_URL =
            "https://www.flipkart.com/search?q=samsung+5g+mobile&sid=tyy%2C4io&p%5B%5D=facets.ram%255B%255D%3D6%2BGB";

    public static void main(String[] args) throws IOException, InterruptedException {
        // 1. Ensure the Excel file and Sheet1 exist before opening with FileInputStream
        initializeExcelIfMissing(EXCEL_PATH, SHEET_NAME);

        // 2. Open Excel using FileInputStream (fis)
        FileInputStream fis = new FileInputStream(EXCEL_PATH);
        Workbook workbook = new XSSFWorkbook(fis);

        // Get Sheet1 (or create it if the existing workbook didn't have Sheet1)
        Sheet sheet = workbook.getSheet(SHEET_NAME);
        if (sheet == null) {
            sheet = workbook.createSheet(SHEET_NAME);
        }

        // Header styling
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        // Write Header Row using setCellValue if Sheet1 is empty
        if (sheet.getLastRowNum() == 0 && sheet.getRow(0) == null) {
            String[] headers = {
                "Model Title", "Color", "Rating", "Ratings & Reviews",
                "RAM / ROM / Expandable", "Display", "Camera",
                "Battery", "Processor", "Selling Price", "MRP", "Discount", "Offers"
            };
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
        }

        // 3. Configure Stealth ChromeDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Start writing on the next available row (or row 1 if headers were just added)
        int currentRowIdx = (sheet.getLastRowNum() == 0 && sheet.getRow(0) != null) ? 1 : sheet.getLastRowNum() + 1;

        try {
            driver.get(TARGET_URL);

            // Dismiss login modal if shown
            try {
                WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(4))
                        .until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//span[@role='button' and text()='✕'] | //button[contains(text(),'✕')]")));
                closeBtn.click();
            } catch (TimeoutException ignored) {}

            int maxPages = 8;
            for (int page = 1; page <= maxPages; page++) {
                System.out.println("Scraping Page " + page + " of " + maxPages + "...");

                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@data-id]")));

                // Scroll to trigger lazy loading
                js.executeScript("window.scrollTo(0, document.body.scrollHeight * 0.5);");
                Thread.sleep(1000);
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(1200);

                List<WebElement> productCards = driver.findElements(By.xpath("//div[@data-id]"));

                for (WebElement card : productCards) {
                    String rawText = card.getText().trim();
                    if (rawText.isEmpty() || !rawText.contains("Samsung")) continue;

                    String[] lines = rawText.split("\\r?\\n");

                    String title = "N/A", color = "N/A", rating = "N/A", reviews = "N/A";
                    String memory = "N/A", display = "N/A", camera = "N/A", battery = "N/A", processor = "N/A";
                    String sellingPrice = "N/A", mrp = "N/A", discount = "0%", offers = "";

                    for (String line : lines) {
                        line = line.trim();
                        if (line.contains("Samsung") && !line.contains("Add to Compare") && title.equals("N/A")) {
                            title = line;
                            Matcher m = Pattern.compile("\\(([^,]+),").matcher(title);
                            if (m.find()) color = m.group(1).trim();
                        } else if (line.matches("^\\d\\.\\d$")) {
                            rating = line;
                        } else if (line.contains("Ratings") && line.contains("Reviews")) {
                            reviews = line;
                        } else if (line.contains("RAM") && line.contains("ROM")) {
                            memory = line;
                        } else if (line.contains("Display")) {
                            display = line;
                        } else if (line.contains("Camera") || line.contains("MP")) {
                            camera = line;
                        } else if (line.contains("mAh")) {
                            battery = line;
                        } else if (line.contains("Processor")) {
                            processor = line;
                        } else if (line.matches(".*%\\s*off.*")) {
                            discount = line;
                        } else if (line.contains("Exchange") || line.contains("Bank Offer") || line.contains("Super Deals")) {
                            offers += (offers.isEmpty() ? "" : "; ") + line;
                        }
                    }

                    // Extract Prices using Regex
                    Matcher priceMatcher = Pattern.compile("₹[\\d,]+").matcher(rawText);
                    if (priceMatcher.find()) sellingPrice = priceMatcher.group();
                    if (priceMatcher.find()) mrp = priceMatcher.group();

                    // 4. Create row in Sheet1 and populate cells using setCellValue()
                    Row row = sheet.createRow(currentRowIdx++);
                    row.createCell(0).setCellValue(title);
                    row.createCell(1).setCellValue(color);
                    row.createCell(2).setCellValue(rating);
                    row.createCell(3).setCellValue(reviews);
                    row.createCell(4).setCellValue(memory);
                    row.createCell(5).setCellValue(display);
                    row.createCell(6).setCellValue(camera);
                    row.createCell(7).setCellValue(battery);
                    row.createCell(8).setCellValue(processor);
                    row.createCell(9).setCellValue(sellingPrice);
                    row.createCell(10).setCellValue(mrp);
                    row.createCell(11).setCellValue(discount);
                    row.createCell(12).setCellValue(offers.isEmpty() ? "N/A" : offers);
                }

                // Click Next Page
                if (page < maxPages) {
                    try {
                        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//a//span[text()='Next']/parent::a")));
                        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", nextBtn);
                        Thread.sleep(800);
                        nextBtn.click();
                        Thread.sleep(2500);
                    } catch (TimeoutException e) {
                        System.out.println("No more pages available.");
                        break;
                    }
                }
            }

            // Auto-size all columns in Sheet1
            for (int i = 0; i < 13; i++) {
                sheet.autoSizeColumn(i);
            }

        } finally {
            // Close FileInputStream (fis) before writing output
            fis.close();

            // Write updated workbook to C:\Users\rames\Downloads\Untitled spreadsheet.xlsx
            try (FileOutputStream fos = new FileOutputStream(EXCEL_PATH)) {
                workbook.write(fos);
            }
            workbook.close();
            driver.quit();
            System.out.println("Data successfully written to " + EXCEL_PATH + " (" + SHEET_NAME + ")");
        }
    }

    private static void initializeExcelIfMissing(String path, String sheetName) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try (Workbook wb = new XSSFWorkbook(); FileOutputStream fos = new FileOutputStream(file)) {
                wb.createSheet(sheetName);
                wb.write(fos);
            }
        }
    }
}