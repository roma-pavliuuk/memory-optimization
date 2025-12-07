1. Використання HashMap для автоматичного зберігання тільки унікальних ключів
2. Використати Collectors.groupingBy() замість ручного підрахунку Collectors.groupingBy(word -> word, Collectors.counting()) замість filter().count()
3. Використати Map.merge() для підрахунку частоти map.merge(word, 1, Integer::sum) замість getOrDefault(word, 0) + 1
4. Видалити new ArrayList<>(Arrays.asList(words))
5. Видалити проміжний список wordsList, створення результату з Map.Entry
6. Видалити проміжну змінну result, один stream без збереження в змінну
7. Використати flatMap для обробки рядків у Stream, кожен рядок обробляється та викидається, не зберігаючи весь контент
8. Використати try-with-resources для автозакриття Stream
9. Обробляти очищення тексту в Stream pipeline, очищення кожного рядка окремо замість очищення всього тексту
10. Оптимізовано regex split("\s+") щоб прибрати зразу пробіли, табуляції, переноси.
11. Виправлення вимірювання часу between(start, finish) замість between(finish, start), результат був від'ємний результат
12. Використати BufferedReader для мінімальної пам'яті
13. Використати custom collector для прямого наповнення HashMap: collect(HashMap::new, (map, word) -> map.merge(...), HashMap::putAll)

Скріншот з результатом находиться в папці проєкту під нозвою result.png