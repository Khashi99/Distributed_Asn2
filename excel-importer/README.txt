# Fruit Month Service:excelimporter   

Authors:Hamid Amir Erfani 40099653
        Khashayar Zardoui 40052568

This service imports prices from `fruits.xlsx` into an in-memory H2 database on startup and exposes a REST endpoint to fetch the price of a given fruit in a given month.

##  Port

– `server.port=8000` (configured in `src/main/resources/application.properties`)

##  Build & Run

```bash
cd fruit-month-service
mvn clean package
java -jar target/fruit-month-service-0.0.1-SNAPSHOT.jar

Endpoint
GET /fruit-month-price/fruit/{fruit}/month/{month}
Path Variables

fruit — name of the fruit (case‐insensitive), e.g. banana, apple

month — three‐letter month abbreviation (case‐insensitive), e.g. jan, feb, …, dec

Example of the request:
curl(.exe in windows without .exe in Linux)) -v http://localhost:8000/fruit-month-price/fruit/banana/month/jul

Example of the json response in the console or on the web-browser:
{
  "id": 10001,
  "fruit": "banana",
  "month": "JUL",
  "fmp": 8.83,
  "environment": 8000
}

Files:

src/main/java/...model/FruitPrice.java

src/main/java/...repository/FruitPriceRepository.java

src/main/java/...controller/FruitPriceController.java

src/main/java/...model/MonthAbbrevConverter.java

src/main/java/...service/ExcelToJpaImporter.java

src/main/java/...dto/FruitPriceResponse.java

src/main/java/.../ExcelImporterApplication.java

src/main/resources/fruits.xlsx

src/main/resources/application.properties

pom.xml


