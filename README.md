# n.terzyan
# RestApiTesting
### Описание

Этот проект содержит автоматизированные Rest API тесты. API - https://jsonplaceholder.typicode.com. Тесты проверяют корректность работы сервиса /posts и /users

### Инструкция для запуска
Для запуска тестов необходимо добавить необходимую информацию в тестовый конфигурационный файл тестовые параметры config_test.json. Затем проверить пути к конфигурационным файлам в ParseConfigTestFile.
```json
{
  "url": "https://jsonplaceholder.typicode.com",
  "postIdsDetail": [
    {
      "id": 99,
      "statusCode": 200,
      "postModel": {
        "userId": 10,
        "id": 99,
        "title": "temporibus sit alias delectus eligendi possimus magni",
        "body": "quo deleniti praesentium dicta non quod\naut est molestias\nmolestias et officia quis nihil\nitaque dolorem quia"
      }
    },
    {
      "id": 150,
      "statusCode": 404,
      "postModel": {}
    }
  ],
  "userModel": {
    "id": 5,
    "name": "Chelsey Dietrich",
    "username": "Kamren",
    "email": "Lucio_Hettinger@annie.ca",
    "address": {
      "street": "Skiles Walks",
      "suite": "Suite 351",
      "city": "Roscoeview",
      "zipcode": "33263",
      "geo": {
        "lat": -31.8129,
        "lng": 62.5342
      }
    },
    "phone": "(254)954-1289",
    "website": "demarco.info",
    "company": {
      "name": "Keebler LLC",
      "catchPhrase": "User-centric fault-tolerant solution",
      "bs": "revolutionize end-to-end systems"
    }
  }
}
```
### Реализованные тесты
#### Test case 1
Отправка запроса GET, для получения всех сообщений /posts, проверка кода статуса ответа, проверка: сообщения отсортированы по возрастанию

#### Test case 2
Отправка запроса GET с идентификатором поста /posts, для получения определенного сообщения. Проверка соответсвтвия данных тестовым, заголовок и тело сообщения не пустые

#### Test case 3
Отправка запроса GET с идентификатором поста /posts, для получения определенного сообщения. Проверка соответсвтвия кода статуса ответа тестовым, заголовок и тело сообщения пустые

#### Test case 4
Отпрвка запроса POST с предварительно сгенерированным объетом /posts. Проверка что в качестве ответа пришел отправленный объект.

#### Test case 5
Отправка запроса GET для получения списка пользователей /users. Проверка: в списке присутствует объект из тестовых данных.

#### Test case 6
Отправка запроса GET с идентификатором пользователя /users. Проверка: полученный объект эквивалентен объекту из тестовых данных.

### Технологии
Автотесты написаны на Java с использованием TestNG и RestAssured, применены различные библиотеки и фреймворки. При написании использованы библиотеки lombok для автоматической генерации конструкторов и геттеров, сеттеров, jackson-databind для парсинга JSON-файлов slf4j-api - библиотека для логирования.