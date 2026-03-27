# JavaProjects
Projekty z przedmiotu Języki Programowania - III semestr

## 📋 Spis treści
- [Lab 2 - Przypisywanie uczestników konferencji](#lab2---przypisywanie-uczestników-konferencji)
- [Lab 3 - Dziennik decyzji](#lab3---dziennik-decyzji)
- [Lab 4 - Fitness Tracker](#lab4---fitness-tracker)
- [Lab 5 - Gra w życie (Conway's Game of Life)](#lab5---gra-w-życie-conways-game-of-life)
- [Lab 6 - Kółko i krzyżyk (Tic-Tac-Toe)](#lab6---kółko-i-krzyżyk-tic-tac-toe)

---

## Lab2 - Przypisywanie uczestników konferencji

### Opis
Program do automatycznego przypisywania uczestników konferencji do grup na podstawie ich posiadanych i poszukiwanych atrybutów. System wyznacza zgodność uczestników oraz znajduje najlepsze dopasowania.

### Funkcjonalności
- Wczytywanie danych uczestników z pliku
- Analiza posiadanych i poszukiwanych atrybutów
- Obliczanie współczynnika zgodności między uczestnikami
- Przypisywanie każdemu uczestnikowi 5 najlepiej dopasowanych osób
- Zapis wyników do pliku tekstowego

### Technologie
- Java (podstawowe I/O, kolekcje)
- Przetwarzanie plików tekstowych

### Uruchomienie
```bash
java -jar lab2.jar <ścieżka_do_pliku_danych>
```

---

## Lab3 - Dziennik decyzji

### Opis
Konsolowa aplikacja do zarządzania dziennikiem decyzji projektowych. Umożliwia śledzenie decyzji, ich kontekstu oraz osób odpowiedzialnych.

### Funkcjonalności
- Dodawanie nowych decyzji (data, komponent, osoba, waga, opis)
- Wyświetlanie wszystkich decyzji
- Wyszukiwanie decyzji według kryteriów
- Usuwanie bazy danych
- Trwałe przechowywanie danych w SQLite

### Technologie
- Java
- SQLite (JDBC)
- Architektura warstwowa (prezentacja, logika, komunikacja z bazą)

### Uruchomienie
```bash
java -jar lab3.jar
```

---

## Lab4 - Fitness Tracker

### Opis
Aplikacja desktopowa z interfejsem graficznym do śledzenia postępów w treningach fitness. Umożliwia zarządzanie ćwiczeniami, sesjami treningowymi i celami użytkownika.

### Funkcjonalności
- System logowania użytkowników
- Zarządzanie ćwiczeniami (dodawanie, edycja, usuwanie)
- Planowanie sesji treningowych
- Ustalanie i śledzenie celów treningowych
- Monitorowanie postępów użytkownika
- Baza danych SQLite do przechowywania danych

### Technologie
- Java 21
- JavaFX 21 (interfejs graficzny)
- SQLite (JDBC)
- Maven (zarządzanie zależnościami)
- Architektura MVC

### Uruchomienie
```bash
mvn clean javafx:run
```
lub
```bash
java -jar lab4.jar
```

---

## Lab5 - Gra w życie (Conway's Game of Life)

### Opis
Wielowątkowa implementacja automatu komórkowego "Gra w życie" Johna Conwaya. Program wykorzystuje wielowątkowość do efektywnego przetwarzania dużych plansz.

### Funkcjonalności
- Wczytywanie stanu początkowego planszy z pliku
- Konfigurowalny podział pracy między wątki
- Symulacja ewolucji komórek według reguł Conwaya
- Wyświetlanie kolejnych generacji w konsoli
- Optymalizacja wydajności poprzez double buffering

### Technologie
- Java 23
- Wielowątkowość (Thread, CountDownLatch)
- Maven

### Zasady gry
Komórka może być żywa lub martwa. Jej stan w następnej generacji zależy od liczby żywych sąsiadów:
- Żywa komórka z 2-3 sąsiadami przeżywa
- Martwa komórka z dokładnie 3 sąsiadami ożywa
- W pozostałych przypadkach komórka umiera

### Uruchomienie
```bash
java -jar lab5.jar
# Następnie podaj liczbę wątków
```

---

## Lab6 - Kółko i krzyżyk (Tic-Tac-Toe)

### Opis
Wielokomponentowa aplikacja sieciowa do gry w kółko i krzyżyk z systemem rankingowym i czatem. Wykorzystuje RMI (Remote Method Invocation) do komunikacji klient-serwer.

### Funkcjonalności
- **Serwer gry**:
  - Zarządzanie pokojami gier
  - System tokenów dla graczy
  - Ranking graczy
  - Obsługa wielu jednoczesnych gier

- **Klient gry**:
  - Interfejs konsolowy do gry
  - Automatyczne uruchamianie czatu
  - Podgląd rankingu

- **Czat**:
  - Czat grupowy dla graczy
  - Oddzielne serwer i klient czatu
  - Komunikacja w czasie rzeczywistym

### Technologie
- Java 23
- RMI (Remote Method Invocation)
- Socket programming (dla czatu)
- Maven (maven-jar-plugin do tworzenia osobnych JAR-ów)
- Wielowątkowość

### Komponenty do uruchomienia
Program składa się z 4 oddzielnych modułów:

1. **Serwer gry**:
```bash
java -jar t-server.jar
```

2. **Klient gry**:
```bash
java -jar t-client.jar <token_gracza>
```

3. **Serwer czatu** (uruchamiany automatycznie przez klienta):
```bash
java -jar t-chatServer.jar <port>
```

4. **Klient czatu** (uruchamiany automatycznie przez klienta):
```bash
java -jar t-chatClient.jar <port>
```

### Budowanie projektu
```bash
cd lab6
mvn clean package
# Tworzy 4 pliki JAR: t-server.jar, t-client.jar, t-chatServer.jar, t-chatClient.jar
```

---

## 🛠️ Wymagania

- **Lab 2-3**: Java 8+
- **Lab 4**: Java 21+, JavaFX 21
- **Lab 5-6**: Java 23+, Maven

## 📝 Uwagi

Każdy projekt zawiera własny katalog z kodem źródłowym, plikami konfiguracyjnymi i instrukcjami specyficznymi dla danego laboratorium.

