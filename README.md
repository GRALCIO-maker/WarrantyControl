# WarrantyControl

## 1. Opis projektu

WarrantyControl to aplikacja służąca do zarządzania gwarancjami zakupionych urządzeń elektronicznych.

Użytkownik może:
- dodawać zakupione urządzenia,
- zapisywać nazwę sklepu i datę zakupu,
- określać okres gwarancji,
- sprawdzać daty zakończenia gwarancji,
- edytować i usuwać urządzenia,
- przeglądać informacje o aktywnych i wygasłych gwarancjach,
- konfigurować przypomnienia o kończącej się gwarancji.

## 2. Technologie

### Aplikacja mobilna
- Android
- Kotlin
- Android Studio
- Gradle

### Backend
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Springdoc OpenAPI / Swagger

## 3. Struktura projektu

- `app/` – aplikacja mobilna Android
- `gradle/` – konfiguracja Gradle
- `backend/` – backend REST API
- `docs/` – dokumentacja OpenAPI

## 4. Uruchomienie backendu

### Wymagania
- Java 21
- PostgreSQL
- Maven (lub dołączony Maven Wrapper)

### Konfiguracja bazy danych

Należy utworzyć bazę danych PostgreSQL o nazwie:

`warrantycontrol`

Backend domyślnie korzysta z:
- adresu: `jdbc:postgresql://localhost:5432/warrantycontrol`
- użytkownika: `postgres`

Hasło należy przekazać przez zmienną środowiskową `DB_PASSWORD`.

Opcjonalnie można ustawić:
- `DB_URL`
- `DB_USERNAME`

### Uruchomienie

W katalogu `backend` wykonaj:

```bash
./mvnw spring-boot:run
```

W systemie Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend uruchamia się domyślnie na porcie `8080`.

## 5. Dokumentacja API

Po uruchomieniu backendu dokumentacja Swagger UI jest dostępna pod adresem:

`http://localhost:8080/swagger-ui/index.html`

Dokument OpenAPI w formacie JSON:

`http://localhost:8080/v3/api-docs`

Wersja zapisana w repozytorium znajduje się w:

`docs/openapi.json`

## 6. Dostępne endpointy REST API

| Metoda | Endpoint | Opis |
|---|---|---|
| GET | `/api/health` | Sprawdzenie działania API |
| GET | `/api/devices` | Pobranie wszystkich urządzeń |
| GET | `/api/devices/{id}` | Pobranie urządzenia po ID |
| POST | `/api/devices` | Dodanie urządzenia |
| PUT | `/api/devices/{id}` | Aktualizacja urządzenia |
| DELETE | `/api/devices/{id}` | Usunięcie urządzenia |
| GET | `/api/devices/search?name={name}` | Wyszukiwanie urządzeń po nazwie |

## 7. Testowanie

Testy automatyczne backendu można uruchomić poleceniem:

```powershell
.\mvnw.cmd test
```

API można również testować za pomocą Swagger UI.

## 8. Repozytorium

GitHub: https://github.com/GRALCIO-maker/WarrantyControl
