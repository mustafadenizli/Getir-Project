Getir Test Automation Project

## 📌 Genel Bakış
Bu proje, [getir.com](https://getir.com) sitesi için hazırlanmış **Java + Selenium WebDriver + TestNG** tabanlı UI test otomasyon framework’üdür.  
Framework, **Page Object Model (POM)** mimarisiyle geliştirilmiştir.

### Otomatikleştirilen Senaryo:
1. **Fit&Form** kategorisine git.
2. Sepetin boş olduğunu doğrula.
3. **Granola** alt kategorisine git.
4. En düşük fiyatlı ürünlerden birinin detay sayfasına gir.
5. Kategori sayfasındaki fiyat ile ürün detay sayfasındaki fiyatın aynı olduğunu doğrula.
6. Sayfa geçişlerinin doğru yapıldığını kontrol et.
7. Test adımlarından biri başarısız olduğunda ekran görüntüsü al ve kaydet.
8. Testleri **Chrome** veya **Firefox** üzerinde çalıştır (tarayıcı seçimi `config.properties` üzerinden yapılır).  

### Projeyi çalıştırmak için -> 
1. proje klonlanır -> git clone ...
2. bağımlılıklar indirilir -> mvn clean install
3. testi çalıştırma -> mvn clean test