### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Возвращено возгорание рядом с выброшенными Firestone; критерий горения снова определяется интерфейсом `IItemFirestoneBurning`. | [222fb50](https://github.com/Max-Haswell/RailCraft/commit/222fb50) |
| 2 | Восстановлено действие настройки `firestoneIgnitesBlocks`, отключающей автоматическое возгорание. | [222fb50](https://github.com/Max-Haswell/RailCraft/commit/222fb50) |
| 3 | Проверка доступности чанков перед поиском места для огня предотвращает загрузку незагруженных чанков. | [222fb50](https://github.com/Max-Haswell/RailCraft/commit/222fb50) |
| 4 | Защита регионов теперь применяется к самому блоку горючей жидкости, который удаляется после взрыва. | [51998e1](https://github.com/Max-Haswell/RailCraft/commit/51998e1) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v9-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v9-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/1.7.10-1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
