### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Создание fake-player контейнеров для вагонеток переведено с `ModNexusFactory.wrapFake` на совместимый конструктор EventHelper с профилем и сущностью, чтобы избежать такого же ABI-конфликта при создании вагонеток. | [64b7455](https://github.com/Max-Haswell/RailCraft/commit/64b7455) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v31-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v31-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
