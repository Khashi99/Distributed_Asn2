# Fruit Total Price Service

Authors: Hamid Amir Erfani 40099653
         Khashayar Zardoui 40052568

This microservice calls the Fruit Month Service to fetch the unit price of a fruit in a given month, then multiplies it by a quantity and returns the total price.

## Port

– `server.port=8100` (configured in `src/main/resources/application.properties`)

## Build & Run

cd fruit-total-price-service
mvn clean package
java -jar target/fruit-total-price-service-0.0.1-SNAPSHOT.jar

Endpoint
GET /fruit-total-price/fruit/{fruit}/month/{month}/quantity/{qty}
Path Variables

fruit — name of the fruit (case‐insensitive), e.g. banana, apple

month — three‐letter month abbreviation (case‐insensitive), e.g. jan, feb, …, dec

qty — numeric quantity (e.g. 10, 2.5)

Example Request

curl (.exe in Windows) -v http://localhost:8100/fruit-total-price/fruit/banana/month/jul/quantity/10

Example Json Response
{
  "id": 10001,
  "fruit": "banana",
  "month": "JUL",
  "fmp": 8.83,
  "quantity": 10,
  "totalPrice": 88.30,
  "environment": 8100
}

Files
src/main/java/.../controller/FruitTotalPriceController.java

src/main/java/.../dto/FruitTotalPriceResponse.java

src/main/java/.../dto/FruitPriceResponse.java

src/main/java/.../FruitTotalServiceApplication

src/main/resources/application.properties

pom.xml

README.txt

Dependencies

Spring Web (spring-boot-starter-web)

Spring Web Actuator

Spring Boot Test (spring-boot-starter-test)


