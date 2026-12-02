# Konspekt 6. Sprawozdanie
Autor: Weronika Krakowska

## Zrzuty ekranu gotowej aplikacji
<img width="360" height="800" alt="Screenshot_20261202_233809" src="https://github.com/user-attachments/assets/5a3b0e7f-3064-48cc-a60b-600dadd6ddd6" />
<img width="360" height="800" alt="Screenshot_20261202_233832" src="https://github.com/user-attachments/assets/6786aac8-dbb6-4b6b-a771-5f6860da151d" />

## Ile aktywności zostało zniszczonych i odtworzonych po przejściu na drugi ekran i obróceniu telefonu?
Zniszczona i utworzona od nowa została tylko jedna aktywność znajdująca się na wierzchu TimeActivity. 
Leżąca pod spodem MainActivity pozostała w stanie zatrzymanym (onStop) 
i podczas obrotu ekranu na drugim widoku nie była ani niszczona, ani odtwarzana.

## Uzasadnienie wyboru między podniesieniem minSdk a odcukrzaniem.
Wybrano podniesienie minSdk z 24 do 26 zamiast włączania mechanizmu core library desugaring. 
Pakiet java.time jest obsługiwany natywnie od API 26 (Android 8.0), 
co eliminuje konieczność dodawania zewnętrznej biblioteki desugar_jdk_libs i zwiększania rozmiaru aplikacji, 
a w 2026 roku odsetek aktywnych urządzeń ze starszym systemem jest pomijalny.

## Dlaczego różnica czasu między Warszawą a Nowym Jorkiem wynosi zwykle 6 godzin, ale przez kilka tygodni w roku 5 lub 7 godzin?
Wynika to ze zmiany czasu między zimowym a letnim. Następuje ona w Europie i Stanach Zjendoczonych w różnych terminach, przez co 
w okresach przejściowych przesunięcie względem czasu uniwersalnego zmienia się tylko w jednym z regionów.
Z tego samego powodu stref czasowych nie zapisuje się jako sztywnych przesunięć (np. GMT+2), 
lecz za pomocą identyfikatorów regionów z bazy IANA (np. Europe/Warsaw, America/New_York), 
które uwzględniają reguły zmian sezonowych.

## Cztery różnice między rozwiązaniem z dwiema aktywnościami a jedną aktywnością (Navigation 3)
 1. Przekazywanie danych: W dwóch aktywnościach lista trafia do Intent pod kluczem tekstowym (bez kontroli typów przy kompilacji).
    W Navigation 3 jest polem typowanej klasy klucza TimeKey(zones).
 2.   Przy dwóch aktywnościach system zdejmuje wierzchnią TimeActivity ze stosu i ją niszczy (onDestroy),
    wznawiając zatrzymaną MainActivity (onStart -> onResume). W Navigation 3 działanie odbywa się w ramach jednej aktywności (MainActivity),
    a komponent NavDisplay usuwa ostatni klucz z listy backStack, przerysowując widok na poprzedni ekran.
 3. W dwóch aktywnościach odtwarzana jest tylko wierzchnia aktywność (dane z Intent przetrwają automatycznie).
    W Navigation 3 odtwarzana jest jedyna MainActivity, a historię ekranów zachowuje rememberNavBackStack.
 4. Osobne aktywności wymagają nowej klasy ComponentActivity, wpisu w AndroidManifest.xml i obsługi Intent.
    W Navigation 3 wystarczy nowy klucz (NavKey), funkcja @Composable oraz blok entry<...> w entryProvider.

## Kiedy druga aktywność jest nadal potrzebna?
Druga aktywność jest potrzebna wtedy, gdy konkretny ekran ma być niezależnym punktem wejścia do aplikacji z zewnątrz, np. po uruchomieniu ze skrótu na pulpicie, 
z powiadomienia systemowego albo po wybraniu aplikacji z menu „Udostępnij” w innym programie.
