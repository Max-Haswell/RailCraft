### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Для tile entity и вагонеток добавлены собственные адаптеры RailCraft поверх базового API EventHelper. Это убирает прямые ссылки на несовместимые конкретные классы `FakePlayerContainerTileEntity` и `FakePlayerContainerEntity`, из-за которых клиент падал с `NoSuchMethodError`. | [ffbfd7c](https://github.com/Max-Haswell/RailCraft/commit/ffbfd7c) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v32-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v32-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
