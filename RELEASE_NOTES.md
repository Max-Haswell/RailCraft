### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Клиентские tile entity и вагонетки переведены на собственный интерфейс RailCraft; клиентская сборка больше не содержит и не наследуется от классов `FakePlayerContainer` EventHelper. Это устраняет ABI-сбой при поиске конструктора базового класса. Серверная сборка сохраняет делегирование операций защите EventHelper. | [41ae3ea](https://github.com/Max-Haswell/RailCraft/commit/41ae3ea) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v33-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v33-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
