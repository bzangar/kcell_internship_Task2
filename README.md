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
