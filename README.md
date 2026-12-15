# Университетская информационная система

UML-модель и объектно-ориентированная реализация учебной системы **«Университетская информационная система»** на Java: факультеты и кафедры, сотрудники (научные, административные, преподаватели), проекты с часами участия и учебные курсы.

Лабораторная работа №10 «UML-моделирование» по дисциплине «Проектирование информационных систем» (ВГУ, ФКН).  
Выполнил: **Моторко Алексей Алексеевич, группа 9.2**.

![Компиляция и выполнение программы](screenshots/run-demo.png)

## Содержание

- [Модель](#модель)
- [Сравнение моделей](#сравнение-моделей)
- [Текстовый анализ](#текстовый-анализ)
- [Прецеденты и поведенческие диаграммы](#прецеденты-и-поведенческие-диаграммы)
- [Реализация](#реализация)
- [Сборка и запуск](#сборка-и-запуск)
- [Проверка качества](#проверка-качества)
- [Структура проекта](#структура-проекта)
- [Инструменты моделирования](#инструменты-моделирования)

## Модель

Исходная диаграмма классов, построенная по текстовому анализу задания (шаги 1–4):

[![Исходная диаграмма классов](diagrams/class_diagram_model.png)](diagrams/class_diagram_model.svg)

После генерации кода и обратного инжиниринга (шаг 7) получена [диаграмма по коду](diagrams/class_diagram_code.png): она показывает все члены классов, включая конструкторы и служебные методы.

> Диаграммы собраны в компактной вертикальной компоновке, чтобы читаться в предпросмотре GitHub; для детального изучения откройте SVG (векторный формат масштабируется без потери качества) или нажмите на изображение.

| Артефакт | Файлы |
|---|---|
| Исходная диаграмма классов (шаги 1–4) | [PNG](diagrams/class_diagram_model.png) · [SVG](diagrams/class_diagram_model.svg) · [PlantUML](models/class_diagram_model.puml) |
| Диаграмма классов после реинжиниринга (шаг 7) | [PNG](diagrams/class_diagram_code.png) · [SVG](diagrams/class_diagram_code.svg) · [PlantUML](models/class_diagram_code.puml) |
| Сравнение моделей | [docs/model-comparison.md](docs/model-comparison.md) |
| Диаграмма прецедентов | [PNG](diagrams/use_case_diagram.png) · [SVG](diagrams/use_case_diagram.svg) · [PlantUML](models/use_case_diagram.puml) |
| Диаграмма последовательностей (UC-04) | [PNG](diagrams/sequence_diagram_assign_project.png) · [SVG](diagrams/sequence_diagram_assign_project.svg) · [PlantUML](models/sequence_diagram_assign_project.puml) |
| Диаграмма последовательностей (UC-08) | [PNG](diagrams/sequence_diagram_assign_course.png) · [SVG](diagrams/sequence_diagram_assign_course.svg) · [PlantUML](models/sequence_diagram_assign_course.puml) |
| Диаграмма состояний (UC-02…UC-05) | [PNG](diagrams/state_diagram_project.png) · [SVG](diagrams/state_diagram_project.svg) · [PlantUML](models/state_diagram_project.puml) |
| Диаграмма активностей (UC-04) | [PNG](diagrams/activity_diagram_assign_project.png) · [SVG](diagrams/activity_diagram_assign_project.svg) · [PlantUML](models/activity_diagram_assign_project.puml) |

Ключевые решения модели:

- **Обобщение**: `Employee` ← `AdministrativeEmployee`, `ResearchEmployee`; `ResearchEmployee` ← `Lecturer`.
- **Композиция**: `University` ◆— `Faculty` ◆— `Institute` (части не существуют вне целого).
- **Ассоциации**: `Faculty` — `Employee` (роль `декан`), `ResearchEmployee` — `Institute` (прикреплён к `1..*` кафедрам), `Lecturer` — `Course` (ведёт).
- **Ассоциативный класс** `ProjectAssignment` хранит `hours` для пары «научный сотрудник — проект».
- **Агрегация**: `University` ◇— `Project`, `University` ◇— `Course` (реестры).
- **Производный атрибут** `University.getEmployeeCount()` вычисляется как размер списка сотрудников.

## Сравнение моделей

Исходная модель и модель, восстановленная по коду, совпадают по классам, атрибутам, отношениям и кратностям. На диаграмме по коду дополнительно видны конструкторы и `toString()` — детали реализации, а не новые элементы предметной модели. Поэлементная таблица: [docs/model-comparison.md](docs/model-comparison.md).

## Текстовый анализ

Шаги 1–4 (классы, атрибуты, отношения, методы) — в [docs/analysis.md](docs/analysis.md).

Кратко: существительные разделены на классы (`University`, `Faculty`, `Institute`, `Employee`, `AdministrativeEmployee`, `ResearchEmployee`, `Lecturer`, `Project`, `ProjectAssignment`, `Course`) и атрибуты (`name`, `address`, `socialSecurityNumber`, `email`, `researchArea`, `hours`, `startDate`, `endDate`, `courseId`, `weeklyDuration`). Индикаторы обобщения из текста («существует различие между научным и административным персоналом», «тогда они называются преподавателями») превращены в иерархию наследования.

## Прецеденты и поведенческие диаграммы

Единственная моделируемая система — **«Университетская информационная система»**. Диаграмма прецедентов описывает 11 прецедентов (UC-01…UC-11) и трёх акторов научно-педагогического состава: декан, научный сотрудник, преподаватель.

| Прецедент | Поведенческая диаграмма |
|---|---|
| UC-04 «Назначить научного сотрудника на проект» | последовательностей — [sequence_diagram_assign_project.puml](models/sequence_diagram_assign_project.puml), активностей — [activity_diagram_assign_project.puml](models/activity_diagram_assign_project.puml) |
| UC-08 «Назначить преподавателя на курс» | последовательностей — [sequence_diagram_assign_course.puml](models/sequence_diagram_assign_course.puml) |
| UC-02, UC-03, UC-04, UC-05 (жизненный цикл проекта) | состояний — [state_diagram_project.puml](models/state_diagram_project.puml) |

Все участники диаграмм последовательностей — объекты классов модели, все сообщения — существующие методы (`University.assignResearchToProject` → `ResearchEmployee.assignToProject` → конструктор `ProjectAssignment` → `Project.addAssignment`; `University.assignLecturerToCourse` → `Lecturer.assignCourse` → `Course.addLecturer`). Полная таблица трассировки «прецедент → методы → диаграмма»: [docs/use-cases.md](docs/use-cases.md).

## Реализация

- Java 17+ (проверено на JDK 23), без внешних runtime-зависимостей.
- `src/university` — 10 классов предметной модели + перечисление `ProjectStatus`;
- `Main` — консольное приложение (демо-сценарий и интерактивное меню);
- `UniversitySelfTest` — 20 проверок инвариантов и сценариев без внешних библиотек.

![Выполнение программы](screenshots/run-demo.png)

Скриншот снят с консольного вывода сборки и запуска; текстовый лог — [docs/console-output.txt](docs/console-output.txt).

## Сборка и запуск

Требования: JDK 17+ (проверено на JDK 23). Maven не требуется.

```powershell
javac -encoding UTF-8 -d out src/university/*.java
java -Dfile.encoding=UTF-8 -cp out university.Main --demo
```

Или через скрипты:

```powershell
.\scripts\build.cmd
.\scripts\run.cmd                # демонстрационный сценарий
.\scripts\run.cmd -Interactive   # интерактивное меню
```

Быстрый запуск одной командой: `run-demo.cmd` (Windows) или `run-demo.sh` (Linux/macOS).

## Проверка качества

```powershell
.\scripts\test.cmd
```

Скрипт компилирует код, запускает `UniversitySelfTest` и проверяет соответствие диаграммы классов коду:

```
Compilation OK: 13 source files, output: out\
=== Java self-test ===
Пройдено проверок: 20, ошибок: 0

=== Model consistency check ===
Проверено классов и перечислений: 11
...
Диаграмма классов полностью соответствует исходному коду.
```

Скрипт `tools/verify_model.py` извлекает из Java-исходников классы и методы и сверяет их с `models/class_diagram_code.puml` (результат обратного инжиниринга).

## Структура проекта

```text
university-information-system-uml/
├── README.md
├── run-demo.cmd / run-demo.sh          # сборка + демо-запуск
├── docs/
│   ├── analysis.md                     # шаги 1–4: классы, атрибуты, отношения, методы
│   ├── model-comparison.md             # исходная модель vs реинжиниринг
│   ├── use-cases.md                    # прецеденты, потоки, трассировка сообщений
│   └── console-output.txt              # лог выполнения демо-сценария
├── models/                             # исходные UML-модели PlantUML (*.puml)
├── diagrams/                           # отрендеренные диаграммы (PNG + SVG)
├── screenshots/run-demo.png            # скриншот сборки и выполнения
├── scripts/                            # build / run / test / render-diagrams (.ps1 + .cmd)
├── src/university/                     # исходный код Java
└── tools/verify_model.py               # проверка соответствия диаграммы классов коду
```

## Инструменты моделирования

Модели хранятся в текстовом формате **PlantUML** (`models/*.puml`) и перегенерируются одной командой, поэтому диаграммы версионируются вместе с кодом:

```powershell
.\scripts\render-diagrams.cmd
```

Скрипт использует `tools/plantuml.jar`; если его нет — скачает PlantUML 1.2024.7 автоматически. Готовые PNG и SVG уже лежат в репозитории `diagrams/`.

> В задании допускается любое средство UML-моделирования и реинжиниринга; Visual Paradigm на машине не установлен, поэтому использован PlantUML, а обратный инжиниринг подтверждён скриптом `tools/verify_model.py` и сравнительной таблицей [docs/model-comparison.md](docs/model-comparison.md).
