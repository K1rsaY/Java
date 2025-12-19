# Вариант 7: Показатели спортивных команд

### Вывод программы:

Импорт завершён. Строк загружено: 347

Задача 1: средний возраст по всем командам

ANA -> 28,81

BAL -> 29,06

BOS -> 29,78

CLE -> 28,36

CWS -> 28,27

DET -> 29,15

NYY -> 30,15

OAK -> 28,72

SEA -> 27,52

TB -> 26,80

Диаграмма сохранена: <Путь>\avg_age_by_team.png

Задача 2: команда с самым высоким средним ростом

Команда: CWS

Топ-5 самых высоких игроков команды CWS:

 - Andrew Sisco | height=81in | weight=260lb | age=24,13 
 - Matt Thornton | height=78in | weight=228lb | age=30,46
 - Jon Garland | height=78in | weight=210lb | age=27,43  
 - Jermaine Dye | height=77in | weight=220lb | age=33,09 
 - David Aardsma | height=77in | weight=200lb | age=25,17

Задача 3: ограничения по avg росту/весу + максимум avg возраста

Команда: NYY | средний возраст=30,15

### Как запускать:

Должен быть установлен maven (У меня 3.9.11) и java (У меня 17.0.16)

Команды для запуска:

mvn clean package

mvn -q exec:java