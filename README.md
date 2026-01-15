
# Projekt PAP

## Członkowie:
 - Bartosz Paszkiewicz
 - Cezary Jankowski
 - Przemysław Twarowski
 - Wiktor Trawiński

## Aplikacja:
Nasza aplikacja DUMBbell, to  narzędzie polepszające oraz ułatwiające trenowanie na siłowni. Jej głównym celem będzie odciążyć użytkownika z konieczności zapamiętywania swoich wyników z każdego treningu oraz umożliwić mu dzielenie się swoimi osiągnięciami ze znajomymi. Aplikacja będzie posiadała szeroką bazę ćwiczeń, która pozwoli na bardzo dokładne udokumentowanie swoich jednostek treningowych.

## Technologie wybrane do pracy nad projektem:
- Backend: Spring Boot
- Frontend: JavaScript (React), CSS
- Baza danych: MySQL

## Instrukcja instalacji
Pierwszym krokiem, który należy wykonać, jest sklonowanie repozytorium
projektu oraz utworzenie pliku o nazwie `.env` w głównym katalogu aplikacji. W katalogu backend jest przykładowy plik `.env.example`.
Plik ten odpowiada za konfigurację klucza szyfrującego tokeny JWT oraz innych
niezbędnych zmiennych środowiskowych, takich jak dane logowania do bazy danych, 
dane konfiguracyjne chmury w serwisie Cloudinary, a także klucz dostępu do API OpenAI.

```bash
git clone https://gitlab-stud.elka.pw.edu.pl/ptwarows/pap-project.git
cd pap-project
```

```#.env
# Database
DB_URL=jdbc:mysql://localhost:3306/dumbbell
DB_USERNAME=
DB_PASSWORD=

# Security & JWT
JWT_SECRET=
JWT_EXPIRATION=

# Cloudinary
CLOUDINARY_NAME=
CLOUDINARY_API_KEY=
CLOUDINARY_API_SECRET=

# OpenAI
OPENAI_API_KEY=
```

## Wymagania systemowe

- Java JDK 17+
- Apache Maven
- Node.js (npm)
- MySQL

## Instalacja zależności

Zależności backendowe pobierane są automatycznie przez Apache Maven na podstawie pliku `pom.xml`.

Zależności frontendowe instalowane są automatycznie przy użyciu menedżera pakietów npm na podstawie pliku `package.json`.

## Uruchomienie aplikacji
Backend oraz frontend powinny być uruchomione równocześnie w oddzielnych terminalach.

# Backend
```bash

cd backend
mvn spring-boot:run
```

# Frontend
```bash
Frontend

cd frontend
npm install  # zainstalowanie zależności
npm run dev
```



## Główne funkcjonalności na danych podstronach:

### HOME
- wiadomość powitalna
- data ostatniego treningu
- codzienna ciekawostka generowana przez OpenAI API
- przycisk dodawania nowego treningu
- rekordy w wyciskaniu, martwym ciągu i przysiadzie

### FRIENDS
- propozycje ludzi do obserwowania
- treningi obserwowanych użytkowników
- obserwowani użytkownicy
- podgląd profilów użytkowników

### WORKOUT
- historia treningów
- szablony oraz tworzenie szablonów
- zbiór ćwiczeń oraz filmów instruktażowych do nich

### STATISTICS
- Ilość wykonanych treningów
- rekordy
- łącznie podniesiony ciężar
- łączny czas treningów
- średni czas treningu
- data ostatniego treningu
- wiele możliwych osiągnięć(np. ukończenie 50 treningów, podniesienie łącznie 100 000 kg)

### PROFILE
- profilowe oraz możliwość zmiany profilowego
- zmiana hasła
- licznik obserwujących i obserwowanych
- bio i możliwość modyfikacji bio

### Cechy użytkownika
- nazwa
- mail
- hasło
- bio
- zdjęcie profilowe
- ilość obserwowanych i obserwujących

### Cechy treningu
- tytuł
- opis/notatka(niewidoczne dla innych)
- czas rozpoczęcia treningu
- długośc trwania treningu
- wykonane ćwiczenia
- wykonane serie ciężar x powtórzenia
- polubienia
- komentarze

### Daily Tip - ciekawostka od ai
Dzięki połączeniu z OpenAI API, na stronie głównej wyświetlana jest sekcja Daily Tip, która każdego dnia serwuje nową, motywującą ciekawostkę treningową. Funkcja ta pozwala użytkownikom poszerzać swoją wiedzę o fitnessie przy każdym logowaniu.