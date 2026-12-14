# Университетская информационная система — UML-моделирование (лабораторная работа № 10)

**Выполнил:** Моторко А. А., группа 9.2  
**Дисциплина:** Проектирование информационных систем  
**Тема:** UML-моделирование системы «Университетская информационная система»

## Цель работы

Построить модель университетской информационной системы: выполнить текстовый анализ предметной области, выделить классы, атрибуты, отношения и методы, сгенерировать и выполнить объектно-ориентированный код на Java, а затем представить согласованную совокупность UML-диаграмм.

## Состав репозитория

```
.
├── README.md
├── run-demo.cmd                  # сборка и демонстрационный запуск (Windows)
├── run-demo.sh                   # сборка и демонстрационный запуск (Linux/macOS)
├── src/university/               # исходный код на Java
│   ├── Employee.java             # абстрактный сотрудник
│   ├── AdministrativeEmployee.java
│   ├── ResearchEmployee.java     # научный сотрудник
│   ├── Lecturer.java             # преподаватель (наследник научного сотрудника)
│   ├── University.java
│   ├── Faculty.java
│   ├── Institute.java            # кафедра
│   ├── Project.java
│   ├── ProjectStatus.java
│   ├── ProjectAssignment.java    # ассоциативный класс «участие в проекте», часы
│   ├── Course.java
│   └── Main.java                 # консольное меню и демонстрационный сценарий
├── models/                       # исходные UML-модели PlantUML (.puml)
│   ├── class_diagram.puml
│   ├── use_case_diagram.puml
│   ├── sequence_diagram_assign_project.puml
│   ├── sequence_diagram_assign_course.puml
│   ├── state_diagram_project.puml
│   └── activity_diagram_assign_project.puml
├── diagrams/                     # отрендеренные UML-диаграммы (PNG)
├── screenshots/run-demo.png      # скриншот компиляции и выполнения
├── docs/console-output.txt       # текстовый вывод демонстрационного запуска
└── tools/verify_model.py         # проверка соответствия диаграммы классов коду
```

> Моделирование выполнено в PlantUML — альтернативном средстве UML-моделирования, разрешённом заданием. Исходные модели хранятся в текстовом формате `.puml` и могут быть открыты/импортированы в Visual Paradigm или иной UML-инструмент; готовые изображения диаграмм лежат в каталоге `diagrams/`.

## 1. Текстовый анализ предметной области

### Шаг 1. Классы (существительные-кандидаты)

`University` (университет), `Faculty` (факультет), `Institute` (кафедра), `Employee` (сотрудник), `ResearchEmployee` (научный сотрудник), `AdministrativeEmployee` (административный персонал), `Lecturer` (преподаватель), `Project` (проект), `Course` (курс), `ProjectAssignment` (участие научного сотрудника в проекте — ассоциативный класс для учёта часов).

### Шаг 2. Атрибуты классов

| Класс | Атрибуты |
|---|---|
| University | `name`, `employeeCount` (вычисляется как размер `employees`) |
| Faculty | `name` |
| Institute | `name`, `address` |
| Employee | `socialSecurityNumber`, `name`, `email` |
| ResearchEmployee | `researchArea` |
| Lecturer | (наследует атрибуты `ResearchEmployee`, добавляет связь с курсами) |
| Project | `name`, `startDate`, `endDate`, `status` |
| Course | `courseId`, `name`, `weeklyDuration` |
| ProjectAssignment | `hours` |

### Шаг 3. Отношения

| № | Описание из задания | Отношение UML |
|---|---|---|
| 1 | «Университет состоит из множества факультетов, которые разделены на кафедры» | **Композиция**: `University 1 ◆— 1..* Faculty`, `Faculty 1 ◆— 1..* Institute` |
| 2 | «Руководителем каждого факультета является декан, который является сотрудником университета» | **Ассоциация** `Faculty 1 — 0..1 Employee` с ролью `декан` |
| 3 | «Каждый научный сотрудник прикреплён по крайней мере к одной из кафедр» | **Ассоциация** `ResearchEmployee 1..* — 1..* Institute` |
| 4 | «Каждый научный сотрудник может быть вовлечён в проекты на определённое количество часов» | **Ассоциация** `ResearchEmployee 0..* — 0..* Project` с **ассоциативным классом** `ProjectAssignment` (атрибут `hours`) |
| 5 | «Некоторые научные сотрудники могут вести учебные курсы, тогда они называются преподавателями» | **Обобщение**: `ResearchEmployee ◁— Lecturer`; связь `Lecturer 0..* — 0..* Course` |
| — | Различие научного и административного персонала | **Обобщение**: `Employee ◁— ResearchEmployee`, `Employee ◁— AdministrativeEmployee`; `University 1 ◆— 1..* Employee` |

### Шаг 4. Методы классов

Основные методы (полный список — на диаграмме классов и в исходном коде):

- `University`: `addFaculty`, `hireEmployee`, `assignDean`, `createProject`, `createCourse`, `assignResearchToProject`, `assignLecturerToCourse`, `getEmployeeBySsn`, `getLecturerBySsn`, `getResearchEmployeesByInstitute` и др.
- `Faculty`: `setDean`, `getDean`, `addInstitute`, `findInstituteByName`.
- `Institute`: `addResearchEmployee`, `getResearchEmployees`.
- `ResearchEmployee`: `attachToInstitute`, `assignToProject`, `getTotalProjectHours`.
- `Lecturer`: `assignCourse`, `getCourses`.
- `Project`: `start`, `complete`, `addAssignment`, `getTotalHours`.
- `Course`: `addLecturer`, `getLecturers`.
- `ProjectAssignment`: `getHours`, `setHours`.

### Шаг 5–7. Генерация кода, компиляция, обратный инжиниринг

Код написан на Java (12 классов и 1 перечисление) в каталоге `src/university/`. Демонстрационный и интерактивный режимы реализованы в `Main.java` (ввод/вывод через `Scanner`/`System.out`).

Сборка и запуск:

```bash
javac -encoding UTF-8 -d out src/university/*.java
java -Dfile.encoding=UTF-8 -cp out university.Main --demo
```

Для Windows достаточно запустить `run-demo.cmd`.

**Обратный инжиниринг.** Диаграмма классов `models/class_diagram.puml` синхронизирована с исходным кодом: все классы, перечисления, поля, конструкторы и методы перенесены из кода. Проверка выполняется скриптом:

```bash
python tools/verify_model.py
```

Скрипт извлекает из `src/university/*.java` все классы и методы и сверяет их наличие на диаграмме классов. Результат: `Диаграмма классов полностью соответствует исходному коду.`

Скриншот компиляции и выполнения: [`screenshots/run-demo.png`](screenshots/run-demo.png).

## 2. UML-диаграммы

### Диаграмма классов

![Диаграмма классов](diagrams/class_diagram.png)

Исходник: [`models/class_diagram.puml`](models/class_diagram.puml)

### Диаграмма прецедентов (Use Case Diagram)

Единственная моделируемая система — **«Университетская информационная система»**. Акторы — представители научно-педагогического состава: декан, научный сотрудник, преподаватель.

![Диаграмма прецедентов](diagrams/use_case_diagram.png)

Исходник: [`models/use_case_diagram.puml`](models/use_case_diagram.puml)

| Прецедент | Реализация в коде |
|---|---|
| UC-01 Просмотреть структуру университета | `University.getFaculties()`, `Faculty.getInstitutes()`, `Institute.getResearchEmployees()` |
| UC-02 Создать проект | `University.createProject(...)`, конструктор `Project` |
| UC-03 Запустить проект | `Project.start()` |
| UC-04 Назначить научного сотрудника на проект | `University.assignResearchToProject(...)`, `ResearchEmployee.assignToProject(...)`, `Project.addAssignment(...)` |
| UC-05 Завершить проект | `Project.complete()` |
| UC-06 Прикрепить научного сотрудника к кафедре | `ResearchEmployee.attachToInstitute(...)`, `Institute.addResearchEmployee(...)` |
| UC-07 Создать учебный курс | `University.createCourse(...)`, конструктор `Course` |
| UC-08 Назначить преподавателя на курс | `University.assignLecturerToCourse(...)`, `Lecturer.assignCourse(...)`, `Course.addLecturer(...)` |
| UC-09 Просмотреть нагрузку преподавателя | `Lecturer.getCourses()`, `ResearchEmployee.getTotalProjectHours()` |
| UC-10 Найти сотрудника по социальному коду | `University.getEmployeeBySsn(...)` |
| UC-11 Назначить декана факультета | `University.assignDean(...)`, `Faculty.setDean(...)` |

### Диаграмма последовательностей — UC-04 «Назначить научного сотрудника на проект»

Объекты диаграммы соответствуют классам диаграммы классов, сообщения — существующим методам этих классов.

![Диаграмма последовательностей UC-04](diagrams/sequence_diagram_assign_project.png)

Исходник: [`models/sequence_diagram_assign_project.puml`](models/sequence_diagram_assign_project.puml)

### Диаграмма последовательностей — UC-08 «Назначить преподавателя на курс»

![Диаграмма последовательностей UC-08](diagrams/sequence_diagram_assign_course.png)

Исходник: [`models/sequence_diagram_assign_course.puml`](models/sequence_diagram_assign_course.puml)

### Диаграмма состояний — жизненный цикл проекта (UC-02, UC-03, UC-04, UC-05)

Состояния соответствуют перечислению `ProjectStatus`; переходы выполняются методами `Project.start()`, `Project.addAssignment()` и `Project.complete()`.

![Диаграмма состояний проекта](diagrams/state_diagram_project.png)

Исходник: [`models/state_diagram_project.puml`](models/state_diagram_project.puml)

### Диаграмма активностей — UC-04 «Назначить научного сотрудника на проект»

![Диаграмма активностей UC-04](diagrams/activity_diagram_assign_project.png)

Исходник: [`models/activity_diagram_assign_project.puml`](models/activity_diagram_assign_project.puml)

## 3. Результаты выполнения

Программа компилируется без ошибок и в демонстрационном режиме формирует университетскую структуру, принимает сотрудников, назначает декана, прикрепляет научных сотрудников к кафедрам, создаёт и запускает проект, назначает исполнителей с указанием часов, создаёт курс и назначает преподавателя, после чего выводит состояние системы и завершает проект.

Фрагмент вывода:

```
=== 1. Структура университета ===
Университет: Воронежский государственный университет
  Факультет «Факультет компьютерных наук», декан: Смирнова Анна Дмитриевна, кафедр: 1
      Кафедра «Кафедра программирования и информационных технологий», ...
...
Общее число сотрудников: 4
...
Суммарные часы проекта: 180
...
Статус проекта после complete(): COMPLETED
```

Полный вывод — в [`docs/console-output.txt`](docs/console-output.txt), скриншот — в [`screenshots/run-demo.png`](screenshots/run-demo.png).

## 4. Соответствие диаграмм друг другу

- Все поведенческие диаграммы привязаны к прецедентам UC-04, UC-08, UC-02–UC-05.
- Объекты на диаграммах последовательностей (`:University`, `:ResearchEmployee`, `:Project`, `:ProjectAssignment`, `:Lecturer`, `:Course`) — классы диаграммы классов.
- Сообщения на диаграммах последовательностей — вызовы методов, объявленных в соответствующих Java-классах.
- Атрибуты и методы на диаграмме классов совпадают с исходным кодом (подтверждено `tools/verify_model.py`).
