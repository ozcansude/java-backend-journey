
## 22–29 Temmuz 2026

- Java Collections Framework üzerinde çalıştım.
- ArrayList, LinkedList, HashSet ve HashMap kullanımını pekiştirdim.
- HashMap ile frekans hesaplama işlemleri yaptım.
- Collection yapıları arasındaki farkları tekrar ettim.

## 13 Ağustos 2026

- Custom Exception oluşturmayı çalıştım.
- Valid Parentheses problemini çözdüm.

## 8–12 Ekim 2026

- Repository ve Service katmanları arasındaki ilişkiyi pekiştirdim.
- Generics konusunu öğrendim.
- Generic Class ve Generic Method örnekleri yazdım.
- Multiple Type Parameters üzerinde çalıştım.
- Comparable kullanarak generic bir findMax metodu oluşturdum.

## 13–18 Ekim 2026

- Lambda Expressions ve Stream API üzerinde çalıştım.
- filter(), map() ve diğer Stream metotlarını uyguladım.
- Expense Tracker projesinde Stream API kullandım.
- JUnit ile Repository ve Service testleri yazdım.
- @BeforeEach ve assertion metotlarını pekiştirdim.
- Başarılı ve hatalı senaryolar için testler hazırladım.

## 19–23 Ekim 2026

- PostgreSQL üzerinde film veritabanı oluşturarak SQL pratiği yaptım.
- SQL sorguları ve JOIN işlemleri üzerinde çalıştım.
- DataGrip kullanımımı geliştirdim.

## 24–29 Ekim 2026

### Expense Tracker — JDBC

- PostgreSQL ile Java arasında JDBC bağlantısı kurdum.
- Connection, PreparedStatement ve ResultSet kullanımını öğrendim.
- executeQuery() ve executeUpdate() arasındaki farkı pekiştirdim.
- try-with-resources kullanımını uyguladım.
- SQL sorgularından dönen verileri Java nesnelerine dönüştürdüm.
- JDBC kullanarak CRUD işlemleri geliştirdim.
- In-memory Repository ve JDBC Repository arasındaki farkı anladım.
- Repository interface kullanımının Service katmanına sağladığı avantajları pekiştirdim.
- JDBC Repository için integration testler yazdım.

## 20–24 Kasım 2026

- JDBC bağlantı ayarlarını merkezi bir yapıya taşıdım.
- Environment Variable kullanımını pekiştirdim.
- Exception Handling yapısını düzenledim.
- Expense Tracker JDBC projesinin klasör yapısını ve dokümantasyonunu düzenledim.
- Contains Duplicate problemini brute force ve HashSet kullanarak çözdüm.
- Time Complexity konusunu tekrar ettim.

## 25–27 Kasım 2026

### Spring Boot Basics

Spring Boot öğrenmeye başladım.

- İlk Spring Boot projemi oluşturdum.
- Dependency Injection ve Constructor Injection üzerinde çalıştım.
- IoC Container ve Spring Bean kavramlarını öğrendim.
- Controller ve Service katmanları oluşturdum.
- REST API geliştirme üzerine çalıştım.
- @RestController, @Service ve @Repository anotasyonlarını pekiştirdim.
- @RequestParam ve @PathVariable arasındaki farkı öğrendim.
- First Non-Repeating Number problemini çözdüm.

## 3–5 Aralık 2026

### Task Management REST API

Spring Boot bilgimi geliştirmek için bir Task Management REST API mini projesi oluşturdum.

- Controller-Service-Repository mimarisini uyguladım.
- HashMap kullanarak In-memory Repository oluşturdum.
- CRUD endpoint'leri geliştirdim.
- RequestDTO ve ResponseDTO oluşturdum.
- Java Record kullanımını pekiştirdim.
- Entity-to-DTO mapping işlemleri yaptım.
- ResponseEntity ve HTTP Status Code kullanımını pekiştirdim.
- AtomicLong ile ID üretimi yaptım.
- @Configuration ve @Bean üzerinde çalıştım.
- Singleton Bean mantığını daha iyi anladım.

### Validation

- Jakarta Bean Validation kullandım.
- @Valid, @NotBlank ve @Size anotasyonlarını uyguladım.
- Request Validation ve Service Business Validation arasındaki farkı öğrendim.
- Custom validation mesajları oluşturdum.

### Global Exception Handling

Bu projede Global Exception Handling konusunu öğrendim.

- @RestControllerAdvice
- @ExceptionHandler
- MethodArgumentNotValidException
- Custom Exceptions
- ErrorResponseDTO

Exception'ların merkezi bir şekilde nasıl yakalandığını ve HTTP response'a nasıl dönüştürüldüğünü öğrendim.

ErrorResponseDTO kullanarak status code, error message ve timestamp içeren standart hata response'ları oluşturdum.

## 6 Aralık 2026

### Repository Testing

- JUnit kullanarak Repository testleri yazdım.
- CRUD işlemlerini test ettim.
- Duplicate ID ve Task Not Found senaryolarını test ettim.
- @BeforeEach kullanımını pekiştirdim.
- Task Status filtreleme özelliğini geliştirdim.

### Mockito & Service Testing

Bugün Mockito öğrenmeye başladım.

- @Mock
- @InjectMocks
- @ExtendWith(MockitoExtension.class)
- when()
- thenReturn()
- thenAnswer()
- verify()
- never()
- times()
- any()
- anyInt()

Gerçek Repository kullanmadan Service katmanını nasıl test edebileceğimi öğrendim.

Stubbing ve Verification arasındaki farkı anladım.

Bir metodun çağrıldığını doğrulamak ile verinin gerçekten kaydedildiğini test etmek arasındaki farkı öğrendim.

Hatalı bir Task gönderildiğinde Repository metodunun hiç çağrılmadığını verify() ve never() kullanarak test ettim.

## 7 Aralık 2026

### MockMvc & Controller Testing

Bugün MockMvc kullanarak Controller testleri yazmayı öğrendim.

- @WebMvcTest
- @MockitoBean
- @Autowired MockMvc
- perform()
- andExpect()
- status()
- jsonPath()
- contentType()
- content()

GET, POST, PUT ve DELETE isteklerini test ettim.

JSON request body gönderme ve JSON response içerisindeki alanları kontrol etme üzerine çalıştım.

Mockito'da eq() metodunu ve birden fazla argument matcher'ın birlikte nasıl kullanıldığını öğrendim.

Controller testlerinde gerçek Service katmanının çalışmadığını ve her test katmanının farklı sorumlulukları olduğunu daha iyi anladım.

### Task Management REST API — Final Improvements

- ResponseDTO içerisindeki gereksiz validation anotasyonlarını kaldırdım.
- Custom Exception constructor'ında super() kullanımını düzelttim.
- Service katmanındaki title validation kontrolünü düzenledim.
- Controller test verilerini gerçek uygulama davranışıyla uyumlu hale getirdim.
- Proje için İngilizce README hazırladım.

Bu mini projede daha önce öğrendiğim Spring Boot, REST API, DTO, Dependency Injection ve JUnit konularını pekiştirdim.

Mockito, MockMvc ve Global Exception Handling konularını yeni öğrendim.

Testleri bütün senaryoları kapsamak yerine yeni test teknolojilerini öğrenmek ve pratik yapmak amacıyla yazdım.

## Next Learning Goals

- Spring Data JPA
- Hibernate
- ORM
- Entity Mapping
- PostgreSQL Integration
- Entity Relationships
- Transactions
- Integration Testing
