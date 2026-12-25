### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Обновлена база и dev/runtime-зависимости до GTNH Railcraft 9.18.3; сохранены адаптеры EventHelper и другие изменения этого форка. | [cdf7c0d](https://github.com/Max-Haswell/RailCraft/commit/cdf7c0d) |
| 2 | Улучшена проверка Golden Ticket. | [07816bf](https://github.com/GTNewHorizons/Railcraft/commit/07816bf) |
| 3 | Улучшено изготовление фильтра грузовой вагонетки. | [db10ba3](https://github.com/GTNewHorizons/Railcraft/commit/db10ba3) |
| 4 | Исправлен краш при создании вагонеток в клиентских сборках, где отсутствует поле `Entity.renderDistanceWeight`: RailCraft теперь обращается к этому полю безопасно и только при его наличии. | RailCraft fork |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.3-GTNH-v35-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.3-GTNH-v35-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
