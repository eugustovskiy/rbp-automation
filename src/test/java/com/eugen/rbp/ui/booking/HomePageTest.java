package com.eugen.rbp.ui.booking;

import com.eugen.rbp.base.BaseUiTest;
import com.eugen.rbp.config.ConfigManager;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseUiTest {

    @Test(description = "Проверка открытия главной страницы приложения")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Тест проверяет, что главная страница успешно загружается и имеет корректный заголовок")
    public void testHomePageOpen() {
        // Открываем URL из конфигурации
        String url = ConfigManager.getBookingUrl();
        driver.get(url);

        // Проверяем заголовок страницы (можно скорректировать под реальный заголовок сайта)
        String title = driver.getTitle();
        System.out.println("Page Title is: " + title);
        
        Assert.assertNotNull(title, "Заголовок страницы не должен быть null!");
        // Проверим, что страница вообще отрендерилась
        Assert.assertTrue(driver.getPageSource().length() > 0, "Страница пустая!");
    }

    @Test(description = "Проверка заведомо падающего сценария")
    @Severity(SeverityLevel.NORMAL)
    @Description("Тест заведомо падает для проверки отчетности и визуализации неудач")
    public void testAlwaysFailingScenario() {
        // Заведомо ложное утверждение - тест всегда падает
        Assert.assertEquals("actual", "expected",
            "Этот тест заведомо падает. Ожидаемый результат: expected, Фактический: actual");
    }
}
