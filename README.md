адрес апи: 

``` bash
POST: http://localhost:8080/api/v1/expressions/evaluate
```

пример
``` bash
{
  "expression": "x / y + z",
  "variables": {
    "x": 5,
    "y": 4,
    "z": 2
  }
}
```


2. Написать проект который на вход берет функцию в виде string, переменные для функции
И выдаёт результат вычисления функции
